package com.skd.mysticwilds.network;

import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.network.CustomPayloadEvent;
import net.minecraftforge.fml.loading.FMLEnvironment;

import java.util.UUID;
import java.util.function.Consumer;

/**
 * Port of the original {@code network/ShoulderRide}. The packet carries the shoulder capability
 * snapshot of one player; clients apply it to their local copy of that player.
 *
 * <p>The client half is injected from {@code client.ClientSetup} at client setup, so this common
 * class never references any client-only class and a dedicated server cannot load one.</p>
 */
public class ShoulderRide {
    private static Consumer<ShoulderRide> clientHandler;

    private final CompoundTag tag;
    private final UUID id;

    public static void setClientHandler(Consumer<ShoulderRide> handler) {
        clientHandler = handler;
    }

    public ShoulderRide(FriendlyByteBuf buffer) {
        this.id = buffer.readUUID();
        CompoundTag decoded = buffer.readNbt();
        this.tag = decoded == null ? new CompoundTag() : decoded;
    }

    public ShoulderRide(Player player, IPlayerShoulderCapability cap) {
        this.id = player.getUUID();
        this.tag = cap.serializeNBT(player.level().registryAccess());
    }

    public CompoundTag getTag() {
        return tag;
    }

    public UUID getId() {
        return id;
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeUUID(id);
        buffer.writeNbt(tag);
    }

    public static void handle(ShoulderRide message, CustomPayloadEvent.Context context) {
        if (FMLEnvironment.dist.isClient() && clientHandler != null) {
            clientHandler.accept(message);
        }
        context.setPacketHandled(true);
    }
}
