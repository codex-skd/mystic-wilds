package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.effect.SimpleEffect;
import com.skd.mysticwilds.effect.SlowRegenerationEffect;
import com.skd.mysticwilds.effect.WakefulEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Mob effect registry (F2 step 4). The original also registered the serendipity potion here; the
 * potion is deferred because it needs the unported brewing-recipe system (see
 * docs/f2_step4_notes.md).
 */
public final class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, MysticWilds.MODID);

    /** 1.21.1 attribute modifiers use resource locations instead of the old UUID strings. */
    public static final ResourceLocation SERENDIPITY_MODIFIER_ID =
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "serendipity");

    public static final DeferredHolder<MobEffect, MobEffect> WAKEFUL = MOB_EFFECTS.register("wakeful", WakefulEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> SLOW_REGENERATION =
            MOB_EFFECTS.register("slow_regeneration", SlowRegenerationEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> SERENDIPITY =
            MOB_EFFECTS.register("serendipity", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0x8c348c));

    private ModEffects() {
    }

    public static void register(IEventBus modBus) {
        MOB_EFFECTS.register(modBus);
        modBus.addListener(ModEffects::onCommonSetup);
    }

    /**
     * The attribute registry is populated after the mob effect registry, so the serendipity
     * effect's attribute modifier cannot be attached while the effect is created. It is added
     * once all registries are frozen; the amount is scaled by (amplifier + 1) at application
     * time, matching the original addAttributeModifier call.
     */
    private static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> SERENDIPITY.get().addAttributeModifier(
                ModModifiers.SERENDIPITY,
                SERENDIPITY_MODIFIER_ID,
                1.25D,
                AttributeModifier.Operation.ADD_VALUE));
    }
}
