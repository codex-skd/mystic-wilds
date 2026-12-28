package com.skd.mysticwilds.init;

import com.mojang.serialization.MapCodec;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.loot.modifiers.AddLootTableModifier;
import com.skd.mysticwilds.loot.modifiers.GrassDropModifier;
import com.skd.mysticwilds.loot.modifiers.SilkwormEggModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/** Global loot modifier serializers from the original {@code events/forge/global/LootModifiersHandler}. */
public final class ModLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MysticWilds.MODID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<? extends IGlobalLootModifier>> ADD_LOOT_TABLE =
            SERIALIZERS.register("add_loot_table", () -> AddLootTableModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<? extends IGlobalLootModifier>> AUBERGINE_SEED_DROPS =
            SERIALIZERS.register("aubergine_seed_drops", () -> GrassDropModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<? extends IGlobalLootModifier>> SILKWORM_EGG_DROPS =
            SERIALIZERS.register("silkworm_egg_drops", () -> SilkwormEggModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<? extends IGlobalLootModifier>> SERENDIPITY_BLOCK_DROPS =
            SERIALIZERS.register("serendipity_block_drops", () -> com.skd.mysticwilds.loot.modifiers.SerendipityBlockDropsModifier.CODEC);

    private ModLootModifiers() {
    }

    public static void register(IEventBus modBus) {
        SERIALIZERS.register(modBus);
    }
}
