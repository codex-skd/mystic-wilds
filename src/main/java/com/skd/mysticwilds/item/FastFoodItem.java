package com.skd.mysticwilds.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.component.DataComponents;

/**
 * Fast food. Port of NoobUtil's {@code BaseItems.FastFoodItem}: edible items are eaten in 6
 * ticks instead of the default duration. 1.21.1's {@code FoodProperties.Builder.fast()} only
 * shortens the duration to 0.8 s (16 ticks), so the original 6-tick timing is kept here.
 */
public class FastFoodItem extends Item {
    public FastFoodItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return stack.get(DataComponents.FOOD) != null ? 6 : 0;
    }
}
