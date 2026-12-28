package com.skd.mysticwilds.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/**
 * Port of the original 1.18.2 {@code effects/SlowRegenerationEffect}. In 1.21.1 the tick
 * predicate is {@code shouldApplyEffectTickThisTick} and {@code applyEffectTick} returns a
 * boolean that tells the game whether the effect should stay (true) or be removed (false).
 */
public class SlowRegenerationEffect extends MobEffect {
    public SlowRegenerationEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x0034e1eb);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.getHealth() < entity.getMaxHealth() && entity.tickCount % 50 == 0) {
            entity.heal(1.0F);
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        int k = 50 >> amplifier;
        return k <= 0 || duration % k == 0;
    }

    @Override
    public boolean isBeneficial() {
        return true;
    }
}
