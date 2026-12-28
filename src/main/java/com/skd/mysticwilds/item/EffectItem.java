package com.skd.mysticwilds.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Effect food. Port of NoobUtil's {@code BaseItems.EffectItem}: always renders with the
 * enchantment glint. Its effects come from the item's food properties.
 */
public class EffectItem extends Item {
    public EffectItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
