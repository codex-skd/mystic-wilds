package com.skd.mysticwilds.potions;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;

/**
 * Brewing recipe that matches the exact input potion (including its potion contents), mirroring the
 * original 1.18.2 {@code Ingredient.of(PotionUtils.setPotion(...))} intent on 1.21.1.
 */
public class PotionBrewingRecipe implements IBrewingRecipe {
    private final Holder<Potion> input;
    private final Ingredient ingredient;
    private final Holder<Potion> output;

    public PotionBrewingRecipe(Holder<Potion> input, Ingredient ingredient, Holder<Potion> output) {
        this.input = input;
        this.ingredient = ingredient;
        this.output = output;
    }

    @Override
    public boolean isInput(ItemStack stack) {
        return stack.is(Items.POTION)
                && stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(input);
    }

    @Override
    public boolean isIngredient(ItemStack stack) {
        return ingredient.test(stack);
    }

    @Override
    public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
        if (isInput(input) && isIngredient(ingredient)) {
            return PotionContents.createItemStack(Items.POTION, output);
        }
        return ItemStack.EMPTY;
    }
}
