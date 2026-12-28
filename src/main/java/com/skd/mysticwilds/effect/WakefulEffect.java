package com.skd.mysticwilds.effect;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.stats.Stats;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/**
 * Port of the original 1.18.2 {@code effects/WakefulEffect}: instantly resets the player's
 * "time since rest" statistic (used by the dandelion cordial to avoid phantoms).
 */
public class WakefulEffect extends InstantenousMobEffect {
    public WakefulEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xffffff);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity instanceof Player player) {
            player.resetStat(Stats.CUSTOM.get(Stats.TIME_SINCE_REST));
            player.displayClientMessage(Component.translatable("message.dandelion_cordial")
                    .setStyle(Style.EMPTY.withColor(TextColor.fromLegacyFormat(ChatFormatting.YELLOW))), false);
        }
        return true;
    }
}
