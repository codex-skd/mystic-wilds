package com.skd.mysticwilds.recipe;

import com.skd.mysticwilds.init.ModRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

/** Port of the original {@code BlazeRocketRecipe}: paper + up to 3 blaze powder + firework stars. */
public class BlazeRocketRecipe extends CustomRecipe {
    private static final Ingredient INGREDIENT_PAPER = Ingredient.of(Items.PAPER);
    private static final Ingredient INGREDIENT_BLAZE_POWDER = Ingredient.of(Items.BLAZE_POWDER);
    private static final Ingredient INGREDIENT_FIREWORK_STAR = Ingredient.of(Items.FIREWORK_STAR);

    public BlazeRocketRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        boolean paper = false;
        int blazePowder = 0;
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack stack = input.getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (INGREDIENT_PAPER.test(stack)) {
                if (paper) {
                    return false;
                }
                paper = true;
            } else if (INGREDIENT_BLAZE_POWDER.test(stack)) {
                if (++blazePowder > 3) {
                    return false;
                }
            } else if (!INGREDIENT_FIREWORK_STAR.test(stack)) {
                return false;
            }
        }
        return paper && blazePowder >= 1;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        ItemStack result = new ItemStack(Items.FIREWORK_ROCKET, 5);
        List<FireworkExplosion> explosions = new ArrayList<>();
        int blazePowder = 0;
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack stack = input.getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (INGREDIENT_BLAZE_POWDER.test(stack)) {
                blazePowder++;
            } else if (INGREDIENT_FIREWORK_STAR.test(stack)) {
                FireworkExplosion explosion = stack.get(DataComponents.FIREWORK_EXPLOSION);
                if (explosion != null) {
                    explosions.add(explosion);
                }
            }
        }
        result.set(DataComponents.FIREWORKS, new Fireworks(blazePowder * 2, explosions));
        return result;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return new ItemStack(Items.FIREWORK_ROCKET);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.BLAZE_ROCKET_SERIALIZER.get();
    }
}
