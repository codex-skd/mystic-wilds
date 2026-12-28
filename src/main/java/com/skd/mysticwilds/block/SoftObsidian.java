package com.skd.mysticwilds.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;

public class SoftObsidian {
  public static class SoftObsidianBlock extends Block {
    public static final MapCodec<SoftObsidianBlock> CODEC = simpleCodec(SoftObsidianBlock::new);

    public SoftObsidianBlock(BlockBehaviour.Properties properties) {
      super(properties.pushReaction(PushReaction.BLOCK));
    }

    @Override
    public MapCodec<SoftObsidianBlock> codec() {
      return CODEC;
    }
  }

  public static class SoftObsidianSlabBlock extends SlabBlock {
    public static final MapCodec<SoftObsidianSlabBlock> CODEC = simpleCodec(SoftObsidianSlabBlock::new);

    public SoftObsidianSlabBlock(BlockBehaviour.Properties properties) {
      super(properties.pushReaction(PushReaction.BLOCK));
    }

    @Override
    public MapCodec<SoftObsidianSlabBlock> codec() {
      return CODEC;
    }
  }

  public static class SoftObsidianWallBlock extends WallBlock {
    public static final MapCodec<WallBlock> CODEC = simpleCodec(properties -> (WallBlock) new SoftObsidianWallBlock(properties));

    public SoftObsidianWallBlock(BlockBehaviour.Properties properties) {
      super(properties.pushReaction(PushReaction.BLOCK));
    }

    @Override
    public MapCodec<WallBlock> codec() {
      return CODEC;
    }
  }

  public static class SoftObsidianFenceBlock extends FenceBlock {
    public static final MapCodec<FenceBlock> CODEC = simpleCodec(properties -> (FenceBlock) new SoftObsidianFenceBlock(properties));

    public SoftObsidianFenceBlock(BlockBehaviour.Properties properties) {
      super(properties.pushReaction(PushReaction.BLOCK));
    }

    @Override
    public MapCodec<FenceBlock> codec() {
      return CODEC;
    }
  }

  public static class SoftObsidianWidePostBlock extends WidePostBlock {
    public static final MapCodec<SoftObsidianWidePostBlock> CODEC = simpleCodec(SoftObsidianWidePostBlock::new);

    public SoftObsidianWidePostBlock(BlockBehaviour.Properties properties) {
      super(properties.pushReaction(PushReaction.BLOCK));
    }

    @Override
    public MapCodec<SoftObsidianWidePostBlock> codec() {
      return CODEC;
    }
  }

  public static class SoftObsidianNarrowPostBlock extends NarrowPostBlock {
    public static final MapCodec<SoftObsidianNarrowPostBlock> CODEC = simpleCodec(SoftObsidianNarrowPostBlock::new);

    public SoftObsidianNarrowPostBlock(BlockBehaviour.Properties properties) {
      super(properties.pushReaction(PushReaction.BLOCK));
    }

    @Override
    public MapCodec<SoftObsidianNarrowPostBlock> codec() {
      return CODEC;
    }
  }

  public static class SoftObsidianButtonBlock extends StoneButtonBlock {
    public static final MapCodec<ButtonBlock> CODEC = RecordCodecBuilder.<ButtonBlock>mapCodec(instance -> instance.group(
        BlockSetType.CODEC.fieldOf("block_set_type").forGetter(block -> ((SoftObsidianButtonBlock) block).blockSetType),
        propertiesCodec()
    ).apply(instance, (blockSetType, properties) -> new SoftObsidianButtonBlock(blockSetType, properties)));

    public SoftObsidianButtonBlock(BlockSetType blockSetType, BlockBehaviour.Properties properties) {
      super(blockSetType, 20, properties.pushReaction(PushReaction.BLOCK));
    }

    public SoftObsidianButtonBlock(BlockBehaviour.Properties properties) {
      this(BlockSetType.STONE, properties);
    }

    @Override
    public MapCodec<ButtonBlock> codec() {
      return CODEC;
    }
  }

  public static class SoftObsidianPressurePlateBlock extends PressurePlateBlock {
    public static final MapCodec<net.minecraft.world.level.block.PressurePlateBlock> CODEC = RecordCodecBuilder.<net.minecraft.world.level.block.PressurePlateBlock>mapCodec(instance -> instance.group(
        BlockSetType.CODEC.fieldOf("block_set_type").forGetter(block -> ((SoftObsidianPressurePlateBlock) block).type),
        propertiesCodec()
    ).apply(instance, SoftObsidianPressurePlateBlock::new));

    public SoftObsidianPressurePlateBlock(BlockSetType blockSetType, BlockBehaviour.Properties properties) {
      super(blockSetType, properties.pushReaction(PushReaction.BLOCK));
    }

    public SoftObsidianPressurePlateBlock(BlockBehaviour.Properties properties) {
      this(BlockSetType.STONE, properties);
    }

    @Override
    public MapCodec<net.minecraft.world.level.block.PressurePlateBlock> codec() {
      return CODEC;
    }
  }
}
