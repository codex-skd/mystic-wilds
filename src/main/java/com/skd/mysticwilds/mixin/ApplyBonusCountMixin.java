package com.skd.mysticwilds.mixin;

import com.skd.mysticwilds.init.ModModifiers;
import com.skd.mysticwilds.loot.Serendipity;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Port of the original {@code mixins/MixinApplyBonusCount} (F4).
 *
 * <p>When a loot function {@code ApplyBonusCount} runs with the Fortune enchantment and a player is
 * the {@code THIS_ENTITY} of the loot context, the player's serendipity attribute is rolled for
 * extra enchantment levels before the count formula runs. This is table-agnostic: it applies to
 * vanilla and modded loot tables alike, and replaces the
 * {@code com.skd.mysticwilds.loot.modifiers.SerendipityBlockDropsModifier} approximation.</p>
 *
 * <p>The serendipity bonus is computed inline (no {@code @Unique} state) so the injector is
 * thread-safe, and the level is never lowered: {@link Serendipity#calculateAdditional(double)}
 * returns a non-negative number of extra levels.</p>
 */
@Mixin(ApplyBonusCount.class)
public abstract class ApplyBonusCountMixin {
    @Shadow
    @Final
    private Holder<Enchantment> enchantment;

    @ModifyVariable(
            method = "run(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/storage/loot/LootContext;)Lnet/minecraft/world/item/ItemStack;",
            at = @At(
                    value = "INVOKE_ASSIGN",
                    target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getItemEnchantmentLevel(Lnet/minecraft/core/Holder;Lnet/minecraft/world/item/ItemStack;)I"
            )
    )
    private int mysticwilds$addSerendipityToFortuneLevel(int enchantmentLevel, ItemStack stack, LootContext context) {
        if (this.enchantment.is(Enchantments.FORTUNE)) {
            Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
            if (entity instanceof Player player) {
                double serendipity = player.getAttributeValue(ModModifiers.SERENDIPITY.getHolder().orElseThrow());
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
