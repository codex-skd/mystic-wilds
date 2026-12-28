package com.skd.mysticwilds.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class NautilusHornBase extends Item {
  private final int duration;

  public NautilusHornBase(Properties properties, int duration) {
    super(properties);
    this.duration = duration;
  }

  @Override
  public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    level.playSound(player, player.getX(), player.getY(), player.getZ(),
        SoundEvents.NOTE_BLOCK_DIDGERIDOO.value(), SoundSource.PLAYERS, 1.0F, 1.0F);
    if (!level.isClientSide) {
      player.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, this.duration));
      stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
      player.getCooldowns().addCooldown(this, this.duration);
    }
    return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
  }

  @Override
  public boolean isFoil(ItemStack stack) {
    return this.duration == 500;
  }

  public static class NautilusHorn extends NautilusHornBase {
    public NautilusHorn(Properties properties) {
      super(properties, 200);
    }
  }

  public static class GlisteringHorn extends NautilusHornBase {
    public GlisteringHorn(Properties properties) {
      super(properties, 500);
    }
  }
}
