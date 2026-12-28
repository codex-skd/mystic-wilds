package com.skd.mysticwilds.item;

import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/** Silver knife: a normal knife that also grants the smite attribute (original {@code SilverKnifeItem}). */
public class SmitingKnifeItem extends KnifeItem implements SmitingItem {
    private final ItemAttributeModifiers baseAttributes;
    private final float smite;

    public SmitingKnifeItem(Tier tier, float attackDamage, float attackSpeed, float smite) {
        super(tier, new net.minecraft.world.item.Item.Properties());
        this.baseAttributes = DiggerItem.createAttributes(tier, attackDamage, attackSpeed);
        this.smite = smite;
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        return withSmite(this.baseAttributes, this.smite, "silver_knife_smite");
    }
}
