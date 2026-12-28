package com.skd.mysticwilds.client.network;

import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import com.skd.mysticwilds.init.ModAttachments;
import com.skd.mysticwilds.network.ShoulderRide;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * Client-only half of {@link ShoulderRide}. It is referenced only from the packet handler after a
 * {@code Dist.CLIENT} check, so a dedicated server never loads this class.
 */
public final class ShoulderRideClientHandler {
    public static void handle(ShoulderRide message) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer local = minecraft.player;
        if (local == null) {
            return;
        }

        Player target = local;
        if (!local.getUUID().equals(message.getId())) {
            Level level = minecraft.level;
            if (level == null) {
                return;
            }
            target = level.getPlayerByUUID(message.getId());
        }
        if (target == null) {
            return;
        }

        Player resolved = target;
        IPlayerShoulderCapability cap = target.getData(ModAttachments.PLAYER_SHOULDER);
        cap.deserializeNBT(resolved.level().registryAccess(), message.getTag());
    }

    private ShoulderRideClientHandler() {
    }
}
