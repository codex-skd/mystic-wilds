package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.item.ClamBucketItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

public class ClamEntity extends WaterAnimal {
  public static final EntityDataAccessor<Boolean> IS_ENDER =
      SynchedEntityData.defineId(ClamEntity.class, EntityDataSerializers.BOOLEAN);
  public static final EntityDataAccessor<Integer> AGE =
      SynchedEntityData.defineId(ClamEntity.class, EntityDataSerializers.INT);
  private static final EntityDataAccessor<Boolean> FROM_BUCKET =
      SynchedEntityData.defineId(ClamEntity.class, EntityDataSerializers.BOOLEAN);

  public ClamEntity(EntityType<? extends WaterAnimal> type, Level level) {
    super(type, level);
  }

  @Override
  protected void defineSynchedData(SynchedEntityData.Builder builder) {
    super.defineSynchedData(builder);
    builder.define(IS_ENDER, ConfigManager.CLAM_CONFIG.getEnderChance() != 0 && this.random.nextInt(ConfigManager.CLAM_CONFIG.getEnderChance()) == 0);
    builder.define(AGE, this.random.nextInt(ConfigManager.CLAM_CONFIG.getInitialAge()));
    builder.define(FROM_BUCKET, false);
  }

  @Override
  protected void registerGoals() {
  }

  private boolean fromBucket() {
    return this.entityData.get(FROM_BUCKET);
  }

  public void setFromBucket(boolean fromBucket) {
    this.entityData.set(FROM_BUCKET, fromBucket);
  }

  @Override
  public void addAdditionalSaveData(CompoundTag compound) {
    super.addAdditionalSaveData(compound);
    compound.putBoolean("isEnder", getEntityData().get(IS_ENDER));
    compound.putInt("age", getEntityData().get(AGE));
    compound.putBoolean("FromBucket", this.fromBucket());
  }

  @Override
  public void readAdditionalSaveData(CompoundTag compound) {
    super.readAdditionalSaveData(compound);
    getEntityData().set(IS_ENDER, compound.getBoolean("isEnder"));
    getEntityData().set(AGE, compound.getInt("age"));
    this.setFromBucket(compound.getBoolean("FromBucket"));
  }

  public static AttributeSupplier.Builder attributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20D).add(Attributes.MOVEMENT_SPEED, 0).add(Attributes.KNOCKBACK_RESISTANCE, 5D);
  }

  @Override
  public void push(double x, double y, double z) {
  }

  @Override
  public void aiStep() {
    super.aiStep();
    if (this.isInWater() && !this.onGround()) {
      this.setDeltaMovement(this.getDeltaMovement().add(0, -0.05, 0));
    }
    getEntityData().set(AGE, getEntityData().get(AGE) + 1);
    if (this.level().isClientSide) {
      if (getEntityData().get(AGE) > ConfigManager.CLAM_CONFIG.getMaxAge()) {
        if (getEntityData().get(IS_ENDER)) {
          this.level().addParticle(ParticleTypes.PORTAL,
              this.getX() + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(),
              this.getY() + this.random.nextDouble() * (double) this.getBbHeight() - 0.25D,
              this.getZ() + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(),
              (this.random.nextDouble() - 0.5D) * 2.0D, -this.random.nextDouble(), (this.random.nextDouble() - 0.5D) * 2.0D);
        } else if (this.random.nextInt(12) == 0) {
          for (int i = 0; i < 2; ++i) {
            this.level().addParticle(getEntityData().get(IS_ENDER) ? ParticleTypes.PORTAL
                    : this.random.nextInt(5) == 0 ? ParticleTypes.BUBBLE_POP : ParticleTypes.BUBBLE,
                this.getX() + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(),
                this.getY() + this.random.nextDouble() * (double) this.getBbHeight() - 0.25D,
                this.getZ() + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(),
                (this.random.nextDouble() - 0.5D) * 2.0D, -this.random.nextDouble(), (this.random.nextDouble() - 0.5D) * 2.0D);
          }
        }
      }
    }
  }

  @Override
  public boolean requiresCustomPersistence() {
    return super.requiresCustomPersistence() || this.fromBucket();
  }

  @Override
  public boolean removeWhenFarAway(double distanceToClosestPlayer) {
    return !this.fromBucket() && !this.hasCustomName();
  }

  @Override
  protected InteractionResult mobInteract(Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    if (stack.is(Items.WATER_BUCKET)) {
      player.playSound(SoundEvents.BUCKET_FILL_FISH, 1.0F, 1.0F);
      ItemStack bucket = ClamBucketItem.createFilledBucket(this);
      ItemStack result = ItemUtils.createFilledResult(stack, player, bucket, false);
      player.setItemInHand(hand, result);
      this.discard();
      return InteractionResult.sidedSuccess(this.level().isClientSide);
    }
    return super.mobInteract(player, hand);
  }

  public static boolean checkClamSpawnRules(EntityType<? extends ClamEntity> type, LevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
    return level.getBlockState(pos).is(Blocks.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER);
  }
}
