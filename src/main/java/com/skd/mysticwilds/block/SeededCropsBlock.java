package com.skd.mysticwilds.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

public class SeededCropsBlock extends CropsBlock {
  // TODO(F2 step 3+): the seed provider cannot be serialized by the block codec. Registration
  // supplies the real seed item; the codec fallback only exists to satisfy the 1.21.1 API.
  private static final Supplier<Supplier<? extends ItemLike>> DEFAULT_SEEDS = () -> () -> Items.AIR;
  public static final MapCodec<SeededCropsBlock> CODEC = simpleCodec(SeededCropsBlock::new);

  private final Supplier<Supplier<? extends ItemLike>> seedProvider;

  public SeededCropsBlock(BlockBehaviour.Properties properties) {
    this(properties, DEFAULT_SEEDS);
  }

  public SeededCropsBlock(BlockBehaviour.Properties properties, Supplier<Supplier<? extends ItemLike>> seedProvider) {
    super(properties);
    this.seedProvider = seedProvider;
  }

  @Override
  public MapCodec<SeededCropsBlock> codec() {
    return CODEC;
  }

  @Override
  protected ItemLike getBaseSeedId() {
    return seedProvider.get().get();
  }
}
