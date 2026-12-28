package com.skd.mysticwilds.network;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

/**
 * Port of the original {@code network/Networking} to Forge 1.21.1's {@code ChannelBuilder}/
 * {@code SimpleChannel}. The channel is created and its one message is registered from
 * {@code FMLCommonSetupEvent} (see {@code events.NetworkSetup}), which still runs before Forge
 * locks the network registry at the {@code COMPLETE} loading phase.
 */
public final class Networking {
    private static SimpleChannel channel;

    public static void init() {
        if (channel != null) {
            return;
        }
        synchronized (Networking.class) {
            if (channel != null) {
                return;
            }
            SimpleChannel built = ChannelBuilder
                    .named(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "shoulder_ride"))
                    .networkProtocolVersion(1)
                    .simpleChannel();

            built.messageBuilder(ShoulderRide.class)
                    .direction(PacketFlow.CLIENTBOUND)
                    .encoder(ShoulderRide::encode)
                    .decoder(ShoulderRide::new)
                    .consumerMainThread(ShoulderRide::handle)
                    .add();

            built.build();
            channel = built;
        }
    }

    private static SimpleChannel channel() {
        if (channel == null) {
            init();
        }
        return channel;
    }

    public static void sendToAll(ShoulderRide message) {
        channel().send(message, PacketDistributor.ALL.noArg());
    }

    public static void sendTo(ShoulderRide message, ServerPlayer player) {
        channel().send(message, PacketDistributor.PLAYER.with(player));
    }

    private Networking() {
    }
}
