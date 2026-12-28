package com.skd.mysticwilds.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbility;

import javax.annotation.Nullable;

public class CharredLogBlock extends RotatedPillarBlock {
  public static final MapCodec<CharredLogBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
      propertiesCodec(),
      Codec.BOOL.fieldOf("wood").forGetter(block -> block.wood)
  ).apply(instance, CharredLogBlock::new));

  private final boolean wood;

  public CharredLogBlock(BlockBehaviour.Properties properties, boolean wood) {
    super(properties);
    this.wood = wood;
  }

  @Override
  public MapCodec<CharredLogBlock> codec() {
    return CODEC;
  }

  @Nullable
  @Override
  public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
    // TODO(F2 step 3+): return the stripped charred wood/log block state when AXE_SCRAPE is used,
    // once those blocks are registered.
    return super.getToolModifiedState(state, context, itemAbility, simulate);
  }
}
