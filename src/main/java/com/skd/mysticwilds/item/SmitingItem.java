package com.skd.mysticwilds.item;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.init.ModModifiers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/**
 * Port of the original {@code ISmitingItem}. Silver tools grant the custom
 * {@code mystic_wilds:smite} attribute while held in the main hand; the extra damage against
 * undead is applied by {@link com.skd.mysticwilds.events.DamageHandler}.
 *
 * <p>The attribute holder is resolved lazily inside {@link #withSmite} (at attribute-computation
 * time), never in a static initializer, so it is safe with the deferred registry order.</p>
 */
public interface SmitingItem {
    default ItemAttributeModifiers withSmite(ItemAttributeModifiers base, float amount, String modifierPath) {
        return base.withModifierAdded(
                ModModifiers.SMITE.getHolder().orElseThrow(),
                new AttributeModifier(
                        ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, modifierPath),
                        amount,
                        AttributeModifier.Operation.ADD_VALUE),
                EquipmentSlotGroup.MAINHAND);
    }
}
