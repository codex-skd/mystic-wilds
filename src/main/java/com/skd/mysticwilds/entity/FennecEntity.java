package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.init.ModSounds;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NonTameRandomTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

public class FennecEntity extends TamableAnimal {
  private static final EntityDataAccessor<Float> DATA_HEALTH_ID =
      SynchedEntityData.defineId(FennecEntity.class, EntityDataSerializers.FLOAT);

  public FennecEntity(EntityType<? extends FennecEntity> type, Level level) {
    super(type, level);
    setTame(false, false);
    this.xpReward = 5;
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return stack.is(Items.CHICKEN);
  }

  @Nullable
  @Override
  protected SoundEvent getHurtSound(DamageSource source) {
    return ModSounds.FENNEC_BARK.get();
  }

  @Nullable
  @Override
  protected SoundEvent getDeathSound() {
    return ModSounds.FENNEC_DEATH.get();
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(0, new FloatGoal(this));
    goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
    goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
    goalSelector.addGoal(3, new TemptGoal(this, 1.25D, Ingredient.of(Items.CHICKEN), false));
    goalSelector.addGoal(4, new LeapAtTargetGoal(this, 0.4F));
    goalSelector.addGoal(5, new MeleeAttackGoal(this, 1.0D, true));
    goalSelector.addGoal(6, new FollowOwnerGoal(this, 1.0D, 10.0F, 2.0F));
    goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
    goalSelector.addGoal(7, new BreedGoal(this, 1.0D));
    goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    goalSelector.addGoal(8, new RandomStrollGoal(this, 1.0D));
    targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
    targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
    targetSelector.addGoal(3, new HurtByTargetGoal(this));
    targetSelector.addGoal(4, new NonTameRandomTargetGoal<>(this, Animal.class, false, e -> e instanceof Chicken || e instanceof Rabbit));
  }

  public static AttributeSupplier.Builder attributes() {
    // The original constructor applied setTame(false), which raised the wild attack damage to 5.
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0D).add(Attributes.MOVEMENT_SPEED, 0.3D).add(Attributes.ATTACK_DAMAGE, 5D);
  }

  @Override
  public void setTarget(@Nullable LivingEntity entity) {
    super.setTarget(entity);

    if (entity == null) {
      this.setAngry(false);
    } else if (!this.isTame()) {
      this.setAngry(true);
    }
  }

  @Override
  protected void customServerAiStep() {
    this.entityData.set(DATA_HEALTH_ID, this.getHealth());
  }

  @Override
  protected void defineSynchedData(SynchedEntityData.Builder builder) {
    super.defineSynchedData(builder);
    // entityData is not initialised yet here (1.21.1), so getHealth() would throw; customServerAiStep keeps it in sync.
    builder.define(DATA_HEALTH_ID, 1.0F);
  }

  @Override
  protected float getSoundVolume() {
    return 0.3F;
  }

  @Override
  public void addAdditionalSaveData(CompoundTag compound) {
    super.addAdditionalSaveData(compound);
  }

  @Override
  public void readAdditionalSaveData(CompoundTag compound) {
    super.readAdditionalSaveData(compound);
  }

  @Nullable
  @Override
  protected SoundEvent getAmbientSound() {
    if (this.isAngry()) {
      return ModSounds.FENNEC_AGGRO.get();
    } else {
      return ModSounds.FENNEC_IDLE.get();
    }
  }

  @Override
  public void aiStep() {
    super.aiStep();

    if (this.isAngry() && this.isSleeping()) {
      this.setInSittingPose(false);
    }

    if (!this.level().isClientSide && this.getTarget() == null && this.isAngry()) {
      this.setAngry(false);
    }
  }

  @Override
  public boolean hurt(DamageSource source, float amount) {
    if (isInvulnerableTo(source)) {
      return false;
    } else {
      Entity entity = source.getEntity();

      if (isSleeping()) {
        setInSittingPose(false);
      }

      this.setOrderedToSit(false);

      if (entity != null && !(entity instanceof Player) && !(entity instanceof Arrow)) {
        amount = (amount + 1.0F) / 2.0F;
      }

      return super.hurt(source, amount);
    }
  }

  @Override
  public boolean doHurtTarget(Entity entity) {
    boolean flag = entity.hurt(this.level().damageSources().mobAttack(this), (float) ((int) getAttributeValue(Attributes.ATTACK_DAMAGE)));

    if (flag) {
      // TODO(F3 enchantments): 1.21.1 resolves the old doEnchantDamageEffects through
      // enchantment effects on the damage source instead of a helper call.
      playSound(ModSounds.FENNEC_BITE.get(), 1.0F, 1.0F);
    }

    return flag;
  }

  @Override
  protected void applyTamingSideEffects() {
    if (this.isTame()) {
      this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(20.0D);
      this.setHealth(20.0F);
    } else {
      this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(10.0D);
    }

    this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(5.0D);
  }

  @Override
  public InteractionResult mobInteract(Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    Item item = stack.getItem();
    if (this.level().isClientSide) {
      boolean flag = this.isOwnedBy(player) || this.isTame() || item == Items.APPLE && !this.isTame();
      return flag ? InteractionResult.CONSUME : InteractionResult.PASS;
    } else {
      if (this.isTame()) {
        if (this.isFood(stack) && this.getHealth() < this.getMaxHealth()) {
          if (!player.isCreative()) {
            stack.shrink(1);
          }

          FoodProperties food = stack.get(DataComponents.FOOD);
          if (food != null) {
            this.heal((float) food.nutrition());
            return InteractionResult.SUCCESS;
          }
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
      } else if (item == Items.APPLE) {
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

  public boolean isAngry() {
    return (this.entityData.get(DATA_FLAGS_ID) & 2) != 0;
  }

  public void setAngry(boolean angry) {
    byte flags = this.entityData.get(DATA_FLAGS_ID);

    if (angry) {
      this.entityData.set(DATA_FLAGS_ID, (byte) (flags | 2));
    } else {
      this.entityData.set(DATA_FLAGS_ID, (byte) (flags & -3));
    }
  }

  @Override
  public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
    if (!(target instanceof Creeper) && !(target instanceof Ghast)) {
      if (target instanceof FennecEntity fennec) {
        if (fennec.isTame() && fennec.getOwner() == owner) {
          return false;
        }
      }

      if (target instanceof Player && owner instanceof Player playerOwner && !playerOwner.canHarmPlayer((Player) target)) {
        return false;
      } else {
        return !(target instanceof AbstractHorse) || !((AbstractHorse) target).isTamed();
      }
    } else {
      return false;
    }
  }

  @Override
  public boolean canBeLeashed() {
    return !this.isAngry() && super.canBeLeashed();
  }

  @Nullable
  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
    return ModEntities.FENNEC.get().create(level);
  }
}
