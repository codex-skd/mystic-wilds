package com.skd.mysticwilds.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

/**
 * Bowl food (salads). Port of NoobUtil's {@code BaseItems.BowlItem}/{@code MultiReturnItem}:
 * eaten like normal food and gives back an empty bowl when finished.
 */
public class BowlFoodItem extends Item {
    public BowlFoodItem(Properties properties) {
        super(properties);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.EAT;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack returned = new ItemStack(Items.BOWL);
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (result.isEmpty()) {
            return returned;
        }
        if (entity instanceof Player player && !player.getInventory().add(returned)) {
            player.drop(returned, false);
        }
        return result;
    }
}
