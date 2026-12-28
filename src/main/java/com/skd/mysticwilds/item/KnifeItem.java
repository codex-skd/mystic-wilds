package com.skd.mysticwilds.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;

/**
 * Port of the original noobutil {@code BaseItems.KnifeItem}: a digger item that is effective on
 * logs, with the knife damage/speed supplied through the item attribute component.
 */
public class KnifeItem extends DiggerItem {
    public KnifeItem(Tier tier, Item.Properties properties) {
        super(tier, BlockTags.LOGS, properties);
    }
}
