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
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.Level;

/** Port of the original {@code ShapelessDamageRecipe}; see {@link ShapedDamageRecipe}. */
public class ShapelessDamageRecipe implements CraftingRecipe {
    public static final MapCodec<ShapelessDamageRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            RecipeSerializer.SHAPELESS_RECIPE.codec().forGetter(recipe -> recipe.base),
            Ingredient.CODEC_NONEMPTY.fieldOf("damage_item").forGetter(recipe -> recipe.damageItem),
            Codec.INT.fieldOf("damage_amount").forGetter(recipe -> recipe.damageAmount)
    ).apply(instance, ShapelessDamageRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ShapelessDamageRecipe> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public ShapelessDamageRecipe decode(RegistryFriendlyByteBuf buffer) {
            ShapelessRecipe base = RecipeSerializer.SHAPELESS_RECIPE.streamCodec().decode(buffer);
            Ingredient damageItem = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            int damageAmount = buffer.readVarInt();
            return new ShapelessDamageRecipe(base, damageItem, damageAmount);
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buffer, ShapelessDamageRecipe recipe) {
            RecipeSerializer.SHAPELESS_RECIPE.streamCodec().encode(buffer, recipe.base);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.damageItem);
            buffer.writeVarInt(recipe.damageAmount);
        }
    };

    private final ShapelessRecipe base;
    private final Ingredient damageItem;
    private final int damageAmount;

    public ShapelessDamageRecipe(ShapelessRecipe base, Ingredient damageItem, int damageAmount) {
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
        return ModRecipes.SHAPELESS_DAMAGE_SERIALIZER.get();
    }
}
