package com.skd.mysticwilds.item;

import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.config.IArmorConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/**
 * Rebuilds the vanilla armor/toughness attribute modifiers of an armor piece from
 * {@link ConfigManager#ARMOR_CONFIGS} every time the modifiers are requested (no caching),
 * so config edits take effect without a restart.
 *
 * <p>1.21.1 vanilla {@code ArmorItem} adds {@link Attributes#ARMOR} and
 * {@link Attributes#ARMOR_TOUGHNESS} (both {@code ADD_VALUE}) with the shared modifier id
 * {@code minecraft:armor.<type>} ({@code armor.feet}, {@code armor.legs}, {@code armor.chestplate},
 * {@code armor.helmet}); the toughness modifier is added even when the value is 0, only the
 * knockback resistance modifier is omitted at 0. Every other modifier (per-metal bonuses,
 * the antler health bonus, ...) is kept untouched.</p>
 */
public final class ArmorConfigHelper {

    private ArmorConfigHelper() {
    }

    public static ItemAttributeModifiers applyArmorConfig(ItemAttributeModifiers base, String configName, ArmorItem.Type type) {
        if (type == ArmorItem.Type.BODY) {
            return base;
        }
        IArmorConfig config = getLoadedConfig(configName);
        if (config == null) {
            return base;
        }
        double defense;
        float toughness;
        try {
            defense = switch (type) {
                case BOOTS -> config.getFeet();
                case LEGGINGS -> config.getLegs();
                case CHESTPLATE -> config.getChest();
                case HELMET -> config.getHead();
                default -> 0.0D;
            };
            toughness = config.getToughness();
        } catch (IllegalStateException e) {
            // ConfigValue#get() before the config is loaded.
            return base;
        }

        ResourceLocation vanillaId = ResourceLocation.withDefaultNamespace("armor." + type.getName());
        EquipmentSlotGroup group = EquipmentSlotGroup.bySlot(type.getSlot());
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        builder.add(Attributes.ARMOR, new AttributeModifier(vanillaId, defense, AttributeModifier.Operation.ADD_VALUE), group);
        builder.add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(vanillaId, toughness, AttributeModifier.Operation.ADD_VALUE), group);
        for (ItemAttributeModifiers.Entry entry : base.modifiers()) {
            // Only strip the vanilla armor/toughness entries; the vanilla knockback modifier
            // reuses the same id on a different attribute and must survive the filter.
            if (entry.matches(Attributes.ARMOR, vanillaId) || entry.matches(Attributes.ARMOR_TOUGHNESS, vanillaId)) {
                continue;
            }
            builder.add(entry.attribute(), entry.modifier(), entry.slot());
        }
        return builder.build();
    }

    private static IArmorConfig getLoadedConfig(String configName) {
        if (ConfigManager.COMMON_CONFIG == null || !ConfigManager.COMMON_CONFIG.isLoaded()) {
            return null;
        }
        return ConfigManager.getArmorConfig(configName);
    }
}
