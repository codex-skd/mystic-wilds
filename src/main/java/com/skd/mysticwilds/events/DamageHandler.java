package com.skd.mysticwilds.events;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.init.ModModifiers;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Port of the original {@code events/forge/DamageHandler}.
 *
 * <ul>
 *   <li><b>Smite</b>: bonus damage to undead targets when the attacker is a player whose
 *       {@code mystic_wilds:smite} attribute is positive (granted by the silver tools).</li>
 *   <li><b>Blessed</b>: a player wearing silver armor burns undead attackers that hit them.</li>
 * </ul>
 *
 * <p>1.21.1 uses the split Forge events; {@link LivingDamageEvent} is the equivalent of the
 * original handler (fired just before the final damage is applied).</p>
 *
 * <p>The original skipped {@code FakePlayer} targets. Forge 1.21.1 no longer ships the
 * {@code FakePlayer} class, so only a plain {@link Player} check is possible;
 * {@code TODO(verify)} if another mod's fake player should be excluded.</p>
 */
@Mod.EventBusSubscriber(modid = MysticWilds.MODID)
public final class DamageHandler {
    @SubscribeEvent
    public static void onAttackDamage(LivingDamageEvent event) {
        DamageSource source = event.getSource();
        LivingEntity target = event.getEntity();

        if (target.isInvertedHealAndHarm()) {
            Entity trueAttacker = source.getEntity();
            if (trueAttacker instanceof Player player) {
                float smiteAmount = (float) player.getAttributeValue(ModModifiers.SMITE.getHolder().orElseThrow());
                event.setAmount(event.getAmount() + smiteAmount);
            }
        }

        if (target instanceof Player player) {
            Entity trueAttacker = source.getEntity();
            if (trueAttacker instanceof LivingEntity livingAttacker && livingAttacker.isInvertedHealAndHarm()) {
                float blessedAmount = (float) player.getAttributeValue(ModModifiers.BLESSED.getHolder().orElseThrow());
                if (blessedAmount > 0) {
                    // The on-fire source carries no attacker, so this cannot recursively trigger
                    // the smite/blessed branches of this handler.
                    trueAttacker.hurt(player.damageSources().onFire(), blessedAmount);
                }
            }
        }
    }

    private DamageHandler() {
    }
}
