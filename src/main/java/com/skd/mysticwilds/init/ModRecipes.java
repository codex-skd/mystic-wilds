package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.recipe.BlazeRocketRecipe;
import com.skd.mysticwilds.recipe.ShapedDamageRecipe;
import com.skd.mysticwilds.recipe.ShapelessDamageRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** Custom recipe serializers from the original {@code init/ModRecipes} (F3 step c). */
public final class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, MysticWilds.MODID);

    public static final RegistryObject<RecipeSerializer<ShapedDamageRecipe>> SHAPED_DAMAGE_SERIALIZER =
            SERIALIZERS.register("shaped_damage_recipe", () -> new RecipeSerializer<ShapedDamageRecipe>() {
                @Override
                public com.mojang.serialization.MapCodec<ShapedDamageRecipe> codec() {
                    return ShapedDamageRecipe.CODEC;
                }

                @Override
                public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf,
                        ShapedDamageRecipe> streamCodec() {
                    return ShapedDamageRecipe.STREAM_CODEC;
                }
            });

    public static final RegistryObject<RecipeSerializer<ShapelessDamageRecipe>> SHAPELESS_DAMAGE_SERIALIZER =
            SERIALIZERS.register("shapeless_damage_recipe", () -> new RecipeSerializer<ShapelessDamageRecipe>() {
                @Override
                public com.mojang.serialization.MapCodec<ShapelessDamageRecipe> codec() {
                    return ShapelessDamageRecipe.CODEC;
                }

                @Override
                public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf,
                        ShapelessDamageRecipe> streamCodec() {
                    return ShapelessDamageRecipe.STREAM_CODEC;
                }
            });

    public static final RegistryObject<RecipeSerializer<BlazeRocketRecipe>> BLAZE_ROCKET_SERIALIZER =
            SERIALIZERS.register("blaze_rocket_recipe", () -> new SimpleCraftingRecipeSerializer<>(BlazeRocketRecipe::new));

    private ModRecipes() {
    }

    public static void register(IEventBus modBus) {
        SERIALIZERS.register(modBus);
    }
}
