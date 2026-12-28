package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Armor materials ported from the original {@code ModMaterials}. The defense values are the
 * defaults of the ported {@code ArmorConfig} entries (feet, legs, chest, head), the durability
 * multiplier is the original max damage factor and the enchantment value comes from the original
 * item material. The layer names point at {@code mystic_wilds:textures/models/armor/<name>_layer_*};
 * the actual textures are added in a later data/asset step.
 * <p>
 * The values are registered in {@code Registries.ARMOR_MATERIAL} and exposed as plain
 * {@link ArmorMaterial} instances so items can wrap them with {@link Holder#direct} at item
 * registration time (the item registry is filled before the armor material registry in Forge).
 */
public final class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, MysticWilds.MODID);

    public static final int SAPPHIRE_DURABILITY = 33;
    public static final int COPPER_DURABILITY = 15;
    public static final int LEAD_DURABILITY = 22;
    public static final int ORICHALCUM_DURABILITY = 7;
    public static final int SILVER_DURABILITY = 7;
    public static final int TIN_DURABILITY = 10;

    public static final ArmorMaterial SAPPHIRE = material("sapphire", 14,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F, 3, 6, 8, 3,
            () -> Ingredient.of(ModItems.SAPPHIRE.get()));
    public static final ArmorMaterial COPPER = material("copper", 7,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F, 2, 5, 6, 2,
            () -> Ingredient.of(Tags.Items.INGOTS_COPPER));
    public static final ArmorMaterial LEAD = material("lead", 5,
            SoundEvents.ARMOR_EQUIP_IRON, 1.0F, 0.0F, 2, 5, 6, 2,
            () -> Ingredient.of(ModItems.LEAD_INGOT.get()));
    public static final ArmorMaterial ORICHALCUM = material("orichalcum", 22,
            SoundEvents.ARMOR_EQUIP_GOLD, 0.0F, 0.0F, 1, 3, 5, 2,
            () -> Ingredient.of(ModItems.ORICHALCUM_INGOT.get()));
    public static final ArmorMaterial SILVER = material("silver", 22,
            SoundEvents.ARMOR_EQUIP_GOLD, 0.0F, 0.0F, 1, 3, 5, 2,
            () -> Ingredient.of(ModItems.SILVER_INGOT.get()));
    public static final ArmorMaterial TIN = material("tin", 7,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F, 1, 4, 5, 2,
            () -> Ingredient.of(ModItems.TIN_INGOT.get()));

    // Beetle armor (original CARAPACE material). Custom model/texture handled by BeetleArmorItem.
    public static final int CARAPACE_DURABILITY = 25;
    public static final ArmorMaterial CARAPACE = material("carapace", 18,
            SoundEvents.ARMOR_EQUIP_TURTLE, 0.0F, 0.0F, 2, 5, 6, 2,
            () -> Ingredient.of(ModItems.CARAPACE.get()));

    // Antler hat (original ANTLER material). Custom model/texture handled by AntlerHatItem.
    public static final int ANTLER_DURABILITY = 7;
    public static final ArmorMaterial ANTLER = material("antler", 18,
            SoundEvents.ARMOR_EQUIP_TURTLE, 1.0F, 0.0F, 0, 0, 0, 3,
            () -> Ingredient.of(ModItems.ANTLERS.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SAPPHIRE_REGISTRY =
            ARMOR_MATERIALS.register("sapphire", () -> SAPPHIRE);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> COPPER_REGISTRY =
            ARMOR_MATERIALS.register("copper", () -> COPPER);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> LEAD_REGISTRY =
            ARMOR_MATERIALS.register("lead", () -> LEAD);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ORICHALCUM_REGISTRY =
            ARMOR_MATERIALS.register("orichalcum", () -> ORICHALCUM);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SILVER_REGISTRY =
            ARMOR_MATERIALS.register("silver", () -> SILVER);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> TIN_REGISTRY =
            ARMOR_MATERIALS.register("tin", () -> TIN);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> CARAPACE_REGISTRY =
            ARMOR_MATERIALS.register("carapace", () -> CARAPACE);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ANTLER_REGISTRY =
            ARMOR_MATERIALS.register("antler", () -> ANTLER);

    private static ArmorMaterial material(String name, int enchantmentValue, Holder<SoundEvent> equipSound,
                                          float toughness, float knockbackResistance,
                                          int boots, int leggings, int chestplate, int helmet,
                                          Supplier<Ingredient> repairIngredient) {
        Map<ArmorItem.Type, Integer> defense = Map.of(
                ArmorItem.Type.BOOTS, boots,
                ArmorItem.Type.LEGGINGS, leggings,
                ArmorItem.Type.CHESTPLATE, chestplate,
                ArmorItem.Type.HELMET, helmet);
        return new ArmorMaterial(defense, enchantmentValue, equipSound, repairIngredient,
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, name))),
                toughness, knockbackResistance);
    }

    private ModArmorMaterials() {
    }

    public static void register(IEventBus modBus) {
        ARMOR_MATERIALS.register(modBus);
    }
}
