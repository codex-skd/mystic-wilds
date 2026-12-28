package com.skd.mysticwilds.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.skd.mysticwilds.init.ModModifiers;
import com.skd.mysticwilds.loot.Serendipity;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Serendipity as extra looting levels for mob drops (replaces the Forge LootingLevelEvent handler).
 * Same approach as {@link ApplyBonusCountMixin}: the player's serendipity attribute is rolled for
 * extra levels of the enchantment level used by enchanted_count_increase when it is Looting.
 * The level is never lowered.
 *
 * <p>The call result is modified instead of the local variable: NeoForge 21.1.265+ patches this
 * method (loot enchantment level event), so the variable is no longer assigned right after the call.</p>
 */
@Mixin(EnchantedCountIncreaseFunction.class)
public abstract class EnchantedCountIncreaseMixin {
    @Shadow
    @Final
    private Holder<Enchantment> enchantment;

    @ModifyExpressionValue(
            method = "run(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/storage/loot/LootContext;)Lnet/minecraft/world/item/ItemStack;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getEnchantmentLevel(Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/LivingEntity;)I"
            )
    )
    private int mysticwilds$addSerendipityToLootingLevel(int enchantmentLevel, @Local(argsOnly = true) LootContext context) {
        if (this.enchantment.is(Enchantments.LOOTING)) {
            Entity entity = context.getParamOrNull(LootContextParams.ATTACKING_ENTITY);
            if (entity instanceof Player player) {
                double serendipity = player.getAttributeValue(ModModifiers.SERENDIPITY);
                if (serendipity > 0.0D) {
                    int additional = Serendipity.calculateAdditional(serendipity);
                    if (additional > 0) {
                        return enchantmentLevel + additional;
                    }
                }
            }
        }
        return enchantmentLevel;
    }
}
