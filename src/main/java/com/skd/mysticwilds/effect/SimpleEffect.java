package com.skd.mysticwilds.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * Port of the original 1.18.2 {@code effects/SimpleEffect}: a plain effect with no per-tick
 * behaviour. Used by the serendipity effect; its attribute modifier is attached after the
 * attribute registry is populated (see {@code ModEffects}).
 */
public class SimpleEffect extends MobEffect {
    public SimpleEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
