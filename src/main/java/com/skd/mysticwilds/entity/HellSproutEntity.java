package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.init.ModItems;
import com.skd.mysticwilds.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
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
import net.minecraft.world.item.context.DirectionalPlaceContext;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.BlockSnapshot;
import net.neoforged.neoforge.event.EventHooks;
import org.jetbrains.annotations.Nullable;

public class HellSproutEntity extends Animal {
  public HellSproutEntity(EntityType<? extends HellSproutEntity> type, Level level) {
    super(type, level);
    this.xpReward = 3;
  }

  @Nullable
  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
    return ModEntities.HELL_SPROUT.get().create(level);
  }

  @Override
  public void aiStep() {
    if (this.level().isClientSide) {
      if (this.random.nextInt(7) == 0) {
        this.level().addParticle((this.random.nextInt(3) == 0 ? ParticleTypes.SMOKE : ParticleTypes.FLAME),
            this.getX() + (this.random.nextDouble() - 0.5D) * 0.5, this.getY() + 0.3 + (this.random.nextDouble() - 0.5D) * 0.5,
            this.getZ() + (this.random.nextDouble() - 0.5D) * 0.3, 0, 0, 0);
      }
    }
    super.aiStep();
  }

  @Override
  protected float getSoundVolume() {
    return 0.3F;
  }

  @Nullable
  @Override
  protected SoundEvent getAmbientSound() {
    if (this.random.nextInt(14) == 0) {
      return ModSounds.SPROUT_AMBIENT.get();
    }

    return null;
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(0, new FloatGoal(this));
    goalSelector.addGoal(1, new PanicGoal(this, 1.5D));
    goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
    goalSelector.addGoal(3, new TemptGoal(this, 1.25D, Ingredient.of(ModItems.COOKED_AUBERGINE.get()), false));
    goalSelector.addGoal(3, new PlantNetherWartGoal());
    goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
    goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
    goalSelector.addGoal(7, new RandomLookAroundGoal(this));
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return stack.is(ModItems.COOKED_AUBERGINE.get());
  }

  public static AttributeSupplier.Builder attributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 8.0D).add(Attributes.MOVEMENT_SPEED, 0.2D);
  }

  public class PlantNetherWartGoal extends Goal {
    private int ticker = 0;

    @Override
    public boolean canUse() {
      if (isBaby()) {
        return false;
      }
      if (onGround() && ticker >= 20) {
        ticker = 0;
        if (ConfigManager.HELL_SPROUT_CONFIG.getGrowChance() == 0) {
          return false;
        }
        BlockPos pos = BlockPos.containing(getX(), Math.round(getY()), getZ());
        BlockState state = level().getBlockState(pos);
        BlockState below = level().getBlockState(pos.below());
        if (canPlaceBlock(level(), pos, state, below)) {
          return getRandom().nextInt(ConfigManager.HELL_SPROUT_CONFIG.getGrowChance()) == 0;
        }
      }

      ticker++;
      return false;
    }

    @Override
    public void start() {
      RandomSource random = getRandom();
      BlockPos pos = BlockPos.containing(getX(), Math.round(getY()), getZ());
      BlockState netherWart = Blocks.NETHER_WART.defaultBlockState()
          .setValue(NetherWartBlock.AGE, random.nextInt(3) + random.nextInt(5) == 0 ? 1 : 0);

      if (!EventHooks.onBlockPlace(HellSproutEntity.this, BlockSnapshot.create(level().dimension(), level(), pos), Direction.UP)) {
        level().setBlock(pos, netherWart, 3);
      }
    }

    private boolean canPlaceBlock(Level world, BlockPos pos, BlockState state, BlockState below) {
      DirectionalPlaceContext context = new DirectionalPlaceContext(world, pos, Direction.DOWN, new ItemStack(Items.NETHER_WART), Direction.UP);
      if (!state.isAir() || !state.canBeReplaced(context)) {
        return false;
      }
      return below.canSustainPlant(world, pos.below(), Direction.UP, Blocks.NETHER_WART.defaultBlockState()).isTrue()
          || below.is(Blocks.SOUL_SAND);
    }
  }
}
