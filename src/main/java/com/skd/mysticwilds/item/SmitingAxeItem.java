package com.skd.mysticwilds.item;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/** Silver axe: a normal axe that also grants the smite attribute (original {@code SilverAxeItem}). */
public class SmitingAxeItem extends AxeItem implements SmitingItem {
    private final ItemAttributeModifiers baseAttributes;
    private final float smite;

    public SmitingAxeItem(Tier tier, float attackDamage, float attackSpeed, float smite) {
        super(tier, new Item.Properties());
        this.baseAttributes = DiggerItem.createAttributes(tier, attackDamage, attackSpeed);
        this.smite = smite;
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        return withSmite(this.baseAttributes, this.smite, "silver_axe_smite");
    }
}
