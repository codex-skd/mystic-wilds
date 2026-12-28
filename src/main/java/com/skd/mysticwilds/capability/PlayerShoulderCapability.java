package com.skd.mysticwilds.capability;

import com.skd.mysticwilds.api.Capabilities;
import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Port of the original player shoulder capability.
 *
 * <p>Unlike the original, this port does not mirror the carried animal into the vanilla shoulder
 * {@code CompoundTag} slots. Those slots are protected and the original had to keep them alive with
 * a mixin; here the capability itself is the single source of truth and is synced to clients with
 * the {@code ShoulderRide} packet. Vanilla shoulder entities (parrots) therefore keep working
 * untouched.</p>
 */
public class PlayerShoulderCapability implements IPlayerShoulderCapability {
    private final LazyOptional<IPlayerShoulderCapability> optional = LazyOptional.of(() -> this);

    private CompoundTag animalSerialized = new CompoundTag();
    private boolean shouldered = false;
    @Nullable
    private ResourceLocation registryName = null;

    public PlayerShoulderCapability() {
    }

    @Override
    public CompoundTag getAnimalSerialized() {
        return animalSerialized;
    }

    @Override
    public boolean isShouldered() {
        return shouldered;
    }

    @Override
    @Nullable
    public ResourceLocation getEntityName() {
        return registryName;
    }

    @Override
    @Nullable
    public EntityType<?> getEntityType(ResourceLocation registryName) {
        if (registryName == null) {
            return null;
        }
        return BuiltInRegistries.ENTITY_TYPE.getOptional(registryName).orElse(null);
    }

    @Override
    @Nullable
    public EntityType<?> getEntityType() {
        return getEntityType(getEntityName());
    }

    @Override
    public void drop() {
        this.animalSerialized = new CompoundTag();
        this.shouldered = false;
        this.registryName = null;
    }

    @Override
    public void shoulder(Entity entity) {
        this.animalSerialized = new CompoundTag();
        entity.save(this.animalSerialized);
        this.shouldered = true;
        this.registryName = EntityType.getKey(entity.getType());
    }

    @Override
    public CompoundTag generateShoulderNBT() {
        CompoundTag result = new CompoundTag();
        result.putBoolean("Silent", true);
        result.putString("id", registryName == null ? "minecraft:pig" : registryName.toString());
        return result;
    }

    @NotNull
    @Override
    public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return Capabilities.PLAYER_SHOULDER.orEmpty(cap, optional);
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider registries) {
        CompoundTag result = new CompoundTag();
        result.put("animalSerialized", animalSerialized);
        result.putBoolean("shouldered", shouldered);
        result.putString("registryName", registryName == null ? "" : registryName.toString());
        return result;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider registries, CompoundTag incoming) {
        if (incoming.contains("animalSerialized")) {
            this.animalSerialized = incoming.getCompound("animalSerialized");
        }
        if (incoming.contains("shouldered")) {
            this.shouldered = incoming.getBoolean("shouldered");
        }
        if (incoming.contains("registryName")) {
            String name = incoming.getString("registryName");
            this.registryName = name.isEmpty() ? null : ResourceLocation.tryParse(name);
        }
    }
}
