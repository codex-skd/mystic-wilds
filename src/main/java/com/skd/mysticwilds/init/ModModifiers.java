package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * Custom player attributes from the original {@code init/ModModifiers} (F2 step 4).
 *
 * <p>These are plain Forge/vanilla attributes, so they map cleanly to 1.21.1. Their gameplay
 * consumers are not ported yet: the damage handler (blessed/smite), the loot handler and the
 * apply-bonus mixin (serendipity), the sapphire/silver armor sets (all of them) and the
 * carapax value. Only serendipity currently has an active consumer, the serendipity effect.</p>
 *
 * <p>The original added blessed, smite and serendipity to players; carapax was registered but
 * never attached to any entity type, so that behaviour is kept.</p>
 */
public final class ModModifiers {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(Registries.ATTRIBUTE, MysticWilds.MODID);

    public static final RegistryObject<Attribute> BLESSED = ATTRIBUTES.register("blessed",
            () -> new RangedAttribute("mystic_wilds.blessed", 0D, 0D, 10D).setSyncable(true));
    public static final RegistryObject<Attribute> SMITE = ATTRIBUTES.register("smite",
            () -> new RangedAttribute("mystic_wilds.smite", 0D, 0D, 5D).setSyncable(true));
    public static final RegistryObject<Attribute> SERENDIPITY = ATTRIBUTES.register("serendipity",
            () -> new RangedAttribute("mystic_wilds.serendipity", 0D, 0D, 10D).setSyncable(true));
    public static final RegistryObject<Attribute> CARAPAX = ATTRIBUTES.register("carapax",
            () -> new RangedAttribute("mystic_wilds.carapax", 0D, 0D, 10D).setSyncable(true));

    private ModModifiers() {
    }

    public static void register(IEventBus modBus) {
        ATTRIBUTES.register(modBus);
        modBus.addListener(ModModifiers::onEntityAttributeModification);
    }

    private static void onEntityAttributeModification(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, BLESSED.getHolder().orElseThrow());
        event.add(EntityType.PLAYER, SMITE.getHolder().orElseThrow());
        event.add(EntityType.PLAYER, SERENDIPITY.getHolder().orElseThrow());
    }
}
