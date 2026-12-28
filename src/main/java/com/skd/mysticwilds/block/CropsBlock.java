package com.skd.mysticwilds.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

@SuppressWarnings("deprecation")
public class CropsBlock extends CropBlock {
  public static final MapCodec<CropsBlock> CODEC = simpleCodec(CropsBlock::new);

  public CropsBlock(BlockBehaviour.Properties properties) {
    super(properties);
  }

  @Override
  public MapCodec<? extends CropBlock> codec() {
    return CODEC;
  }

  @Override
  public VoxelShape getShape(BlockState state, BlockGetter blockReader, BlockPos pos, CollisionContext selectionContext) {
    return Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D * (state.getValue(AGE) + 1), 16.0D);
  }
}
