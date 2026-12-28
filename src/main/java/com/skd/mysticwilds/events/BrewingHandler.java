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
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;

/** Port of the original {@code potions/PotionRecipes}. */
@EventBusSubscriber(modid = MysticWilds.MODID)
public final class BrewingHandler {
    private static final TagKey<Item> SAPPHIRE_GEM =
            TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "gems/sapphire"));

    @SubscribeEvent
    public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent event) {
        // TODO(neoforge-batch2): NeoForge 21.1 replaced Forge's BrewingRecipeRegisterEvent (addRecipe)
        // with RegisterBrewingRecipesEvent (getBuilder().addRecipe); recipes are still IBrewingRecipe
        // based, so the PotionBrewingRecipe registrations were kept unchanged.
        event.getBuilder().addRecipe(new PotionBrewingRecipe(Potions.MUNDANE,
                Ingredient.of(ModItems.ANTLERS.get()), Potions.STRENGTH));
        event.getBuilder().addRecipe(new PotionBrewingRecipe(Potions.AWKWARD,
                Ingredient.of(SAPPHIRE_GEM), ModPotions.SERENDIPITY));
        event.getBuilder().addRecipe(new PotionBrewingRecipe(Potions.MUNDANE,
                Ingredient.of(ModBlocks.STONEPETAL.get()), Potions.LEAPING));
    }

    private BrewingHandler() {
    }
}
