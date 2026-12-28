package com.skd.mysticwilds.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * Drink with a tooltip. Port of {@code items/TooltipDrinkItem} (NoobUtil
 * {@code BaseItems.DrinkItem}): drunk with the drinking animation, gives back a glass bottle
 * when finished, and shows one yellow translated line under the item tooltip.
 */
public class TooltipDrinkItem extends Item {
    private final String translationKey;

    public TooltipDrinkItem(Properties properties, String translationKey) {
        super(properties);
        this.translationKey = translationKey;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack returned = new ItemStack(Items.GLASS_BOTTLE);
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (result.isEmpty()) {
            return returned;
        }
        if (entity instanceof Player player && !player.getInventory().add(returned)) {
            player.drop(returned, false);
        }
        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.empty());
        tooltip.add(Component.translatable(this.translationKey)
                .setStyle(Style.EMPTY.withColor(TextColor.fromLegacyFormat(ChatFormatting.YELLOW))));
    }
}
