package com.skd.mysticwilds.item;

import com.skd.mysticwilds.entity.ClamEntity;
import com.skd.mysticwilds.init.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

import javax.annotation.Nullable;
import java.util.function.Supplier;

public class ClamBucketItem extends BucketItem {
  public ClamBucketItem(Supplier<? extends Fluid> fluid, Item.Properties properties) {
    super(fluid.get(), properties);
  }

  public static ItemStack createFilledBucket(ClamEntity clam) {
    ItemStack stack = new ItemStack(com.skd.mysticwilds.init.ModItems.CLAM_BUCKET.get());
    CompoundTag tag = new CompoundTag();
    tag.putBoolean("isEnder", clam.getEntityData().get(ClamEntity.IS_ENDER));
    tag.putInt("age", clam.getEntityData().get(ClamEntity.AGE));
    stack.set(DataComponents.BUCKET_ENTITY_DATA, CustomData.of(tag));
    return stack;
  }

  @Override
  public void checkExtraContent(@Nullable Player player, Level level, ItemStack stack, BlockPos pos) {
    if (level instanceof ServerLevel serverLevel) {
      this.spawn(serverLevel, stack, pos);
      level.gameEvent(player, net.minecraft.world.level.gameevent.GameEvent.ENTITY_PLACE, pos);
    }
  }

  @Override
  protected void playEmptySound(@Nullable Player player, LevelAccessor level, BlockPos pos) {
    level.playSound(player, pos, SoundEvents.BUCKET_EMPTY_FISH, SoundSource.NEUTRAL, 1.0F, 1.0F);
  }

  private void spawn(ServerLevel level, ItemStack stack, BlockPos pos) {
    Entity entity = ModEntities.CLAM.get().spawn(level, stack, null, pos, MobSpawnType.BUCKET, true, false);
    if (entity instanceof ClamEntity clam) {
      CustomData data = stack.getOrDefault(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY);
      CompoundTag tag = data.copyTag();
      if (tag.contains("isEnder")) {
        clam.getEntityData().set(ClamEntity.IS_ENDER, tag.getBoolean("isEnder"));
      }
      if (tag.contains("age")) {
        clam.getEntityData().set(ClamEntity.AGE, tag.getInt("age"));
      }
      clam.setFromBucket(true);
    }
  }
}
