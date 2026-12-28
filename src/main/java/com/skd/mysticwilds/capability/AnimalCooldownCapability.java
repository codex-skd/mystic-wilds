package com.skd.mysticwilds.capability;

import com.skd.mysticwilds.api.Capabilities;
import com.skd.mysticwilds.api.IAnimalCooldownCapability;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.LongTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Port of the original animal cooldown capability. The expiry is stored in overworld game time, as
 * in the original, so it survives a save/load cycle through the entity's {@code ForgeCaps} tag.
 */
public class AnimalCooldownCapability implements IAnimalCooldownCapability, ICapabilitySerializable<LongTag> {
    private final LazyOptional<IAnimalCooldownCapability> optional = LazyOptional.of(() -> this);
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

    @NotNull
    @Override
    public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return Capabilities.ANIMAL_COOLDOWN.orEmpty(cap, optional);
    }

    @Override
    public LongTag serializeNBT(HolderLookup.Provider registries) {
        return LongTag.valueOf(expiry);
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider registries, LongTag nbt) {
        this.expiry = nbt.getAsLong();
    }
}
