package com.skd.mysticwilds.item;

import com.skd.mysticwilds.init.ModSounds;
import com.skd.mysticwilds.util.MathUtil;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class UnripePearlItem extends Item {
  public UnripePearlItem(Properties properties) {
    super(properties);
  }

  @Override
  public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    if (!level.isClientSide) {
      boolean teleported = false;
      for (int i = 0; i < 16 && !teleported; i++) {
        double x = player.getX() + (MathUtil.rand.nextDouble() - 0.5D) * 64.0D;
        double y = player.getY() + (double) (MathUtil.rand.nextInt(64) - 32);
        double z = player.getZ() + (MathUtil.rand.nextDouble() - 0.5D) * 64.0D;
        teleported = player.randomTeleport(x, y, z, true);
      }
      if (teleported) {
        level.playSound(null, player.xo, player.yo, player.zo, ModSounds.UNRIPE_PEARL_USE.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
        player.playSound(ModSounds.ENDERMINI_PORTAL.get(), 1.0F, 1.0F);
        player.getCooldowns().addCooldown(this, 20);
        if (!player.getAbilities().instabuild) {
          stack.shrink(1);
        }
      }
      return InteractionResultHolder.success(stack);
    }
    return InteractionResultHolder.consume(stack);
  }
}
