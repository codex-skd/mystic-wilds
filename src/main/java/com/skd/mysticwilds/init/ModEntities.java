package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.entity.BeetleEntity;
import com.skd.mysticwilds.entity.ClamEntity;
import com.skd.mysticwilds.entity.DeerEntity;
import com.skd.mysticwilds.entity.DuckEntity;
import com.skd.mysticwilds.entity.EnderminiEntity;
import com.skd.mysticwilds.entity.FennecEntity;
import com.skd.mysticwilds.entity.FrogEntity;
import com.skd.mysticwilds.entity.HellSproutEntity;
import com.skd.mysticwilds.entity.LavaCatEntity;
import com.skd.mysticwilds.entity.OwlEntity;
import com.skd.mysticwilds.entity.SilkwormEntity;
import com.skd.mysticwilds.entity.SproutEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Entity type registry (F2 step 6a). Names, categories, sizes and tracking ranges match the
 * original {@code init/ModEntities}. Loot tables, biome spawn rules and renderers are not part of
 * this step.
 */
public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MysticWilds.MODID);

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> entity(String name, EntityType.EntityFactory<T> factory,
                                                                          MobCategory category, float width, float height,
                                                                          int trackingRange, int updateInterval,
                                                                          float eyeHeight, boolean fireImmune) {
        EntityType.Builder<T> builder = EntityType.Builder.of(factory, category)
                .sized(width, height)
                .clientTrackingRange(trackingRange)
                .updateInterval(updateInterval)
                .setShouldReceiveVelocityUpdates(true);
        if (eyeHeight > 0.0F) {
            builder.eyeHeight(eyeHeight);
        }
        if (fireImmune) {
            builder.fireImmune();
        }
        return ENTITY_TYPES.register(name, () -> builder.build(MysticWilds.MODID + ":" + name));
    }

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> entity(String name, EntityType.EntityFactory<T> factory,
                                                                          MobCategory category, float width, float height,
                                                                          int trackingRange) {
        return entity(name, factory, category, width, height, trackingRange, 3, 0.0F, false);
    }

    public static final DeferredHolder<EntityType<?>, EntityType<BeetleEntity>> BEETLE =
            entity("beetle", BeetleEntity::new, MobCategory.CREATURE, 0.75F, 0.75F, 16);
    public static final DeferredHolder<EntityType<?>, EntityType<DeerEntity>> DEER =
            entity("deer", DeerEntity::new, MobCategory.CREATURE, 1.0F, 1.0F, 16, 1.3F);
    public static final DeferredHolder<EntityType<?>, EntityType<FrogEntity>> FROG =
            entity("frog", FrogEntity::new, MobCategory.AMBIENT, 0.5F, 0.5F, 16);
    public static final DeferredHolder<EntityType<?>, EntityType<FennecEntity>> FENNEC =
            entity("fennec", FennecEntity::new, MobCategory.CREATURE, 0.75F, 0.75F, 16);
    public static final DeferredHolder<EntityType<?>, EntityType<HellSproutEntity>> HELL_SPROUT =
            entity("hell_sprout", HellSproutEntity::new, MobCategory.CREATURE, 0.5F, 1.0F, 16, 1.3F, true);
    public static final DeferredHolder<EntityType<?>, EntityType<SproutEntity>> TAN_SPROUT =
            entity("tan_sprout", SproutEntity::new, MobCategory.CREATURE, 0.5F, 1.0F, 16, 1.3F);
    public static final DeferredHolder<EntityType<?>, EntityType<SproutEntity>> GREEN_SPROUT =
            entity("green_sprout", SproutEntity::new, MobCategory.CREATURE, 0.5F, 1.0F, 16, 1.3F);
    public static final DeferredHolder<EntityType<?>, EntityType<SproutEntity>> RED_SPROUT =
            entity("red_sprout", SproutEntity::new, MobCategory.CREATURE, 0.5F, 1.0F, 16, 1.3F);
    public static final DeferredHolder<EntityType<?>, EntityType<SproutEntity>> PURPLE_SPROUT =
            entity("purple_sprout", SproutEntity::new, MobCategory.CREATURE, 0.5F, 1.0F, 16, 1.3F);
    public static final DeferredHolder<EntityType<?>, EntityType<EnderminiEntity>> ENDERMINI =
            entity("endermini", EnderminiEntity::new, MobCategory.MONSTER, 0.3F, 1.45F, 32, 1.0F);
    public static final DeferredHolder<EntityType<?>, EntityType<LavaCatEntity>> LAVA_CAT =
            entity("lava_cat", LavaCatEntity::new, MobCategory.CREATURE, 0.75F, 0.875F, 34);
    public static final DeferredHolder<EntityType<?>, EntityType<OwlEntity>> OWL =
            entity("owl", OwlEntity::new, MobCategory.CREATURE, 0.5F, 0.9F, 16, 0.54F);
    public static final DeferredHolder<EntityType<?>, EntityType<SilkwormEntity>> SILKWORM =
            entity("silkworm", SilkwormEntity::new, MobCategory.CREATURE, 0.8F, 0.6F, 5, 0.1F);
    public static final DeferredHolder<EntityType<?>, EntityType<DuckEntity>> DUCK =
            entity("duck", DuckEntity::new, MobCategory.CREATURE, 0.5F, 0.9F, 16);
    public static final DeferredHolder<EntityType<?>, EntityType<ClamEntity>> CLAM =
            entity("clam", ClamEntity::new, MobCategory.WATER_CREATURE, 0.75F, 0.75F, 16, 0.3F);

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> entity(String name, EntityType.EntityFactory<T> factory,
                                                                          MobCategory category, float width, float height,
                                                                          int trackingRange, float eyeHeight) {
        return entity(name, factory, category, width, height, trackingRange, 3, eyeHeight, false);
    }

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> entity(String name, EntityType.EntityFactory<T> factory,
                                                                          MobCategory category, float width, float height,
                                                                          int trackingRange, float eyeHeight, boolean fireImmune) {
        return entity(name, factory, category, width, height, trackingRange, 3, eyeHeight, fireImmune);
    }

    private ModEntities() {
    }

    public static void register(IEventBus modBus) {
        ENTITY_TYPES.register(modBus);
        modBus.addListener(ModEntities::registerAttributes);
        modBus.addListener(ModEntities::registerSpawnPlacements);
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(BEETLE.get(), BeetleEntity.attributes().build());
        event.put(DEER.get(), DeerEntity.attributes().build());
        event.put(FROG.get(), FrogEntity.attributes().build());
        event.put(FENNEC.get(), FennecEntity.attributes().build());
        event.put(GREEN_SPROUT.get(), SproutEntity.attributes().build());
        event.put(TAN_SPROUT.get(), SproutEntity.attributes().build());
        event.put(RED_SPROUT.get(), SproutEntity.attributes().build());
        event.put(PURPLE_SPROUT.get(), SproutEntity.attributes().build());
        event.put(ENDERMINI.get(), EnderminiEntity.attributes().build());
        event.put(LAVA_CAT.get(), LavaCatEntity.attributes().build());
        event.put(OWL.get(), OwlEntity.attributes().build());
        event.put(SILKWORM.get(), SilkwormEntity.attributes().build());
        event.put(HELL_SPROUT.get(), HellSproutEntity.attributes().build());
        event.put(DUCK.get(), DuckEntity.attributes().build());
        event.put(CLAM.get(), ClamEntity.attributes().build());
    }

    private static <T extends Entity> void placement(RegisterSpawnPlacementsEvent event, EntityType<T> type,
                                                     SpawnPlacementType placementType, Heightmap.Types heightmap,
                                                     SpawnPlacements.SpawnPredicate<T> predicate) {
        event.register(type, placementType, heightmap, predicate, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    private static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        placement(event, DEER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, FROG.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, GREEN_SPROUT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, TAN_SPROUT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, RED_SPROUT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, PURPLE_SPROUT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, FENNEC.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, BEETLE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, OWL.get(), SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING, OwlEntity::placement);
        placement(event, LAVA_CAT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, LavaCatEntity::placement);
        placement(event, HELL_SPROUT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, LavaCatEntity::placement);
        placement(event, ENDERMINI.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, EnderminiEntity::checkMonsterSpawnRules);
        placement(event, DUCK.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        placement(event, CLAM.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ClamEntity::checkClamSpawnRules);
    }
}
