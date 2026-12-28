package com.skd.mysticwilds.network;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;
import java.util.function.Consumer;

/**
 * Port of the original {@code network/ShoulderRide}. The packet carries the shoulder capability
 * snapshot of one player; clients apply it to their local copy of that player.
 *
 * <p>The client half is injected from {@code client.ClientSetup} at client setup, so this common
 * class never references any client-only class and a dedicated server cannot load one.</p>
 *
 * <p>Registered as a clientbound custom payload in {@link Networking#register} (see
 * {@code events.NetworkSetup}); payload handlers run on the main thread by default.</p>
 */
public class ShoulderRide implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ShoulderRide> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "shoulder_ride"));

    public static final StreamCodec<FriendlyByteBuf, ShoulderRide> STREAM_CODEC =
            StreamCodec.of((buf, msg) -> msg.encode(buf), ShoulderRide::new);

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

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    /**
     * Registered with {@code playToClient}, so this only runs on the client; the common-safe
     * indirection keeps client classes off the dedicated server. Handlers run on the main
     * thread by default, so no {@code enqueueWork} is needed.
     */
    public static void handle(ShoulderRide message, IPayloadContext context) {
        if (clientHandler != null) {
            clientHandler.accept(message);
        }
    }
}
