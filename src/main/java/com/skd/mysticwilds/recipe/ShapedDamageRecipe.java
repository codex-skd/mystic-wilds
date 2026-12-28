package com.skd.mysticwilds.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.mysticwilds.init.ModRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.Level;

/**
 * Port of the original {@code ShapedDamageRecipe}.
 *
 * <p>Wraps a vanilla {@link ShapedRecipe} and damages the matching tools left in the crafting grid.
 * The original extended {@code ShapedRecipe}; in 1.21.1 the shaped recipe data is a record-like
 * object, so composition is used instead and the vanilla codec is nested in this recipe's codec.</p>
 */
public class ShapedDamageRecipe implements CraftingRecipe {
    public static final MapCodec<ShapedDamageRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            RecipeSerializer.SHAPED_RECIPE.codec().forGetter(recipe -> recipe.base),
            Ingredient.CODEC_NONEMPTY.fieldOf("damage_item").forGetter(recipe -> recipe.damageItem),
            Codec.INT.fieldOf("damage_amount").forGetter(recipe -> recipe.damageAmount)
    ).apply(instance, ShapedDamageRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ShapedDamageRecipe> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public ShapedDamageRecipe decode(RegistryFriendlyByteBuf buffer) {
            ShapedRecipe base = RecipeSerializer.SHAPED_RECIPE.streamCodec().decode(buffer);
            Ingredient damageItem = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            int damageAmount = buffer.readVarInt();
            return new ShapedDamageRecipe(base, damageItem, damageAmount);
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buffer, ShapedDamageRecipe recipe) {
            RecipeSerializer.SHAPED_RECIPE.streamCodec().encode(buffer, recipe.base);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.damageItem);
            buffer.writeVarInt(recipe.damageAmount);
        }
    };

    private final ShapedRecipe base;
    private final Ingredient damageItem;
    private final int damageAmount;

    public ShapedDamageRecipe(ShapedRecipe base, Ingredient damageItem, int damageAmount) {
        this.base = base;
        this.damageItem = damageItem;
        this.damageAmount = damageAmount;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return base.matches(input, level);
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        return base.assemble(input, registries);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return base.canCraftInDimensions(width, height);
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return base.getResultItem(registries);
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        return DamageRecipeHelper.damageRemainingItems(input, damageItem, damageAmount);
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return base.getIngredients();
    }

    @Override
    public String getGroup() {
        return base.getGroup();
    }

    @Override
    public boolean showNotification() {
        return base.showNotification();
    }

    @Override
    public CraftingBookCategory category() {
        return base.category();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.SHAPED_DAMAGE_SERIALIZER.get();
    }
}
