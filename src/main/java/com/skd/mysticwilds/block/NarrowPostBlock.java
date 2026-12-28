package com.skd.mysticwilds.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

@SuppressWarnings("deprecation")
public class NarrowPostBlock extends WaterloggedBlock {
  public static final VoxelShape SHAPE = Block.box(6.0D, 0.0D, 6.0D, 10.0D, 16.0D, 10.0D);
  public static final MapCodec<NarrowPostBlock> CODEC = simpleCodec(NarrowPostBlock::new);

  public NarrowPostBlock(BlockBehaviour.Properties properties) {
    super(properties);
  }

  @Override
  public MapCodec<? extends NarrowPostBlock> codec() {
    return CODEC;
  }

  @Override
  public VoxelShape getShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context) {
    return SHAPE;
  }
}
