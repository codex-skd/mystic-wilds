package com.skd.mysticwilds.loot.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.mysticwilds.entity.LavaCatEntity;
import com.skd.mysticwilds.init.ModLoot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

/**
 * Port of the original {@code IsObsidianCondition}: a lava cat that is not currently in lava.
 *
 * <p>The original registered this condition with the id {@code is_lava} by mistake (and vice
 * versa); the data files and the port use the correct ids: {@code is_obsidian} here.</p>
 */
public record IsObsidianCondition(boolean inverse) implements LootItemCondition {
    public static final MapCodec<IsObsidianCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.BOOL.optionalFieldOf("inverse", false).forGetter(IsObsidianCondition::inverse)
    ).apply(instance, IsObsidianCondition::new));

    @Override
    public LootItemConditionType getType() {
        return ModLoot.IS_OBSIDIAN.get();
    }

    @Override
    public boolean test(LootContext context) {
        Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        boolean flag = entity instanceof LavaCatEntity cat && !cat.getIsLava();
        return flag != inverse;
    }
}
