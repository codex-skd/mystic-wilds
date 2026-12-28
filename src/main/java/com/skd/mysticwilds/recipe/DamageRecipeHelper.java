package com.skd.mysticwilds.recipe;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;

/** Shared "damage the tool left in the grid" logic for the shaped/shapeless damage recipes. */
final class DamageRecipeHelper {
    private DamageRecipeHelper() {
    }

    static NonNullList<ItemStack> damageRemainingItems(CraftingInput input, Ingredient damageItem, int damageAmount) {
        NonNullList<ItemStack> result = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack current = input.getItem(slot);
            if (current.isEmpty() || !damageItem.test(current)) {
                continue;
            }
            ItemStack copy = current.copy();
            if (copy.isDamageableItem()) {
                // TODO(verify): the original used ItemStack#hurt(amount, rand, null), which also skips
                // unbreaking. 1.21.1 has no null-entity variant; applying the raw damage matches the
                // original fallback path for an unenchanted tool.
                int damage = copy.getDamageValue() + damageAmount;
                if (damage >= copy.getMaxDamage()) {
                    copy.setCount(0);
                } else {
                    copy.setDamageValue(damage);
                }
            }
            if (!copy.isEmpty()) {
                result.set(slot, copy);
            }
        }
        return result;
    }
}
