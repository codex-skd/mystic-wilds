package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.init.ModSounds;
import com.skd.mysticwilds.init.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.OcelotAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

public class LavaCatEntity extends TamableAnimal {
  private static final EntityDataAccessor<Boolean> IS_LAVA =
      SynchedEntityData.defineId(LavaCatEntity.class, EntityDataSerializers.BOOLEAN);
  private static final ResourceLocation OBSIDIAN_SPEED_ID =
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "obsidian_speed");
  private static final AttributeModifier OBSIDIAN_SPEED = new AttributeModifier(OBSIDIAN_SPEED_ID, -0.05D,
      AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);

  public LavaCatEntity(EntityType<? extends TamableAnimal> type, Level level) {
    super(type, level);
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(1, new FloatGoal(this));
    goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
    goalSelector.addGoal(3, new TemptGoal(this, 0.6D, Ingredient.of(Items.BLAZE_ROD), false));
    goalSelector.addGoal(5, new FollowOwnerGoal(this, 1.0D, 10.0F, 5.0F));
    goalSelector.addGoal(7, new LeapAtTargetGoal(this, 0.3F));
    goalSelector.addGoal(8, new OcelotAttackGoal(this));
    goalSelector.addGoal(9, new BreedGoal(this, 0.8D));
    goalSelector.addGoal(10, new RandomStrollGoal(this, 0.8D, 1));
    goalSelector.addGoal(11, new LookAtPlayerGoal(this, Player.class, 10.0F));
    this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
    this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
    this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
  }

  public static boolean placement(EntityType<? extends Animal> type, LevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
    return level.getBlockState(pos.below()).is(ModTags.Blocks.SUPPORTS_LAVA_CAT_SPAWN);
  }

  @Override
  protected void defineSynchedData(SynchedEntityData.Builder builder) {
    super.defineSynchedData(builder);
    builder.define(IS_LAVA, true);
  }

  @Override
  public void customServerAiStep() {
    if (this.getMoveControl().hasWanted()) {
      double speed = this.getMoveControl().getSpeedModifier();

      if (speed == 0.6D) {
        this.setShiftKeyDown(true);
        this.setSprinting(false);
      } else if (speed == 1.33D) {
        this.setShiftKeyDown(false);
        this.setSprinting(true);
      } else {
        this.setShiftKeyDown(false);
        this.setSprinting(false);
      }
    } else {
      this.setShiftKeyDown(false);
      this.setSprinting(false);
    }
  }

  @Override
  public boolean removeWhenFarAway(double distance) {
    return !this.isTame() && this.tickCount > 2400;
  }

  public static AttributeSupplier.Builder attributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0D).add(Attributes.MOVEMENT_SPEED, 0.25D).add(Attributes.ATTACK_DAMAGE, 2.0D);
  }

  @Override
  public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
    return false;
  }

  @Nullable
  @Override
  protected SoundEvent getAmbientSound() {
    if (this.isTame()) {
      if (this.isInLove()) {
        return ModSounds.LAVA_CAT_PURR.get();
      } else {
        return this.random.nextInt(4) == 0 ? ModSounds.LAVA_CAT_PURREOW.get() : ModSounds.LAVA_CAT_AMBIENT.get();
      }
    } else {
      return null;
    }
  }

  @Override
  protected SoundEvent getHurtSound(DamageSource source) {
    return ModSounds.LAVA_CAT_HURT.get();
  }

  @Override
  protected SoundEvent getDeathSound() {
    return ModSounds.LAVA_CAT_DEATH.get();
  }

  @Override
  protected float getSoundVolume() {
    return 0.4F;
  }

  @Override
  public boolean doHurtTarget(Entity entity) {
    // TODO(verify): the original built a custom "mob" damage source that scaled with difficulty,
    // set fire and bypassed armor while in lava form. 1.21.1 damage sources are registry-backed,
    // so this uses the vanilla mob attack source and keeps the 3/6 damage split.
    float amount = getIsLava() ? 3.0F : 6.0F;
    return entity.hurt(this.level().damageSources().mobAttack(this), amount);
  }

  // The original overrode setSecondsOnFire to keep lava cats from burning. 1.21.1 splits that
  // method into igniteForTicks/setRemainingFireTicks (igniteForSeconds is final), so both are
  // neutralized here.
  @Override
  public void igniteForTicks(int ticks) {
  }

  @Override
  public void setRemainingFireTicks(int ticks) {
  }

  @Override
  public boolean hurt(DamageSource source, float amount) {
    if (this.isInvulnerableTo(source)) {
      return false;
    } else {
      this.setOrderedToSit(false);

      if (source.is(DamageTypeTags.IS_FIRE)) {
        return false;
      }

      if (source.is(DamageTypes.WITHER) || source.is(DamageTypes.FALLING_ANVIL)) {
        return false;
      }

      boolean lava = getIsLava();

      if (!lava && !source.is(DamageTypeTags.WITCH_RESISTANT_TO)) {
        amount /= 2;
      }

      if (lava && source.is(DamageTypeTags.WITCH_RESISTANT_TO)) {
        amount /= 2;
      }

      if (isTame() && source.getEntity() != null && source.getEntity() == getOwner() && !source.getEntity().isShiftKeyDown()) {
        return false;
      }

      return super.hurt(source, amount);
    }
  }

  @Override
  public boolean canBeAffected(MobEffectInstance effect) {
    if (effect.getEffect().is(MobEffects.POISON) || effect.getEffect().is(MobEffects.WITHER)) {
      return false;
    }

    return super.canBeAffected(effect);
  }

  @Override
  public InteractionResult mobInteract(Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    Item item = stack.getItem();
    if (this.level().isClientSide) {
      boolean flag = this.isOwnedBy(player) || this.isTame() || item == Items.BLAZE_ROD && !this.isTame();
      return flag ? InteractionResult.CONSUME : InteractionResult.PASS;
    } else {
      if (this.isTame()) {
        if (this.isFood(stack) && this.getHealth() < this.getMaxHealth()) {
          if (!player.isCreative()) {
            stack.shrink(1);
          }

          this.heal(2F);
          return InteractionResult.SUCCESS;
        }

        InteractionResult result = super.mobInteract(player, hand);
        if ((!result.consumesAction() || this.isBaby()) && this.isOwnedBy(player)) {
          this.setOrderedToSit(!this.isOrderedToSit());
          this.jumping = false;
          this.getNavigation().stop();
          this.setTarget(null);
          return InteractionResult.SUCCESS;
        }

        return result;
      } else if (item == Items.BLAZE_ROD) {
        if (!player.isCreative()) {
          stack.shrink(1);
        }

        if (this.random.nextInt(3) == 0 && !ForgeEventFactory.onAnimalTame(this, player)) {
          this.tame(player);
          this.getNavigation().stop();
          this.setTarget(null);
          this.setOrderedToSit(true);
          this.level().broadcastEntityEvent(this, (byte) 7);
        } else {
          this.level().broadcastEntityEvent(this, (byte) 6);
        }

        return InteractionResult.SUCCESS;
      }

      return super.mobInteract(player, hand);
    }
  }

  @Nullable
  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
    LavaCatEntity lavaCat = ModEntities.LAVA_CAT.get().create(level);

    if (this.isTame() && lavaCat != null) {
      lavaCat.setOwnerUUID(this.getOwnerUUID());
      lavaCat.setTame(true, true);
      lavaCat.setIsLava(getIsLava());
    }

    return lavaCat;
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return stack.is(Items.BLAZE_POWDER);
  }

  @Override
  public boolean canMate(Animal other) {
    if (other == this) {
      return false;
    } else if (!this.isTame()) {
      return false;
    } else if (!(other instanceof LavaCatEntity lavaCat)) {
      return false;
    } else {
      if (!lavaCat.isTame()) {
        return false;
      } else {
        return this.isInLove() && lavaCat.isInLove();
      }
    }
  }

  public boolean getIsLava() {
    return this.entityData.get(IS_LAVA);
  }

  public void setIsLava(boolean val) {
    this.entityData.set(IS_LAVA, val);
    AttributeInstance instance = this.getAttribute(Attributes.MOVEMENT_SPEED);
    if (instance != null) {
      if (val && instance.hasModifier(OBSIDIAN_SPEED_ID)) {
        instance.removeModifier(OBSIDIAN_SPEED_ID);
      } else if (!instance.hasModifier(OBSIDIAN_SPEED_ID)) {
        instance.addTransientModifier(OBSIDIAN_SPEED);
      }
    }
  }

  @Override
  public void tick() {
    super.tick();

    if (getIsLava() && this.level().isRainingAt(blockPosition()) && this.level().canSeeSkyFromBelowWater(blockPosition()) && this.random.nextInt(30) == 0) {
      this.level().playSound(null, getX(), getY(), getZ(), ModSounds.LAVA_CAT_SIZZLE.get(), SoundSource.NEUTRAL, 0.2F, 1.3F);
    }

    if (getIsLava() && this.wasTouchingWater) {
      setIsLava(false);
    } else if (!getIsLava() && isInLava()) {
      setIsLava(true);
    }
  }

  @Override
  public void addAdditionalSaveData(CompoundTag compound) {
    super.addAdditionalSaveData(compound);
    compound.putBoolean("IsLava", getIsLava());
  }

  @Override
  public void readAdditionalSaveData(CompoundTag compound) {
    super.readAdditionalSaveData(compound);
    setIsLava(compound.getBoolean("IsLava"));
  }

  @Override
  public Component getName() {
    Component customName = this.getCustomName();
    if (customName != null) {
      return super.getName();
    } else {
      if (this.getIsLava()) {
        return Component.translatable("mystic_wilds.entity.lava_cat");
      } else {
        return Component.translatable("mystic_wilds.entity.obsidian_cat");
      }
    }
  }
}
