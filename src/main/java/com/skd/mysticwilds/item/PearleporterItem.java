package com.skd.mysticwilds.item;

import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.entity.ClamEntity;
import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.init.ModItems;
import com.skd.mysticwilds.init.ModModifiers;
import com.skd.mysticwilds.init.ModSounds;
import com.skd.mysticwilds.init.ModTags;
import com.skd.mysticwilds.loot.Serendipity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

import java.util.List;

public class PearleporterItem extends Item {
  public PearleporterItem(Properties properties) {
    super(properties);
  }

  @Override
  public boolean isValidRepairItem(ItemStack toRepair, ItemStack repair) {
    return toRepair.getItem() == this && repair.is(ModTags.Items.PEARL_GEM);
  }

  @Override
  public boolean isEnchantable(ItemStack stack) {
    return true;
  }

  @Override
  public int getEnchantmentValue() {
    return 32;
  }

  @Override
  public boolean isBookEnchantable(ItemStack stack, ItemStack book) {
    // TODO(verify): 1.21.1 stores enchantments as data components; accept Lure/Unbreaking books.
    return EnchantmentHelper.getEnchantmentsForCrafting(book).keySet().stream().allMatch(holder ->
        holder.is(Enchantments.LUCK_OF_THE_SEA) || holder.is(Enchantments.UNBREAKING));
  }

  @Override
  public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
    if (!entity.getType().equals(ModEntities.CLAM.get())) {
      return InteractionResult.FAIL;
    }

    if (player.level().isClientSide) {
      return InteractionResult.PASS;
    }

    ClamEntity clam = (ClamEntity) entity;
    int age = clam.getEntityData().get(ClamEntity.AGE);
    int maxAge = ConfigManager.CLAM_CONFIG.getMaxAge();
    if (age >= maxAge) {
      int luckLevel = player.level().registryAccess().registryOrThrow(Registries.ENCHANTMENT)
          .getHolder(Enchantments.LUCK_OF_THE_SEA)
          .map(h -> EnchantmentHelper.getItemEnchantmentLevel(h, stack)).orElse(0);
      int luck = luckLevel + (int) player.getLuck();
      double serendipity = ModModifiers.SERENDIPITY.getHolder()
          .map(h -> player.getAttributeValue(h)).orElse(0.0D);
      int count = 1 + Serendipity.calculateAdditional(serendipity)
          + (luck / 2) + clam.getRandom().nextInt(1 + Math.max(0, luck));
      boolean isEnder = clam.getEntityData().get(ClamEntity.IS_ENDER);
      ItemStack result = new ItemStack(isEnder ? Items.ENDER_PEARL : ModItems.LUSTROUS_PEARL.get(), count);
      clam.getEntityData().set(ClamEntity.AGE, clam.getRandom().nextInt(Math.max(1, ConfigManager.CLAM_CONFIG.getInitialAge())));
      ItemEntity itemEntity = clam.spawnAtLocation(result, 1.0F);
      if (itemEntity != null) {
        itemEntity.setDeltaMovement(itemEntity.getDeltaMovement().add(
            (clam.getRandom().nextFloat() - clam.getRandom().nextFloat()) * 0.1F,
            clam.getRandom().nextFloat() * 0.05F,
            (clam.getRandom().nextFloat() - clam.getRandom().nextFloat()) * 0.1F));
      }
      if (!player.getAbilities().instabuild) {
        stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
      }
      player.level().playSound(null, entity.blockPosition(), ModSounds.PEARLEPORTER_USE.get(), SoundSource.PLAYERS, 1.0F, 0.2F);
    } else {
      int diff = Math.max(0, (maxAge - age) / 20);
      player.displayClientMessage(Component.translatable("mystic_wilds.item.pearleporter_immature", diff)
          .setStyle(Style.EMPTY.withColor(ChatFormatting.DARK_PURPLE)), true);
    }

    return InteractionResult.SUCCESS;
  }

  @Override
  public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
    super.appendHoverText(stack, context, tooltip, flag);
    tooltip.add(Component.empty());
    tooltip.add(Component.translatable("mystic_wilds.item.pearleporter").setStyle(Style.EMPTY.withBold(true)));
  }
}
