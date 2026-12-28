package com.skd.mysticwilds.item;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.init.ModModifiers;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraftforge.common.ForgeMod;

import java.util.Locale;

/**
 * Single armor class that reproduces the per-metal bonuses of the original
 * {@code CopperArmorItem}, {@code LeadArmorItem}, {@code OrichalcumArmorItem},
 * {@code SapphireArmorItem}, {@code SilverArmorItem} and {@code TinArmorItem}.
 *
 * <p>1.21.1 stores attributes in an immutable item component, so the pieces override
 * {@link #getDefaultAttributeModifiers()} and append their bonus to the vanilla armor/toughness
 * map. The attribute holders and Forge attributes are resolved lazily, when attributes are
 * calculated, never during item construction.</p>
 *
 * <p>Modifier ids include the metal and the armor type, so wearing several pieces of the same set
 * never collides in the entity's attribute map (the original used one id per equipment slot).</p>
 */
public class MetalArmorItem extends ArmorItem {
    private final Metal metal;

    public MetalArmorItem(Holder<ArmorMaterial> material, Type type, Item.Properties properties, Metal metal) {
        super(material, type, properties);
        this.metal = metal;
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        ItemAttributeModifiers base = ArmorConfigHelper.applyArmorConfig(super.getDefaultAttributeModifiers(),
                this.metal.name().toLowerCase(Locale.ROOT), this.getType());
        EquipmentSlotGroup group = EquipmentSlotGroup.bySlot(this.getType().getSlot());
        boolean upperPiece = this.getType() == Type.CHESTPLATE || this.getType() == Type.LEGGINGS;

        switch (this.metal) {
            case COPPER -> base = add(base, Attributes.MAX_HEALTH, 1.0D,
                    AttributeModifier.Operation.ADD_VALUE, group, "health");
            case LEAD -> base = add(base, Attributes.KNOCKBACK_RESISTANCE, upperPiece ? 0.08D : 0.04D,
                    AttributeModifier.Operation.ADD_VALUE, group, "knockback_resistance");
            case ORICHALCUM -> {
                double amount = upperPiece ? 0.10D : 0.05D;
                base = add(base, Attributes.MOVEMENT_SPEED, amount,
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE, group, "movement_speed");
                base = add(base, ForgeMod.SWIM_SPEED.getHolder().orElseThrow(), amount,
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE, group, "swim_speed");
            }
            case SAPPHIRE -> {
                base = add(base, ModModifiers.SERENDIPITY.getHolder().orElseThrow(), upperPiece ? 0.50D : 0.25D,
                        AttributeModifier.Operation.ADD_VALUE, group, "serendipity");
                base = add(base, Attributes.LUCK, 1.0D,
                        AttributeModifier.Operation.ADD_VALUE, group, "luck");
            }
            case SILVER -> {
                base = add(base, Attributes.ATTACK_DAMAGE, upperPiece ? 0.06D : 0.02D,
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, group, "attack_damage");
                base = add(base, ModModifiers.BLESSED.getHolder().orElseThrow(), 1.0D,
                        AttributeModifier.Operation.ADD_VALUE, group, "blessed");
            }
            case TIN -> {
                double amount = upperPiece ? 0.50D : 0.25D;
                // 1.21.1 split the old Forge reach attribute into a block and an entity range.
                base = add(base, Attributes.BLOCK_INTERACTION_RANGE, amount,
                        AttributeModifier.Operation.ADD_VALUE, group, "block_reach");
                base = add(base, Attributes.ENTITY_INTERACTION_RANGE, amount,
                        AttributeModifier.Operation.ADD_VALUE, group, "entity_reach");
            }
        }

        return base;
    }

    private ItemAttributeModifiers add(ItemAttributeModifiers base, Holder<Attribute> attribute, double amount,
                                       AttributeModifier.Operation operation, EquipmentSlotGroup group, String suffix) {
        return base.withModifierAdded(attribute, new AttributeModifier(this.modifierId(suffix), amount, operation), group);
    }

    private ResourceLocation modifierId(String suffix) {
        String path = this.metal.name().toLowerCase(Locale.ROOT) + "_" + this.getType().getName() + "_" + suffix;
        return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, path);
    }

    /** Armor sets that carry custom attribute bonuses. */
    public enum Metal {
        COPPER,
        LEAD,
        ORICHALCUM,
        SAPPHIRE,
        SILVER,
        TIN
    }
}
