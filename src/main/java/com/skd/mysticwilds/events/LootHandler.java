package com.skd.mysticwilds.events;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.init.ModModifiers;
import com.skd.mysticwilds.loot.Serendipity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LootingLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Port of the original {@code events/forge/LootHandler}.
 *
 * <p>Adds the player's serendipity attribute as extra looting levels. This covers every loot
 * table / function that asks 1.21.1's {@code LootContext.getLootingModifier()} (mob drops and the
 * enchanted-bonus loot conditions). The original also mixed into block fortune drops; that part is
 * documented in {@code docs/f3a_notes.md} as a deferred global-loot-modifier hook.</p>
 *
 * <p>The original also mixed into block fortune drops ({@code ApplyBonusCount}). The serendipity
 * fortune bonus for every loot table (vanilla and modded, including block drops) is now applied by
 * {@code com.skd.mysticwilds.mixin.ApplyBonusCountMixin}; the earlier
 * {@code com.skd.mysticwilds.loot.modifiers.SerendipityBlockDropsModifier} global loot modifier
 * approximation (F3 step f) has been superseded by it and disabled.</p>
 */
@Mod.EventBusSubscriber(modid = MysticWilds.MODID)
public final class LootHandler {
    @SubscribeEvent
    public static void onLooting(LootingLevelEvent event) {
        DamageSource source = event.getDamageSource();
        if (source != null && source.getEntity() instanceof Player player) {
            double serendipity = player.getAttributeValue(ModModifiers.SERENDIPITY.getHolder().orElseThrow());
            event.setLootingLevel(event.getLootingLevel() + Serendipity.calculateAdditional(serendipity));
        }
    }

    private LootHandler() {
    }
}
