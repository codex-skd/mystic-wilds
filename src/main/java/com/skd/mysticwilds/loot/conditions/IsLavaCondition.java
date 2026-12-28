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

/** Port of the original {@code IsLavaCondition}. */
public record IsLavaCondition(boolean inverse) implements LootItemCondition {
    public static final MapCodec<IsLavaCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.BOOL.optionalFieldOf("inverse", false).forGetter(IsLavaCondition::inverse)
    ).apply(instance, IsLavaCondition::new));

    @Override
    public LootItemConditionType getType() {
        return ModLoot.IS_LAVA.get();
    }

    @Override
    public boolean test(LootContext context) {
        Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        boolean flag = entity instanceof LavaCatEntity cat && cat.getIsLava();
        return flag != inverse;
    }
}
