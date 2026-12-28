package com.skd.mysticwilds.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class WoodButtonBlock extends ButtonBlock {
  public static final MapCodec<ButtonBlock> CODEC = RecordCodecBuilder.<ButtonBlock>mapCodec(instance -> instance.group(
      BlockSetType.CODEC.fieldOf("block_set_type").forGetter(block -> ((WoodButtonBlock) block).blockSetType),
      Codec.intRange(1, 1024).fieldOf("ticks_to_stay_pressed").forGetter(block -> ((WoodButtonBlock) block).ticksToStayPressed),
      propertiesCodec()
  ).apply(instance, (blockSetType, ticksToStayPressed, properties) -> new WoodButtonBlock(blockSetType, ticksToStayPressed, properties)));

  protected final BlockSetType blockSetType;
  protected final int ticksToStayPressed;

  public WoodButtonBlock(BlockSetType blockSetType, int ticksToStayPressed, BlockBehaviour.Properties properties) {
    super(blockSetType, ticksToStayPressed, properties);
    this.blockSetType = blockSetType;
    this.ticksToStayPressed = ticksToStayPressed;
  }

  public WoodButtonBlock(BlockSetType blockSetType, BlockBehaviour.Properties properties) {
    this(blockSetType, 30, properties);
  }

  public WoodButtonBlock(BlockBehaviour.Properties properties) {
    this(BlockSetType.OAK, 30, properties);
  }

  @Override
  public MapCodec<ButtonBlock> codec() {
    return CODEC;
  }
}
