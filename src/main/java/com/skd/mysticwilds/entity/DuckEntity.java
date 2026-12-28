package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.entity.ai.DuckSwimGoal;
import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.init.ModSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.Nullable;

public class DuckEntity extends Animal {
  public static Ingredient BREEDING_INGREDIENT;

  public float flap;
  public float flapSpeed;
  public float oFlapSpeed;
  public float oFlap;
  public float flapping = 1.0F;

  public DuckEntity(EntityType<? extends Animal> type, Level level) {
    super(type, level);
    this.setPathfindingMalus(PathType.WATER, 0.0F);
  }

  public static AttributeSupplier.Builder attributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0D).add(Attributes.MOVEMENT_SPEED, 0.2D);
  }

  @Override
  public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
    return false;
  }

  protected Ingredient getBreedingIngredient() {
    if (BREEDING_INGREDIENT == null) {
      BREEDING_INGREDIENT = Ingredient.of(Tags.Items.SEEDS);
    }
    return BREEDING_INGREDIENT;
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(0, new DuckSwimGoal(this));
    goalSelector.addGoal(1, new PanicGoal(this, 1.6D));
    goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
    goalSelector.addGoal(3, new TemptGoal(this, 1.0D, getBreedingIngredient(), false));
    goalSelector.addGoal(4, new FollowParentGoal(this, 1.0D));
    goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
    goalSelector.addGoal(5, new RandomSwimmingGoal(this, 1.0D, 120));
    goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
    goalSelector.addGoal(7, new RandomLookAroundGoal(this));
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return getBreedingIngredient().test(stack);
  }

  @Nullable
  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
    return ModEntities.DUCK.get().create(level);
  }

  @Override
  public void aiStep() {
    super.aiStep();
    this.oFlap = this.flap;
    this.oFlapSpeed = this.flapSpeed;
    this.flapSpeed = (float) ((double) this.flapSpeed + (double) (this.onGround() ? -1 : 4) * 0.3D);
    this.flapSpeed = Mth.clamp(this.flapSpeed, 0.0F, 1.0F);
    if (!this.isInWater() && !this.onGround() && this.flapping < 1.0F) {
      this.flapping = 1.0F;
    }

    this.flapping = (float) ((double) this.flapping * 0.9D);
    Vec3 movement = this.getDeltaMovement();
    if (!this.onGround() && movement.y < 0.0D) {
      this.setDeltaMovement(movement.multiply(1.0D, 0.6D, 1.0D));
    }

    this.flap += this.flapping * 2.0F;
  }

  @Override
  protected void jumpInLiquid(TagKey<Fluid> fluidTag) {
    this.setDeltaMovement(this.getDeltaMovement().add(0, this.getNavigation().canFloat() ? 0.039 : 0.2, 0.0));
  }

  @Nullable
  @Override
  protected SoundEvent getAmbientSound() {
    // TODO(F3 sounds): the original duck ambient sound is commented out in the source.
    return null;
  }

  @Override
  protected SoundEvent getSwimSound() {
    return ModSounds.DUCK_SWIM.get();
  }
}
