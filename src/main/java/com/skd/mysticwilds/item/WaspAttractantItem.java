package com.skd.mysticwilds.item;

import com.skd.mysticwilds.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class WaspAttractantItem extends Item {
  public WaspAttractantItem(Properties properties) {
    super(properties);
  }

  @Override
  public InteractionResult useOn(UseOnContext context) {
    BlockPlaceContext placeContext = new BlockPlaceContext(context);
    ItemStack stack = context.getItemInHand();
    Player player = context.getPlayer();
    Direction facing = context.getClickedFace();
    BlockPos pos = context.getClickedPos();
    Level level = context.getLevel();

    if (facing == Direction.UP || facing == Direction.DOWN
        || (player != null && !player.mayUseItemAt(pos.relative(facing), facing, stack))
        || !level.getBlockState(pos.relative(facing)).canBeReplaced(placeContext)) {
      return InteractionResult.FAIL;
    }

    BlockState blockAt = level.getBlockState(pos);
    if (blockAt.is(Blocks.DARK_OAK_LOG) || blockAt.is(Blocks.OAK_LOG)
        || blockAt.is(Blocks.DARK_OAK_WOOD) || blockAt.is(Blocks.OAK_WOOD)) {
      if (!level.isClientSide) {
        BlockState apple = ModBlocks.GALL_APPLE.get().getStateForPlacement(placeContext);
        if (apple != null) {
          level.setBlock(pos.relative(facing), apple, 10);
          if (player == null || !player.getAbilities().instabuild) {
            stack.shrink(1);
          }
        } else {
          return InteractionResult.FAIL;
        }
      }
    } else {
      return InteractionResult.FAIL;
    }

    return InteractionResult.sidedSuccess(level.isClientSide);
  }
}
