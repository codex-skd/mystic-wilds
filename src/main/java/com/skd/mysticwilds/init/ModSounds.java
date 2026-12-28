package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Sound event registry (F2 step 4). Names match the original {@code init/ModSounds} exactly.
 * No {@code sounds.json} is generated in this step; the later data step converts it.
 */
public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, MysticWilds.MODID);

    private static DeferredHolder<SoundEvent, SoundEvent> sound(String name) {
        return SOUND_EVENTS.register(name,
                () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, name)));
    }

    // Endermini
    public static final DeferredHolder<SoundEvent, SoundEvent> ENDERMINI_DEATH = sound("mob.endermini.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENDERMINI_HIT = sound("mob.endermini.hit");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENDERMINI_IDLE = sound("mob.endermini.idle");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENDERMINI_PORTAL = sound("mob.endermini.portal");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENDERMINI_SCREAM = sound("mob.endermini.scream");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENDERMINI_STARE = sound("mob.endermini.stare");

    // Sprout
    public static final DeferredHolder<SoundEvent, SoundEvent> SPROUT_AMBIENT = sound("mob.sprout.ambient");

    // Fennec
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_AGGRO = sound("mob.fennec.aggro");
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_BARK = sound("mob.fennec.bark");
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_BITE = sound("mob.fennec.bite");
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_DEATH = sound("mob.fennec.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_EAT = sound("mob.fennec.eat");
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_IDLE = sound("mob.fennec.idle");
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_SLEEP = sound("mob.fennec.sleep");
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_SNIFF = sound("mob.fennec.sniff");
    public static final DeferredHolder<SoundEvent, SoundEvent> FENNEC_SPIT = sound("mob.fennec.spit");

    // Silkworm
    public static final DeferredHolder<SoundEvent, SoundEvent> SILKWORM_EGG_USE = sound("mob.silkworm.egg.use");
    public static final DeferredHolder<SoundEvent, SoundEvent> SILKWORM_PLOP = sound("mob.silkworm.plop");
    public static final DeferredHolder<SoundEvent, SoundEvent> SILKWORM_AMBIENT = sound("mob.silkworm.ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> SILKWORM_DEATH = sound("mob.silkworm.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> SILKWORM_HURT = sound("mob.silkworm.hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> SILKWORM_STEP = sound("mob.silkworm.step");
    public static final DeferredHolder<SoundEvent, SoundEvent> SILKWORM_EAT = sound("mob.silkworm.eat");

    // Lava cat
    public static final DeferredHolder<SoundEvent, SoundEvent> LAVA_CAT_SIZZLE = sound("mob.lava_cat.sizzle");
    public static final DeferredHolder<SoundEvent, SoundEvent> LAVA_CAT_AMBIENT = sound("mob.lava_cat.ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> LAVA_CAT_DEATH = sound("mob.lava_cat.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> LAVA_CAT_HURT = sound("mob.lava_cat.hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> LAVA_CAT_PURR = sound("mob.lava_cat.purr");
    public static final DeferredHolder<SoundEvent, SoundEvent> LAVA_CAT_PURREOW = sound("mob.lava_cat.purreow");

    // Squid
    public static final DeferredHolder<SoundEvent, SoundEvent> SQUID_MILK = sound("mob.squid.milk");

    // Unripe pearl and pearleporter
    public static final DeferredHolder<SoundEvent, SoundEvent> UNRIPE_PEARL_USE = sound("item.unripe_pearl.use");
    public static final DeferredHolder<SoundEvent, SoundEvent> PEARLEPORTER_USE = sound("item.pearleporter.use");

    // Duck
    public static final DeferredHolder<SoundEvent, SoundEvent> DUCK_SWIM = sound("mob.duck.swim");

    private ModSounds() {
    }

    public static void register(IEventBus modBus) {
        SOUND_EVENTS.register(modBus);
    }
}
