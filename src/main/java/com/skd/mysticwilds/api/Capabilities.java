package com.skd.mysticwilds.api;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.resources.ResourceLocation;

/**
 * Legacy capability id constants from the original. The Forge capability tokens were removed
 * during the NeoForge migration: the capabilities were replaced by data attachments registered in
 * {@code init.ModAttachments}.
 */
public final class Capabilities {
    public static final ResourceLocation ANIMAL_COOLDOWN_ID =
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "animal_cooldown");
    public static final ResourceLocation PLAYER_SHOULDER_ID =
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "player_shoulder");

    private Capabilities() {
    }
}
