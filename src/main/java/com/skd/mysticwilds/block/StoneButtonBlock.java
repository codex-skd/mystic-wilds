package com.skd.mysticwilds.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class StoneButtonBlock extends ButtonBlock {
  public static final MapCodec<ButtonBlock> CODEC = RecordCodecBuilder.<ButtonBlock>mapCodec(instance -> instance.group(
      BlockSetType.CODEC.fieldOf("block_set_type").forGetter(block -> ((StoneButtonBlock) block).blockSetType),
      Codec.intRange(1, 1024).fieldOf("ticks_to_stay_pressed").forGetter(block -> ((StoneButtonBlock) block).ticksToStayPressed),
      propertiesCodec()
  ).apply(instance, (blockSetType, ticksToStayPressed, properties) -> new StoneButtonBlock(blockSetType, ticksToStayPressed, properties)));

  protected final BlockSetType blockSetType;
  protected final int ticksToStayPressed;

  public StoneButtonBlock(BlockSetType blockSetType, int ticksToStayPressed, BlockBehaviour.Properties properties) {
    super(blockSetType, ticksToStayPressed, properties);
    this.blockSetType = blockSetType;
    this.ticksToStayPressed = ticksToStayPressed;
  }

  public StoneButtonBlock(BlockSetType blockSetType, BlockBehaviour.Properties properties) {
    this(blockSetType, 20, properties);
  }

  public StoneButtonBlock(BlockBehaviour.Properties properties) {
    this(BlockSetType.STONE, 20, properties);
  }

  @Override
  public MapCodec<ButtonBlock> codec() {
    return CODEC;
  }
}
