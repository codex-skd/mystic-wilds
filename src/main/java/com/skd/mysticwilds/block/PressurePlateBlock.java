package com.skd.mysticwilds.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class PressurePlateBlock extends net.minecraft.world.level.block.PressurePlateBlock {
  public static final MapCodec<net.minecraft.world.level.block.PressurePlateBlock> CODEC = RecordCodecBuilder.<net.minecraft.world.level.block.PressurePlateBlock>mapCodec(instance -> instance.group(
      BlockSetType.CODEC.fieldOf("block_set_type").forGetter(block -> ((PressurePlateBlock) block).type),
      propertiesCodec()
  ).apply(instance, PressurePlateBlock::new));

  public PressurePlateBlock(BlockSetType blockSetType, BlockBehaviour.Properties properties) {
    super(blockSetType, properties);
  }

  public PressurePlateBlock(BlockBehaviour.Properties properties) {
    this(BlockSetType.STONE, properties);
  }

  @Override
  public MapCodec<net.minecraft.world.level.block.PressurePlateBlock> codec() {
    return CODEC;
  }
}
