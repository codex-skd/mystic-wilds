package com.skd.mysticwilds.entity;

import com.google.common.collect.Sets;
import com.skd.mysticwilds.entity.ai.StalkGoal;
import com.skd.mysticwilds.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.InteractGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.EntityTeleportEvent;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;

@SuppressWarnings("deprecation")
public class EnderminiEntity extends PathfinderMob {
  private static final Set<Block> CARRIABLE_BLOCKS = Sets.newIdentityHashSet();
  private static final EntityDataAccessor<Optional<BlockState>> CARRIED_BLOCK =
      SynchedEntityData.defineId(EnderminiEntity.class, EntityDataSerializers.OPTIONAL_BLOCK_STATE);
  private static final EntityDataAccessor<Boolean> SCREAMING =
      SynchedEntityData.defineId(EnderminiEntity.class, EntityDataSerializers.BOOLEAN);
  private int lastCreepySound;
  private int targetChangeTime;

  public EnderminiEntity(EntityType<? extends EnderminiEntity> type, Level level) {
    super(type, level);
    this.setPathfindingMalus(PathType.WATER, -1.0F);
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(0, new FloatGoal(this));
    goalSelector.addGoal(1, new StareGoal(this));
    goalSelector.addGoal(1, new PanicGoal(this, 1.5D));
    goalSelector.addGoal(2, new StalkGoal(this, 2.0D, false));
    goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D, 0.0F));
    goalSelector.addGoal(8, new InteractGoal(this, Player.class, 32.0F, 1.0F));
    goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    goalSelector.addGoal(10, new PlaceBlockGoal(this));
    goalSelector.addGoal(11, new TakeBlockGoal(this));
    targetSelector.addGoal(1, new FindPlayerGoal(this));
    targetSelector.addGoal(2, new HurtByTargetGoal(this, Player.class));
    targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Endermite.class, true, false));
  }

  public static AttributeSupplier.Builder attributes() {
    return Monster.createMonsterAttributes()
        .add(Attributes.MAX_HEALTH, 10.0D)
        .add(Attributes.MOVEMENT_SPEED, 0.35D)
        .add(Attributes.ATTACK_DAMAGE, 0.5D)
        .add(Attributes.FOLLOW_RANGE, 64.0D)
        // Replaces the 1.18 maxUpStep field.
        .add(Attributes.STEP_HEIGHT, 1.0D);
  }

  @Override
  public void setTarget(@Nullable LivingEntity entity) {
    super.setTarget(entity);
    if (entity == null) {
      this.targetChangeTime = 0;
      this.entityData.set(SCREAMING, false);
    } else {
      this.targetChangeTime = this.tickCount;
      this.entityData.set(SCREAMING, true);
    }
  }

  @Override
  protected void defineSynchedData(SynchedEntityData.Builder builder) {
    super.defineSynchedData(builder);
    builder.define(CARRIED_BLOCK, Optional.empty());
    builder.define(SCREAMING, false);
  }

  public void playEnderminiSound() {
    if (this.tickCount >= this.lastCreepySound + 400) {
      this.lastCreepySound = this.tickCount;

      if (!this.isSilent()) {
        this.level().playSound(null, this.getX(), this.getY() + (double) this.getEyeHeight(), this.getZ(),
            ModSounds.ENDERMINI_STARE.get(), this.getSoundSource(), 2.5F, 1.0F);
      }
    }
  }

  @Override
  public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
    if (SCREAMING.equals(key) && this.isScreaming() && this.level().isClientSide) {
      this.playEnderminiSound();
    }

    super.onSyncedDataUpdated(key);
  }

  @Override
  public void addAdditionalSaveData(CompoundTag compound) {
    super.addAdditionalSaveData(compound);
    BlockState state = getHeldBlockState();

    if (state != null) {
      compound.putShort("carried", (short) Block.getId(state));
    }
  }

  @Override
  public void readAdditionalSaveData(CompoundTag compound) {
    super.readAdditionalSaveData(compound);
    BlockState state = null;

    if (compound.contains("carried", 8)) {
      state = Block.stateById(compound.getShort("carried"));
    }

    if (state == null || state.isAir()) {
      state = null;
    }

    this.setHeldBlock(state);
  }

  @Override
  public void aiStep() {
    if (this.level().isClientSide) {
      for (int i = 0; i < 2; ++i) {
        this.level().addParticle(ParticleTypes.PORTAL,
            this.getX() + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(),
            this.getY() + this.random.nextDouble() * (double) this.getBbHeight() - 0.25D,
            this.getZ() + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(),
            (this.random.nextDouble() - 0.5D) * 2.0D, -this.random.nextDouble(), (this.random.nextDouble() - 0.5D) * 2.0D);
      }
    }

    this.jumping = false;
    super.aiStep();
  }

  @Override
  protected void customServerAiStep() {
    if (this.isInWaterOrRain()) {
      this.hurt(this.damageSources().drown(), 1.0F);
    }

    if (this.tickCount >= this.targetChangeTime + 600) {
      if (this.level().canSeeSkyFromBelowWater(blockPosition()) && this.random.nextFloat() * 30.0F < 1.2F) {
        this.setTarget(null);
        this.teleportRandomly();
      }
    }

    super.customServerAiStep();
  }

  protected boolean teleportRandomly() {
    double x = this.getX() + (this.random.nextDouble() - 0.5D) * 64.0D;
    double y = this.getY() + (double) (this.random.nextInt(64) - 32);
    double z = this.getZ() + (this.random.nextDouble() - 0.5D) * 64.0D;
    return this.teleport(x, y, z);
  }

  protected boolean teleportToEntity(Entity entity) {
    Vec3 direction = new Vec3(this.getX() - entity.getX(),
        this.getBoundingBox().minY + (double) (this.getBbHeight() / 2.0F) - entity.getY() + (double) entity.getEyeHeight(), this.getZ() - entity.getZ());
    direction = direction.normalize();
    double x = this.getX() + (this.random.nextDouble() - 0.5D) * 8.0D - direction.x * 16.0D;
    double y = this.getY() + (double) (this.random.nextInt(16) - 8) - direction.y * 16.0D;
    double z = this.getZ() + (this.random.nextDouble() - 0.5D) * 8.0D - direction.z * 16.0D;
    return this.teleport(x, y, z);
  }

  private boolean teleport(double x, double y, double z) {
    BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos(x, y, z);

    while (mutablePos.getY() > this.level().getMinBuildHeight() && !this.level().getBlockState(mutablePos).blocksMotion()) {
      mutablePos.move(Direction.DOWN);
    }

    BlockState state = this.level().getBlockState(mutablePos);
    boolean blocksMotion = state.blocksMotion();
    boolean water = state.getFluidState().is(FluidTags.WATER);
    if (blocksMotion && !water) {
      EntityTeleportEvent.EnderEntity event = EventHooks.onEnderTeleport(this, x, y, z);
      if (event.isCanceled()) {
        return false;
      }
      boolean teleported = this.randomTeleport(event.getTargetX(), event.getTargetY(), event.getTargetZ(), true);
      if (teleported && !this.isSilent()) {
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.ENDERMINI_PORTAL.get(), this.getSoundSource(), 1.0F, 1.0F);
        this.playSound(ModSounds.ENDERMINI_PORTAL.get(), 1.0F, 1.0F);
      }

      return teleported;
    } else {
      return false;
    }
  }

  @Override
  protected SoundEvent getAmbientSound() {
    return this.isScreaming() ? ModSounds.ENDERMINI_SCREAM.get() : ModSounds.ENDERMINI_IDLE.get();
  }

  @Override
  protected SoundEvent getHurtSound(DamageSource source) {
    return ModSounds.ENDERMINI_HIT.get();
  }

  @Override
  protected SoundEvent getDeathSound() {
    return ModSounds.ENDERMINI_DEATH.get();
  }

  @Override
  protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
    super.dropCustomDeathLoot(level, source, recentlyHit);
    BlockState state = this.getHeldBlockState();

    if (state != null) {
      Item item = Item.byBlock(state.getBlock());
      this.spawnAtLocation(new ItemStack(item, 1), 0.0F);
    }
  }

  private void setHeldBlock(@Nullable BlockState state) {
    this.entityData.set(CARRIED_BLOCK, Optional.ofNullable(state));
  }

  @Nullable
  public BlockState getHeldBlockState() {
    return this.entityData.get(CARRIED_BLOCK).orElse(null);
  }

  @Override
  public boolean hurt(DamageSource source, float amount) {
    if (isInvulnerableTo(source)) {
      return false;
    } else if (source.is(DamageTypeTags.IS_PROJECTILE)) {
      for (int i = 0; i < 64; ++i) {
        if (this.teleportRandomly()) {
          return true;
        }
      }

      return false;
    } else {
      boolean flag = super.hurt(source, amount);

      if (source.is(DamageTypeTags.BYPASSES_ARMOR) && this.random.nextInt(10) != 0) {
        this.teleportRandomly();
      }

      return flag;
    }
  }

  public static void setCarriable(Block block, boolean canCarry) {
    if (canCarry) {
      CARRIABLE_BLOCKS.add(block);
    } else {
      CARRIABLE_BLOCKS.remove(block);
    }
  }

  public static boolean getCarriable(Block block) {
    return CARRIABLE_BLOCKS.contains(block);
  }

  public boolean isScreaming() {
    return this.entityData.get(SCREAMING);
  }

  private boolean shouldFollowPlayer(Player player) {
    ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);

    if (head.is(Items.PUMPKIN)) {
      return false;
    } else {
      Vec3 view = player.getViewVector(1.0F).normalize();
      Vec3 direction = new Vec3(this.getX() - player.getX(),
          this.getBoundingBox().minY + (double) this.getEyeHeight() - (player.getY() + (double) player.getEyeHeight()), this.getZ() - player.getZ());
      double length = direction.length();
      direction = direction.normalize();
      double dot = view.dot(direction);
      return dot > 1.0D - 0.025D / length && player.hasLineOfSight(this);
    }
  }

  private boolean shouldAttackPlayer(Player player) {
    ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
    if (head.is(Blocks.CARVED_PUMPKIN.asItem())) {
      return false;
    }
    // TODO(F3 compat): the original also checked another mod's end_veil effect/enchantment.
    Vec3 view = player.getViewVector(1.0F).normalize();
    Vec3 direction = new Vec3(this.getX() - player.getX(),
        this.getBoundingBox().minY + (double) this.getEyeHeight() - (player.getY() + (double) player.getEyeHeight()), this.getZ() - player.getZ());
    double length = direction.length();
    direction = direction.normalize();
    double dot = view.dot(direction);
    return dot > 1.0D - 0.025D / length && player.hasLineOfSight(this);
  }

  public void setCarriedBlock(@Nullable BlockState state) {
    this.entityData.set(CARRIED_BLOCK, Optional.ofNullable(state));
  }

  static {
    CARRIABLE_BLOCKS.add(Blocks.GRASS_BLOCK);
    CARRIABLE_BLOCKS.add(Blocks.DIRT);
    CARRIABLE_BLOCKS.add(Blocks.SAND);
    CARRIABLE_BLOCKS.add(Blocks.GRAVEL);
    CARRIABLE_BLOCKS.add(Blocks.DANDELION);
    CARRIABLE_BLOCKS.add(Blocks.POPPY);
    CARRIABLE_BLOCKS.add(Blocks.BROWN_MUSHROOM);
    CARRIABLE_BLOCKS.add(Blocks.RED_MUSHROOM);
    CARRIABLE_BLOCKS.add(Blocks.TNT);
    CARRIABLE_BLOCKS.add(Blocks.CACTUS);
    CARRIABLE_BLOCKS.add(Blocks.CLAY);
    CARRIABLE_BLOCKS.add(Blocks.PUMPKIN);
    CARRIABLE_BLOCKS.add(Blocks.MELON);
    CARRIABLE_BLOCKS.add(Blocks.MYCELIUM);
    CARRIABLE_BLOCKS.add(Blocks.NETHERRACK);
  }

  public static boolean checkMonsterSpawnRules(EntityType<EnderminiEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
    return checkMobSpawnRules(type, level, reason, pos, random);
  }

  static class FindPlayerGoal extends NearestAttackableTargetGoal<Player> {
    private final EnderminiEntity enderman;
    private Player player;
    private int aggroTime;
    private int teleportTime;
    private final TargetingConditions startAggroTargetConditions;
    private final TargetingConditions continueAggroTargetConditions = TargetingConditions.forCombat().ignoreInvisibilityTesting();

    public FindPlayerGoal(EnderminiEntity enderman) {
      super(enderman, Player.class, false);
      this.enderman = enderman;
      this.startAggroTargetConditions = TargetingConditions.forCombat().range(this.getFollowDistance())
          .selector(candidate -> enderman.shouldAttackPlayer((Player) candidate));
    }

    @Override
    public boolean canUse() {
      this.player = this.enderman.level().getNearestPlayer(this.startAggroTargetConditions, this.enderman);
      return this.player != null;
    }

    @Override
    public void start() {
      this.aggroTime = 5;
      this.teleportTime = 0;
    }

    @Override
    public void stop() {
      this.player = null;
      super.stop();
    }

    @Override
    public boolean canContinueToUse() {
      if (this.player != null) {
        if (!this.enderman.shouldAttackPlayer(this.player)) {
          return false;
        } else {
          this.enderman.lookAt(this.player, 10.0F, 10.0F);
          return true;
        }
      } else {
        return this.target != null && this.continueAggroTargetConditions.test(this.enderman, this.target) || super.canContinueToUse();
      }
    }

    @Override
    public void tick() {
      if (this.player != null) {
        if (--this.aggroTime <= 0) {
          this.target = this.player;
          this.player = null;
          super.start();
        }
      } else {
        if (this.target != null && !this.enderman.isPassenger()) {
          if (this.enderman.shouldAttackPlayer((Player) this.target)) {
            if (this.target.distanceToSqr(this.enderman) < 16.0D) {
              this.enderman.teleportRandomly();
            }

            this.teleportTime = 0;
          } else if (this.target.distanceToSqr(this.enderman) > 256.0D && this.teleportTime++ >= 30 && this.enderman.teleportToEntity(this.target)) {
            this.teleportTime = 0;
          }
        }

        super.tick();
      }
    }
  }

  static class PlaceBlockGoal extends Goal {
    private final EnderminiEntity enderman;

    public PlaceBlockGoal(EnderminiEntity enderman) {
      this.enderman = enderman;
    }

    @Override
    public boolean canUse() {
      if (this.enderman.getHeldBlockState() == null) {
        return false;
      } else if (!EventHooks.canEntityGrief((ServerLevel) this.enderman.level(), this.enderman)) {
        // TODO(neoforge-batch2): Forge's ForgeEventFactory.getMobGriefingEvent(Level, Entity) became
        // NeoForge's EventHooks.canEntityGrief(ServerLevel, Entity); the cast matches vanilla EnderMan
        // goals, which only run on the server level.
        return false;
      } else {
        return this.enderman.getRandom().nextInt(2000) == 0;
      }
    }

    @Override
    public void tick() {
      RandomSource random = this.enderman.getRandom();
      Level world = this.enderman.level();
      int x = Mth.floor(this.enderman.getX() - 1.0D + random.nextDouble() * 2.0D);
      int y = Mth.floor(this.enderman.getY() + random.nextDouble() * 2.0D);
      int z = Mth.floor(this.enderman.getZ() - 1.0D + random.nextDouble() * 2.0D);
      BlockPos pos = new BlockPos(x, y, z);
      BlockState state = world.getBlockState(pos);
      BlockPos belowPos = pos.below();
      BlockState below = world.getBlockState(belowPos);
      BlockState held = this.enderman.getHeldBlockState();
      if (held != null) {
        held = Block.updateFromNeighbourShapes(held, this.enderman.level(), pos);
        if (this.canPlaceBlock(world, pos, held, state, below, belowPos)
            && !EventHooks.onBlockPlace(enderman, net.neoforged.neoforge.common.util.BlockSnapshot.create(world.dimension(), world, belowPos), Direction.UP)) {
          world.setBlock(pos, held, 3);
          this.enderman.setCarriedBlock(null);
        }
      }
    }

    private boolean canPlaceBlock(Level level, BlockPos pos, BlockState held, BlockState state, BlockState below, BlockPos belowPos) {
      return state.isAir() && !below.isAir() && !below.is(Blocks.BEDROCK)
          && below.isCollisionShapeFullBlock(level, belowPos)
          && held.canSurvive(level, pos)
          && level.getEntities(this.enderman, AABB.unitCubeFromLowerCorner(Vec3.atLowerCornerOf(pos))).isEmpty();
    }
  }

  static class StareGoal extends Goal {
    private final EnderminiEntity enderman;

    public StareGoal(EnderminiEntity enderman) {
      this.enderman = enderman;
      this.setFlags(EnumSet.of(Goal.Flag.JUMP, Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
      LivingEntity target = this.enderman.getTarget();
      if (!(target instanceof Player player)) {
        return false;
      } else {
        double distance = target.distanceToSqr(this.enderman);
        return !(distance > 256.0D) && this.enderman.shouldAttackPlayer(player);
      }
    }

    @Override
    public void start() {
      this.enderman.getNavigation().stop();
    }
  }

  static class TakeBlockGoal extends Goal {
    private final EnderminiEntity enderman;

    public TakeBlockGoal(EnderminiEntity enderman) {
      this.enderman = enderman;
    }

    @Override
    public boolean canUse() {
      if (this.enderman.getHeldBlockState() != null) {
        return false;
      } else if (!EventHooks.canEntityGrief((ServerLevel) this.enderman.level(), this.enderman)) {
        // TODO(neoforge-batch2): Forge's ForgeEventFactory.getMobGriefingEvent(Level, Entity) became
        // NeoForge's EventHooks.canEntityGrief(ServerLevel, Entity); the cast matches vanilla EnderMan
        // goals, which only run on the server level.
        return false;
      } else {
        return this.enderman.getRandom().nextInt(20) == 0;
      }
    }

    @Override
    public void tick() {
      RandomSource random = this.enderman.getRandom();
      Level world = this.enderman.level();
      int x = Mth.floor(this.enderman.getX() - 2.0D + random.nextDouble() * 4.0D);
      int y = Mth.floor(this.enderman.getY() + random.nextDouble() * 3.0D);
      int z = Mth.floor(this.enderman.getZ() - 2.0D + random.nextDouble() * 4.0D);
      BlockPos pos = new BlockPos(x, y, z);
      BlockState state = world.getBlockState(pos);
      Vec3 from = new Vec3((double) Mth.floor(this.enderman.getX()) + 0.5D, (double) y + 0.5D, (double) Mth.floor(this.enderman.getZ()) + 0.5D);
      Vec3 to = new Vec3((double) x + 0.5D, (double) y + 0.5D, (double) z + 0.5D);
      BlockHitResult hit = world.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.enderman));
      boolean visible = hit.getType() != HitResult.Type.MISS && hit.getBlockPos().equals(pos);
      if (state.is(BlockTags.ENDERMAN_HOLDABLE) && visible) {
        this.enderman.setCarriedBlock(state);
        world.removeBlock(pos, false);
      }
    }
  }
}
