package com.skd.mysticwilds.loot.conditions;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.mysticwilds.init.ModLoot;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

/** Port of the original {@code BlockTagCondition}. */
public record BlockTagCondition(TagKey<Block> tag) implements LootItemCondition {
    public static final MapCodec<BlockTagCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("tag")
                    .xmap(id -> TagKey.create(Registries.BLOCK, id), TagKey::location)
                    .forGetter(BlockTagCondition::tag)
    ).apply(instance, BlockTagCondition::new));

    @Override
    public LootItemConditionType getType() {
        return ModLoot.BLOCK_TAG.get();
    }

    @Override
    public boolean test(LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        return state != null && state.is(tag);
    }
}
