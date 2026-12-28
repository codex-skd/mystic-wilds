package com.skd.mysticwilds.entity.ai;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.Animal;

import java.util.EnumSet;

// Swim goal copied from the duck mod referenced by the original project (MIT licensed).
public class DuckSwimGoal extends Goal {
  private final Animal entity;

  public DuckSwimGoal(Animal entity) {
    this.entity = entity;
    this.setFlags(EnumSet.of(Goal.Flag.JUMP));
    entity.getNavigation().setCanFloat(true);
  }

  @Override
  public boolean canUse() {
    return entity.isInWater() && entity.getFluidHeight(FluidTags.WATER) > (entity.isBaby() ? 0.1D : 0.2D) || entity.isInLava();
  }

  @Override
  public void tick() {
    if (entity.getRandom().nextFloat() < 0.8F) {
      entity.getJumpControl().jump();
    }
  }
}
