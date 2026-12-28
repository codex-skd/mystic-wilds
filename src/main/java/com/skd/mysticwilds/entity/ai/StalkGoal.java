package com.skd.mysticwilds.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;

import java.util.EnumSet;

public class StalkGoal extends Goal {
  protected PathfinderMob attacker;
  protected int attackTick;
  private final double speedTowardsTarget;
  private final boolean longMemory;
  private Path path;
  private int delayCounter;
  private double targetX;
  private double targetY;
  private double targetZ;
  protected final int attackInterval = 20;
  private int failedPathFindingPenalty = 0;
  private final boolean canPenalize = false;

  public StalkGoal(PathfinderMob creature, double speedIn, boolean useLongMemory) {
    this.attacker = creature;
    this.speedTowardsTarget = speedIn;
    this.longMemory = useLongMemory;

    EnumSet<Flag> set = getFlags();
    set.add(Flag.TARGET);
    setFlags(set);
  }

  @Override
  public boolean canUse() {
    LivingEntity target = this.attacker.getTarget();

    if (target == null) {
      return false;
    } else if (!target.isAlive()) {
      return false;
    } else {
      if (canPenalize) {
        if (--this.delayCounter <= 0) {
          this.path = this.attacker.getNavigation().createPath(target, 32);
          this.delayCounter = 4 + this.attacker.getRandom().nextInt(7);
          return this.path != null;
        } else {
          return true;
        }
      }
      this.path = this.attacker.getNavigation().createPath(target, 32);

      if (this.path != null) {
        return true;
      } else {
        return this.getAttackReachSqr(target) >= this.attacker
            .distanceToSqr(target.getX(), target.getBoundingBox().minY, target.getZ());
      }
    }
  }

  @Override
  public boolean canContinueToUse() {
    LivingEntity target = this.attacker.getTarget();

    if (target == null) {
      return false;
    } else if (!target.isAlive()) {
      return false;
    } else if (!this.longMemory) {
      return !this.attacker.getNavigation().isDone();
    } else if (!this.attacker.isWithinRestriction(target.blockPosition())) {
      return false;
    } else {
      return !(target instanceof Player) || !target.isSpectator() && !((Player) target).isCreative();
    }
  }

  @Override
  public void start() {
    this.attacker.getNavigation().moveTo(this.path, this.speedTowardsTarget);
    this.delayCounter = 0;
  }

  @Override
  public void stop() {
    LivingEntity target = this.attacker.getTarget();

    if (target instanceof Player && (target.isSpectator() || ((Player) target).isCreative())) {
      this.attacker.setTarget(null);
    }

    this.attacker.getNavigation().stop();
  }

  @Override
  public void tick() {
    super.tick();
    LivingEntity target = this.attacker.getTarget();
    this.attacker.getLookControl().setLookAt(target, 30.0F, 30.0F);
    double distance = this.attacker.distanceToSqr(target.getX(), target.getBoundingBox().minY, target.getZ());
    --this.delayCounter;

    if ((this.longMemory || this.attacker.getSensing().hasLineOfSight(target)) && this.delayCounter <= 0 && (
        this.targetX == 0.0D && this.targetY == 0.0D && this.targetZ == 0.0D || target.distanceToSqr(this.targetX, this.targetY, this.targetZ) >= 1.0D
            || this.attacker.getRandom().nextFloat() < 0.05F)) {
      this.targetX = target.getX();
      this.targetY = target.getBoundingBox().minY;
      this.targetZ = target.getZ();
      this.delayCounter = 4 + this.attacker.getRandom().nextInt(7);

      if (this.canPenalize) {
        this.delayCounter += failedPathFindingPenalty;
        if (this.attacker.getNavigation().getPath() != null) {
          Node endNode = this.attacker.getNavigation().getPath().getEndNode();
          if (endNode != null && target.distanceToSqr(endNode.x, endNode.y, endNode.z) < 1) {
            failedPathFindingPenalty = 0;
          } else {
            failedPathFindingPenalty += 10;
          }
        } else {
          failedPathFindingPenalty += 10;
        }
      }

      if (distance > 1024.0D) {
        this.delayCounter += 10;
      } else if (distance > 256.0D) {
        this.delayCounter += 5;
      }

      if (!this.attacker.getNavigation().moveTo(target, this.speedTowardsTarget)) {
        this.delayCounter += 15;
      }
    }

    this.attackTick = Math.max(this.attackTick - 1, 0);
  }

  private double getAttackReachSqr(LivingEntity attackTarget) {
    return (this.attacker.getBbWidth() * 2.0F * this.attacker.getBbWidth() * 2.0F + attackTarget.getBbWidth());
  }
}
