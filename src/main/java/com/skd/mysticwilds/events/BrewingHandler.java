package com.skd.mysticwilds.events;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.init.ModBlocks;
import com.skd.mysticwilds.init.ModItems;
import com.skd.mysticwilds.init.ModPotions;
import com.skd.mysticwilds.potions.PotionBrewingRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.event.brewing.BrewingRecipeRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Port of the original {@code potions/PotionRecipes}. */
@Mod.EventBusSubscriber(modid = MysticWilds.MODID)
public final class BrewingHandler {
    private static final TagKey<Item> SAPPHIRE_GEM =
            TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("forge", "gems/sapphire"));

    @SubscribeEvent
    public static void onBrewingRecipeRegister(BrewingRecipeRegisterEvent event) {
        event.addRecipe(new PotionBrewingRecipe(Potions.MUNDANE,
                Ingredient.of(ModItems.ANTLERS.get()), Potions.STRENGTH));
        event.addRecipe(new PotionBrewingRecipe(Potions.AWKWARD,
                Ingredient.of(SAPPHIRE_GEM), ModPotions.SERENDIPITY.getHolder().orElseThrow()));
        event.addRecipe(new PotionBrewingRecipe(Potions.MUNDANE,
                Ingredient.of(ModBlocks.STONEPETAL.get()), Potions.LEAPING));
    }

    private BrewingHandler() {
    }
}
