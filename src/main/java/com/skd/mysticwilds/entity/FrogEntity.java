package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.init.ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class FrogEntity extends Animal {
  public float offGround = 0F;

  public FrogEntity(EntityType<? extends FrogEntity> type, Level level) {
    super(type, level);
    this.xpReward = 2;
  }

  @Nullable
  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
    return ModEntities.FROG.get().create(level);
  }

  public static class GoalFrogJump extends Goal {
    private final FrogEntity frog;

    public GoalFrogJump(FrogEntity entity) {
      this.frog = entity;
      EnumSet<Flag> mutexes = getFlags();
      mutexes.add(Flag.JUMP);
      setFlags(mutexes);
    }

    @Override
    public boolean canUse() {
      return (frog.onGround() || frog.wasTouchingWater) && (frog.tickCount + frog.getId()) % 20 == 0 && frog.getRandom().nextBoolean();
    }

    @Override
    public void start() {
      float angle = frog.getRandom().nextFloat() * (float) Math.PI * 2.0F;
      frog.setDeltaMovement(new Vec3(Math.sin(angle) * 0.25, 0.375 + 0.125 * frog.getRandom().nextFloat(), Math.cos(angle) * 0.25));
      frog.getLookControl().setLookAt(frog.getX() + frog.getDeltaMovement().x * 60F, frog.getY(), frog.getZ() + frog.getDeltaMovement().z * 60F,
          frog.getMaxHeadYRot(), frog.getMaxHeadXRot());
    }
  }

  @Override
  public void actuallyHurt(DamageSource source, float amount) {
    if (!source.is(DamageTypes.FALL)) {
      super.actuallyHurt(source, amount);
    }
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return stack.is(Items.BROWN_MUSHROOM);
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(0, new net.minecraft.world.entity.ai.goal.FloatGoal(this));
    goalSelector.addGoal(1, new PanicGoal(this, 1.0D));
    goalSelector.addGoal(2, new BreedGoal(this, 0.75D));
    goalSelector.addGoal(3, new TemptGoal(this, 0.75D, Ingredient.of(Blocks.BROWN_MUSHROOM), false));
    goalSelector.addGoal(4, new FollowParentGoal(this, 0.75D));
    goalSelector.addGoal(4, new GoalFrogJump(this));
    goalSelector.addGoal(5, new RandomStrollGoal(this, 0.5D));
    goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
    goalSelector.addGoal(7, new RandomLookAroundGoal(this));
  }

  @Override
  public void tick() {
    super.tick();
    if (onGround() && (Math.abs(getDeltaMovement().x) > 0.05 || Math.abs(getDeltaMovement().z) > 0.05)) {
      this.jumpFromGround();
    }
    if (!onGround()) {
      offGround += 0.25F;
    } else {
      offGround = 0;
    }
  }

  @Nullable
  @Override
  protected SoundEvent getAmbientSound() {
    // TODO(F3 sounds): the original frog ambient sound is commented out in the source.
    return null;
  }

  public float getOffGround(float ticks) {
    if (!onGround()) {
      return Math.min(1.0F, offGround + ticks * 0.25F);
    } else {
      return 0F;
    }
  }

  public static AttributeSupplier.Builder attributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 6.0D).add(Attributes.MOVEMENT_SPEED, 0.5D);
  }
}
