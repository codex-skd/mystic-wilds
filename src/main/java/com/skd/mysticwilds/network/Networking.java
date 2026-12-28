package com.skd.mysticwilds.network;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

/**
 * Port of the original {@code network/Networking} to NeoForge 21.1 custom payloads. The one
 * clientbound payload is registered from {@link #register} on {@code RegisterPayloadHandlersEvent}
 * (see {@code events.NetworkSetup}); sending goes through NeoForge's {@code PacketDistributor}.
 */
public final class Networking {
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(ShoulderRide.TYPE, ShoulderRide.STREAM_CODEC, ShoulderRide::handle);
    }

    public static void sendToAll(ShoulderRide message) {
        PacketDistributor.sendToAllPlayers(message);
    }

    public static void sendTo(ShoulderRide message, ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, message);
    }

    private Networking() {
    }
}
