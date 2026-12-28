package com.skd.mysticwilds.api;

import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.common.util.INBTSerializable;

public interface IAnimalCooldownCapability extends INBTSerializable<CompoundTag> {
    long getExpiry();

    void setExpiry(long value);

    void setCooldown(int value);

    boolean hasExpired();
}
