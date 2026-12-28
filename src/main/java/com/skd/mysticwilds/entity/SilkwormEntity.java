package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.init.ModItems;
import com.skd.mysticwilds.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class SilkwormEntity extends Animal {
  private static final EntityDataAccessor<Integer> SIZE =
      SynchedEntityData.defineId(SilkwormEntity.class, EntityDataSerializers.INT);
  private static final EntityDataAccessor<Integer> LEAVES_CONSUMED =
      SynchedEntityData.defineId(SilkwormEntity.class, EntityDataSerializers.INT);
  private static final int MAX_SIZE = 120;

  private ItemEntity leafTarget;
  private int lastTickPlayed = 0;

  public SilkwormEntity(EntityType<? extends Animal> type, Level level) {
    super(type, level);
    this.xpReward = 1;
  }

  public void setLeafTarget(ItemEntity leaf) {
    this.leafTarget = leaf;
  }

  public ItemEntity getLeafTarget() {
    return this.leafTarget;
  }

  @Nullable
  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
    return null;
  }

  @Override
  public boolean isFood(ItemStack stack) {
    // Animal#isFood is abstract in 1.21.1; the original silkworm ate and was tempted by leaves.
    return stack.is(ItemTags.LEAVES);
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(1, new FloatGoal(this));
    goalSelector.addGoal(2, new MeleeAttackGoal(this, 0.5D, false));
    goalSelector.addGoal(3, new RandomStrollGoal(this, 0.5D));
    goalSelector.addGoal(3, new TemptGoal(this, 0.9D, Ingredient.of(ItemTags.LEAVES), false));
    goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, SilkwormEntity.class, false));
  }

  @Override
  protected void defineSynchedData(SynchedEntityData.Builder builder) {
    super.defineSynchedData(builder);
    builder.define(SIZE, 0);
    builder.define(LEAVES_CONSUMED, 0);
  }

  public int getLeavesConsumed() {
    return this.entityData.get(LEAVES_CONSUMED);
  }

  public void setLeavesConsumed(int amount) {
    this.entityData.set(LEAVES_CONSUMED, amount);
  }

  public void resetLeaves() {
    this.entityData.set(LEAVES_CONSUMED, 0);
  }

  private boolean shouldPlaySound() {
    return (tickCount - lastTickPlayed) > 8;
  }

  public void eatLeaves() {
    incLeaves();
    for (int i = 0; i < 1 + this.random.nextInt(3); i++) {
      grow();
    }
    this.heal(1F);
    if (shouldPlaySound()) {
      this.level().playSound(null, getX(), getY(), getZ(), ModSounds.SILKWORM_EAT.get(), SoundSource.NEUTRAL, 0.5F, 1.2F + this.random.nextFloat() * 0.02F);
      lastTickPlayed = tickCount;
    }
  }

  private void incLeaves() {
    this.entityData.set(LEAVES_CONSUMED, getLeavesConsumed() + 1);
  }

  public int getSize() {
    return this.entityData.get(SIZE);
  }

  public void setSize(int size) {
    this.entityData.set(SIZE, size);
  }

  private void incSize() {
    if (!this.isBaby()) {
      this.entityData.set(SIZE, getSize() + 1);
    }
  }

  @Override
  public InteractionResult mobInteract(Player player, InteractionHand hand) {
    if (!player.level().isClientSide) {
      ItemStack stack = player.getItemInHand(hand);

      if (stack.is(ItemTags.LEAVES)) {
        if (!player.isCreative()) {
          stack.shrink(1);
        }
        eatLeaves();

        return InteractionResult.SUCCESS;
      }
    }

    return super.mobInteract(player, hand);
  }

  public static AttributeSupplier.Builder attributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0D).add(Attributes.MOVEMENT_SPEED, 0.15D);
  }

  @Override
  public boolean canTrample(BlockState state, BlockPos pos, float fallDistance) {
    return false;
  }

  @Override
  protected SoundEvent getAmbientSound() {
    if (this.level().random.nextInt(4) == 0) {
      return ModSounds.SILKWORM_AMBIENT.get();
    }

    return null;
  }

  @Override
  protected SoundEvent getHurtSound(DamageSource source) {
    return ModSounds.SILKWORM_HURT.get();
  }

  @Override
  protected SoundEvent getDeathSound() {
    return ModSounds.SILKWORM_DEATH.get();
  }

  @Override
  protected void playStepSound(BlockPos pos, BlockState state) {
    this.playSound(ModSounds.SILKWORM_STEP.get(), 0.15F, 1.3F + (this.level().random.nextFloat() - 0.5F));
  }

  @Override
  protected float getSoundVolume() {
    return 0.2F;
  }

  @Override
  public float getVoicePitch() {
    return 1.3F + this.random.nextFloat() - 0.5F;
  }

  @Override
  public void readAdditionalSaveData(CompoundTag compound) {
    super.readAdditionalSaveData(compound);
    setSize(compound.getInt("Size"));
    setLeavesConsumed(compound.getInt("Leaves"));
  }

  @Override
  public void addAdditionalSaveData(CompoundTag compound) {
    super.addAdditionalSaveData(compound);
    compound.putInt("Size", getSize());
    compound.putInt("Leaves", getLeavesConsumed());
  }

  @Override
  public boolean causeFallDamage(float distance, float damageMultiplier, DamageSource source) {
    // TODO(F3 fall sounds): the original replayed the block fall sound on landing; the 1.21.1
    // ForgeHooks.onLivingFall helper used by that code no longer exists.
    return false;
  }

  @Override
  public void tick() {
    super.tick();

    if (!this.level().isClientSide) {
      if (this.random.nextInt(ConfigManager.SILKWORM_CONFIG.getGrowthChance()) == 0) {
        grow();
      }
    }
  }

  public void grow() {
    int size = getSize();
    if (size == MAX_SIZE) {
      setSize(0);
      if (isEffectiveAi()) {
        int quantity = Math.max(1, Math.min(5, (this.random.nextInt(Math.max(getLeavesConsumed() % 8, 1)))));
        this.spawnAtLocation(ModItems.SILK_COCOON.get(), quantity);
        this.resetLeaves();
        this.level().playSound(null, getX(), getY(), getZ(), ModSounds.SILKWORM_PLOP.get(), SoundSource.NEUTRAL, 0.5F, 1.2F + this.random.nextFloat() - 0.5F);
      }
    } else {
      incSize();
    }
  }

  @Override
  public boolean doHurtTarget(Entity entity) {
    if (entity instanceof SilkwormEntity other) {
      if (other.getSize() > this.getSize()) {
        return false;
      }

      boolean result = entity.hurt(this.level().damageSources().mobAttack(this), Integer.MAX_VALUE);
      if (result) {
        grow();
      }
      return result;
    }
    return false;
  }

  // TODO(F3 entity tags): the original reported MobType.ARTHROPOD; 1.21.1 resolves mob types
  // through entity type tags, which belong to the data step.
}
