package com.skd.mysticwilds.block;

import com.mojang.serialization.MapCodec;
import com.skd.mysticwilds.MysticWilds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@SuppressWarnings("deprecation")
public class PetrifiedFlowerBlock extends FlowerBlock {
  public static final MapCodec<PetrifiedFlowerBlock> CODEC = simpleCodec(PetrifiedFlowerBlock::new);

  // TODO(F2 step 3+): replace with MWTags.Blocks.SUPPORTS_STONEPETAL once tags are ported.
  private static final TagKey<Block> SUPPORTS_STONEPETAL = BlockTags.create(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "supports_stonepetal"));

  public PetrifiedFlowerBlock(BlockBehaviour.Properties propertiesIn) {
    super(MobEffects.JUMP, 50, propertiesIn);
  }

  @Override
  public MapCodec<PetrifiedFlowerBlock> codec() {
    return CODEC;
  }

  @Override
  protected boolean mayPlaceOn(BlockState state, BlockGetter worldIn, BlockPos pos) {
    return state.is(SUPPORTS_STONEPETAL);
  }

  @Override
  @OnlyIn(Dist.CLIENT)
  public void animateTick(BlockState stateIn, Level worldIn, BlockPos pos, RandomSource rand) {
    VoxelShape voxelshape = this.getShape(stateIn, worldIn, pos, CollisionContext.empty());
    Vec3 vector3d = voxelshape.bounds().getCenter();
    double d0 = (double) pos.getX() + vector3d.x;
    double d1 = (double) pos.getZ() + vector3d.z;

    for (int i = 0; i < 3; ++i) {
      if (rand.nextBoolean()) {
        worldIn.addParticle(ParticleTypes.ASH, d0 + rand.nextDouble() / 5.0D, (double) pos.getY() + (0.5D - rand.nextDouble()), d1 + rand.nextDouble() / 5.0D, 0.0D, 0.0D, 0.0D);
      }
    }
  }

  @Override
  public void entityInside(BlockState state, Level worldIn, BlockPos pos, Entity entityIn) {
    if (!worldIn.isClientSide) {
      if (entityIn instanceof LivingEntity livingentity) {
        livingentity.addEffect(new MobEffectInstance(MobEffects.JUMP, 20, 2));
      }
    }
  }
}
