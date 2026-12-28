package com.skd.mysticwilds.events;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.network.Networking;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/**
 * Registers the mod's custom payloads on {@code RegisterPayloadHandlersEvent} (mod bus). This
 * replaces Forge's {@code SimpleChannel} setup from {@code FMLCommonSetupEvent}; the registrar
 * also declares the network protocol version ("1") here.
 */
@EventBusSubscriber(modid = MysticWilds.MODID, bus = EventBusSubscriber.Bus.MOD)
public final class NetworkSetup {
    @SubscribeEvent
    public static void onRegisterPayloads(RegisterPayloadHandlersEvent event) {
        Networking.register(event);
    }

    private NetworkSetup() {
    }
}
