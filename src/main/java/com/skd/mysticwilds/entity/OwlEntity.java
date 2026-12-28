package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.init.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class OwlEntity extends TamableAnimal implements FlyingAnimal {
  public float flap;
  public float flapSpeed;
  public float oFlapSpeed;
  public float oFlap;
  public float flapping = 1.0F;
  private float nextFlap = 1.0F;

  public OwlEntity(EntityType<? extends TamableAnimal> type, Level level) {
    super(type, level);
    this.moveControl = new FlyingMoveControl(this, 15, false);
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(0, new PanicGoal(this, 1.25D));
    goalSelector.addGoal(0, new FloatGoal(this));
    goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 8.0F));
    goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
    goalSelector.addGoal(2, new WaterAvoidingRandomFlyingGoal(this, 1.0D));
  }

  public static AttributeSupplier.Builder attributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 6.0D).add(Attributes.MOVEMENT_SPEED, 0.2D).add(Attributes.FLYING_SPEED, 0.55D);
  }

  @Override
  protected PathNavigation createNavigation(Level level) {
    FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
    navigation.setCanOpenDoors(false);
    navigation.setCanPassDoors(true);
    return navigation;
  }

  @Override
  public void tick() {
    super.tick();
    this.calculateFlapping();
  }

  private void calculateFlapping() {
    this.oFlap = this.flap;
    this.oFlapSpeed = this.flapSpeed;
    this.flapSpeed = (float) ((double) this.flapSpeed + (double) (this.onGround() ? -1 : 4) * 0.3D);
    this.flapSpeed = Mth.clamp(this.flapSpeed, 0.0F, 1.0F);

    if (!this.onGround() && this.flapping < 1.0F) {
      this.flapping = 1.0F;
    }

    this.flapping = (float) ((double) this.flapping * 0.9D);

    Vec3 movement = this.getDeltaMovement();
    if (!this.onGround() && movement.y < 0.0D) {
      this.setDeltaMovement(movement.x, movement.y * 0.6D, movement.z);
    }

    this.flap += this.flapping * 2.0F;
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return stack.is(ModTags.Items.OWL_FOOD);
  }

  public static boolean placement(EntityType<? extends Animal> type, LevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
    BlockState below = level.getBlockState(pos.below());
    Block block = below.getBlock();
    // TODO(verify): the original also allowed any wooden RotatedPillarBlock; the finer wood
    // check no longer exists in 1.21.1, so every RotatedPillarBlock is accepted here.
    return block instanceof LeavesBlock || block == Blocks.GRASS_BLOCK
        || block instanceof RotatedPillarBlock
        || block == Blocks.AIR && level.getMaxLocalRawBrightness(pos) > 8;
  }

  @Override
  public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
    return false;
  }

  @Override
  protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
  }

  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
    return ModEntities.OWL.get().create(level);
  }

  @Override
  public boolean doHurtTarget(Entity entity) {
    return entity.hurt(this.level().damageSources().mobAttack(this), 3.0F);
  }

  @Nullable
  @Override
  public SoundEvent getAmbientSound() {
    // TODO(F3 sounds): the original has no owl ambient sound yet.
    return null;
  }

  @Nullable
  @Override
  protected SoundEvent getHurtSound(DamageSource source) {
    // TODO(F3 sounds): the original has no owl hurt sound yet.
    return null;
  }

  @Nullable
  @Override
  protected SoundEvent getDeathSound() {
    // TODO(F3 sounds): the original has no owl death sound yet.
    return null;
  }

  @Override
  protected void playStepSound(BlockPos pos, BlockState state) {
    this.playSound(SoundEvents.PARROT_STEP, 0.15F, 1.0F);
  }

  @Override
  protected void onFlap() {
    this.playSound(SoundEvents.PARROT_FLY, 0.15F, 1.0F);
    this.nextFlap = this.flyDist + this.flapSpeed / 2.0F;
  }

  @Override
  protected boolean isFlapping() {
    return this.flyDist > this.nextFlap;
  }

  @Override
  public float getVoicePitch() {
    return getPitch(this.random);
  }

  private static float getPitch(RandomSource random) {
    return (random.nextFloat() - random.nextFloat()) * 0.2F + 1.0F;
  }

  @Override
  public SoundSource getSoundSource() {
    return SoundSource.NEUTRAL;
  }

  @Override
  public boolean isPushable() {
    return true;
  }

  @Override
  protected void doPush(Entity entity) {
    if (!(entity instanceof Player)) {
      super.doPush(entity);
    }
  }

  @Override
  public boolean hurt(DamageSource source, float amount) {
    if (this.isInvulnerableTo(source)) {
      return false;
    } else {
      return super.hurt(source, amount);
    }
  }

  @Override
  public boolean isFlying() {
    return !this.onGround();
  }
}
