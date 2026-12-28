package com.skd.mysticwilds.capability;

import com.skd.mysticwilds.api.IAnimalCooldownCapability;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

/**
 * Port of the original animal cooldown capability. The expiry is stored in overworld game time, as
 * in the original, so it survives a save/load cycle through the entity's attachment data.
 */
public class AnimalCooldownCapability implements IAnimalCooldownCapability {
    private long expiry = -1L;

    @Override
    public long getExpiry() {
        return expiry;
    }

    @Override
    public void setExpiry(long value) {
        this.expiry = value;
    }

    @Override
    public void setCooldown(int value) {
        this.expiry = getGameTime() + value;
    }

    private long getGameTime() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return 0L;
        }
        ServerLevel overworld = server.getLevel(Level.OVERWORLD);
        return overworld != null ? overworld.getGameTime() : 0L;
    }

    @Override
    public boolean hasExpired() {
        return getGameTime() >= expiry;
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider registries) {
        CompoundTag result = new CompoundTag();
        result.putLong("expiry", expiry);
        return result;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider registries, CompoundTag nbt) {
        this.expiry = nbt.getLong("expiry");
    }
}
