package com.skd.mysticwilds.api;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import org.jetbrains.annotations.Nullable;

/**
 * Player shoulder capability ported from the original. The serialization methods inherited from
 * {@link ICapabilitySerializable} use the 1.21.1 {@code HolderLookup.Provider} signatures.
 */
public interface IPlayerShoulderCapability extends ICapabilitySerializable<CompoundTag> {
    CompoundTag getAnimalSerialized();

    boolean isShouldered();

    ResourceLocation getEntityName();

    @Nullable
    EntityType<?> getEntityType(ResourceLocation registryName);

    @Nullable
    EntityType<?> getEntityType();

    void drop();

    void shoulder(Entity entity);

    CompoundTag generateShoulderNBT();
}
