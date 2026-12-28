package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.loot.conditions.BlockTagCondition;
import com.skd.mysticwilds.loot.conditions.HasHornsCondition;
import com.skd.mysticwilds.loot.conditions.IsEnderCondition;
import com.skd.mysticwilds.loot.conditions.IsLavaCondition;
import com.skd.mysticwilds.loot.conditions.IsMatureCondition;
import com.skd.mysticwilds.loot.conditions.IsObsidianCondition;
import com.skd.mysticwilds.loot.functions.RandomPotionFunction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Loot conditions and functions from the original {@code init/ModLoot} (F3 step c).
 *
 * <p>Unlike the original, the {@code is_obsidian} and {@code is_lava} ids are not swapped.</p>
 */
public final class ModLoot {
    private static final DeferredRegister<LootItemConditionType> CONDITIONS =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, MysticWilds.MODID);
    private static final DeferredRegister<LootItemFunctionType<?>> FUNCTIONS =
            DeferredRegister.create(Registries.LOOT_FUNCTION_TYPE, MysticWilds.MODID);

    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> HAS_HORNS =
            CONDITIONS.register("has_horns", () -> new LootItemConditionType(HasHornsCondition.CODEC));
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> IS_OBSIDIAN =
            CONDITIONS.register("is_obsidian", () -> new LootItemConditionType(IsObsidianCondition.CODEC));
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> IS_LAVA =
            CONDITIONS.register("is_lava", () -> new LootItemConditionType(IsLavaCondition.CODEC));
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> IS_MATURE =
            CONDITIONS.register("is_mature", () -> new LootItemConditionType(IsMatureCondition.CODEC));
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> IS_ENDER =
            CONDITIONS.register("is_ender", () -> new LootItemConditionType(IsEnderCondition.CODEC));
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> BLOCK_TAG =
            CONDITIONS.register("block_tag", () -> new LootItemConditionType(BlockTagCondition.CODEC));

    public static final DeferredHolder<LootItemFunctionType<?>, LootItemFunctionType<RandomPotionFunction>> RANDOM_POTION =
            FUNCTIONS.register("random_potion", () -> new LootItemFunctionType<>(RandomPotionFunction.CODEC));

    private ModLoot() {
    }

    public static void register(IEventBus modBus) {
        CONDITIONS.register(modBus);
        FUNCTIONS.register(modBus);
    }
}
