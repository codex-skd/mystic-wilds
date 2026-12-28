package com.skd.mysticwilds.events;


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
public final class LootHandler {
    // Mob-drop serendipity (extra looting levels) is applied by EnchantedCountIncreaseMixin; block-drop serendipity by ApplyBonusCountMixin.

    private LootHandler() {
    }
}
