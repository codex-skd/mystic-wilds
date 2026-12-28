package com.skd.mysticwilds.item;

import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/** Silver hoe: a normal hoe that also grants the smite attribute (original {@code SilverHoeItem}). */
public class SmitingHoeItem extends HoeItem implements SmitingItem {
    private final ItemAttributeModifiers baseAttributes;
    private final float smite;

    public SmitingHoeItem(Tier tier, float attackDamage, float attackSpeed, float smite) {
        super(tier, new Item.Properties());
        this.baseAttributes = DiggerItem.createAttributes(tier, attackDamage, attackSpeed);
        this.smite = smite;
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        return withSmite(this.baseAttributes, this.smite, "silver_hoe_smite");
    }
}
