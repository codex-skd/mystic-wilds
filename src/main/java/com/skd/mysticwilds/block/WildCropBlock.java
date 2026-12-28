package com.skd.mysticwilds.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

@SuppressWarnings("deprecation")
public class WildCropBlock extends BushBlock {
  private static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D);
  public static final MapCodec<WildCropBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
      propertiesCodec(),
      TagKey.codec(Registries.BLOCK).fieldOf("supporter").forGetter(block -> block.supporter)
  ).apply(instance, WildCropBlock::new));

  private final TagKey<Block> supporter;

  public WildCropBlock(BlockBehaviour.Properties properties, TagKey<Block> supporter) {
    super(properties);
    this.supporter = supporter;
  }

  @Override
  public MapCodec<WildCropBlock> codec() {
    return CODEC;
  }

  @Override
  public VoxelShape getShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context) {
    return SHAPE;
  }

  @Override
  protected boolean mayPlaceOn(BlockState state, BlockGetter worldIn, BlockPos pos) {
    return state.is(this.supporter);
  }

  @Override
  protected boolean isRandomlyTicking(BlockState state) {
    return false;
  }

  @Override
  protected void randomTick(BlockState state, ServerLevel worldIn, BlockPos pos, RandomSource random) {
  }

  @Override
  protected boolean canSurvive(BlockState state, LevelReader worldIn, BlockPos pos) {
    return this.mayPlaceOn(worldIn.getBlockState(pos.below()), worldIn, pos.below());
  }
}
