package com.skd.mysticwilds.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/** Silver sword: a normal sword that also grants the smite attribute (original {@code SilverSwordItem}). */
public class SmitingSwordItem extends SwordItem implements SmitingItem {
    private final ItemAttributeModifiers baseAttributes;
    private final float smite;

    public SmitingSwordItem(Tier tier, int attackDamage, float attackSpeed, float smite) {
        super(tier, new Item.Properties());
        this.baseAttributes = SwordItem.createAttributes(tier, attackDamage, attackSpeed);
        this.smite = smite;
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        return withSmite(this.baseAttributes, this.smite, "silver_sword_smite");
    }
}
