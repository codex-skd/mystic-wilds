package com.skd.mysticwilds.potions;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;

import java.util.List;
import java.util.function.Supplier;

/**
 * Port of the original {@code SupplierPotion}: keeps the effect list as suppliers so the potion can
 * be registered before the mob-effect holders are resolved.
 */
public class SupplierPotion extends Potion {
    private final List<Supplier<MobEffectInstance>> effectSuppliers;
    private List<MobEffectInstance> effectList;

    @SafeVarargs
    public SupplierPotion(Supplier<MobEffectInstance>... effects) {
        super();
        this.effectSuppliers = List.of(effects);
    }

    @Override
    public List<MobEffectInstance> getEffects() {
        if (effectList == null) {
            effectList = effectSuppliers.stream().map(Supplier::get).toList();
        }
        return effectList;
    }

    @Override
    public boolean hasInstantEffects() {
        for (MobEffectInstance effect : getEffects()) {
            if (effect.getEffect().value().isInstantenous()) {
                return true;
            }
        }
        return false;
    }
}
