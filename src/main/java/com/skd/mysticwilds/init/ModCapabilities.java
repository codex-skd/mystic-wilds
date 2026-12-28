package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.api.IAnimalCooldownCapability;
import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Registers the capability interfaces on the mod event bus, exactly like the original
 * {@code init/ModCapabilities}.
 */
@Mod.EventBusSubscriber(modid = MysticWilds.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModCapabilities {
    @SuppressWarnings("removal")
    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(IAnimalCooldownCapability.class);
        event.register(IPlayerShoulderCapability.class);
    }

    private ModCapabilities() {
    }
}
