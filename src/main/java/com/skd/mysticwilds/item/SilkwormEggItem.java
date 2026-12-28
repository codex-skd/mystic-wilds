package com.skd.mysticwilds.item;

import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.entity.SilkwormEntity;
import com.skd.mysticwilds.init.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.Objects;

public class SilkwormEggItem extends Item {
  public SilkwormEggItem(Properties properties) {
    super(properties);
  }

  private InteractionResult doUseOn(UseOnContext context) {
    Level level = context.getLevel();
    if (level.isClientSide) {
      return InteractionResult.SUCCESS;
    }
    ItemStack stack = context.getItemInHand();
    BlockPos pos = context.getClickedPos();
    Direction direction = context.getClickedFace();
    BlockState state = level.getBlockState(pos);
    Block block = state.getBlock();
    if (block == Blocks.SPAWNER) {
      BlockEntity be = level.getBlockEntity(pos);
      if (be instanceof SpawnerBlockEntity spawner) {
        EntityType<SilkwormEntity> type = ModEntities.SILKWORM.get();
        spawner.getSpawner().setEntityId(type, level, level.getRandom(), pos);
        be.setChanged();
        level.sendBlockUpdated(pos, state, state, 3);
        stack.shrink(1);
        return InteractionResult.SUCCESS;
      }
    }

    BlockPos spawnPos = state.getCollisionShape(level, pos).isEmpty() ? pos : pos.relative(direction);
    EntityType<SilkwormEntity> type = ModEntities.SILKWORM.get();
    if (type.spawn((ServerLevel) level, stack, context.getPlayer(), spawnPos, MobSpawnType.SPAWN_EGG, true,
        !Objects.equals(pos, spawnPos) && direction == Direction.UP) != null) {
      stack.shrink(1);
    }
    return InteractionResult.SUCCESS;
  }

  private InteractionResultHolder<ItemStack> doUse(Level level, Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    if (level.isClientSide) {
      return new InteractionResultHolder<>(InteractionResult.PASS, stack);
    }
    BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
    if (hit.getType() != HitResult.Type.BLOCK) {
      return new InteractionResultHolder<>(InteractionResult.PASS, stack);
    }
    BlockPos pos = hit.getBlockPos();
    if (!(level.getBlockState(pos).getBlock() instanceof LiquidBlock)) {
      return new InteractionResultHolder<>(InteractionResult.PASS, stack);
    }
    if (level.mayInteract(player, pos) && player.mayUseItemAt(pos, hit.getDirection(), stack)) {
      EntityType<SilkwormEntity> type = ModEntities.SILKWORM.get();
      if (type.spawn((ServerLevel) level, stack, player, pos, MobSpawnType.SPAWN_EGG, false, false) == null) {
        return new InteractionResultHolder<>(InteractionResult.PASS, stack);
      }
      if (!player.getAbilities().instabuild) {
        stack.shrink(1);
      }
      player.awardStat(Stats.ITEM_USED.get(this));
      return new InteractionResultHolder<>(InteractionResult.SUCCESS, stack);
    }
    return new InteractionResultHolder<>(InteractionResult.FAIL, stack);
  }

  @Override
  public InteractionResult useOn(UseOnContext context) {
    Level level = context.getLevel();
    int chance = Math.max(1, ConfigManager.SILKWORM_CONFIG.getSuccessChance());
    if (!level.isClientSide) {
      if (level.getRandom().nextInt(chance) == 0) {
        return doUseOn(context);
      }
      if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) {
        context.getItemInHand().shrink(1);
      }
      return InteractionResult.SUCCESS;
    }
    return doUseOn(context);
  }

  @Override
  public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    int chance = Math.max(1, ConfigManager.SILKWORM_CONFIG.getSuccessChance());
    if (!level.isClientSide) {
      if (level.getRandom().nextInt(chance) == 0) {
        return doUse(level, player, hand);
      }
      if (!player.getAbilities().instabuild) {
        stack.shrink(1);
      }
      return new InteractionResultHolder<>(InteractionResult.SUCCESS, stack);
    }
    return doUse(level, player, hand);
  }
}
