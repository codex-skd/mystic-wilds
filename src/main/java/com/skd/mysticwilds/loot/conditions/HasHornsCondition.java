package com.skd.mysticwilds.loot.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.mysticwilds.entity.DeerEntity;
import com.skd.mysticwilds.init.ModLoot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

/** Port of the original {@code HasHornsCondition}. */
public record HasHornsCondition(boolean inverse) implements LootItemCondition {
    public static final MapCodec<HasHornsCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.BOOL.optionalFieldOf("inverse", false).forGetter(HasHornsCondition::inverse)
    ).apply(instance, HasHornsCondition::new));

    @Override
    public LootItemConditionType getType() {
        return ModLoot.HAS_HORNS.get();
    }

    @Override
    public boolean test(LootContext context) {
        Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        boolean flag = entity instanceof DeerEntity deer && deer.getEntityData().get(DeerEntity.HAS_HORNS);
        return flag != inverse;
    }
}
