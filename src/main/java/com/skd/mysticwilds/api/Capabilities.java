package com.skd.mysticwilds.api;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

/**
 * Capability tokens and ids ported from the original. Forge 1.21.1 still exposes the classic
 * {@link CapabilityManager#get(CapabilityToken)} / {@code CapabilityToken} API, so the tokens are
 * resolved statically exactly like the original. The matching interfaces are registered in
 * {@code init.ModCapabilities} through {@code RegisterCapabilitiesEvent}.
 */
public final class Capabilities {
    public static final ResourceLocation ANIMAL_COOLDOWN_ID =
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "animal_cooldown");
    public static final ResourceLocation PLAYER_SHOULDER_ID =
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "player_shoulder");

    public static final Capability<IAnimalCooldownCapability> ANIMAL_COOLDOWN =
            CapabilityManager.get(new CapabilityToken<>() {
            });
    public static final Capability<IPlayerShoulderCapability> PLAYER_SHOULDER =
            CapabilityManager.get(new CapabilityToken<>() {
            });

    private Capabilities() {
    }
}
