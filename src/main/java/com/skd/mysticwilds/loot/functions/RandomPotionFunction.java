package com.skd.mysticwilds.loot.functions;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.mysticwilds.init.ModLoot;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Port of the original {@code RandomPotionFunction}: sets a random non-blacklisted potion. */
public class RandomPotionFunction extends LootItemConditionalFunction {
    public static final TagKey<Potion> RANDOM_BLACKLIST =
            TagKey.create(Registries.POTION, ResourceLocation.fromNamespaceAndPath("forge", "random_potion_blacklist"));

    public static final MapCodec<RandomPotionFunction> CODEC = RecordCodecBuilder.mapCodec(instance ->
            commonFields(instance).apply(instance, RandomPotionFunction::new));

    private RandomPotionFunction(List<LootItemCondition> conditions) {
        super(conditions);
    }

    @Override
    public LootItemFunctionType<? extends LootItemConditionalFunction> getType() {
        return ModLoot.RANDOM_POTION.get();
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        Registry<Potion> registry = context.getLevel().registryAccess().registryOrThrow(Registries.POTION);
        Set<Holder<Potion>> blacklisted = new HashSet<>();
        registry.getTag(RANDOM_BLACKLIST).map(HolderSet.Named::stream).ifPresent(stream -> stream.forEach(blacklisted::add));
        List<Holder<Potion>> potions = new ArrayList<>();
        registry.holders().forEach(holder -> {
            if (!blacklisted.contains(holder)) {
                potions.add(holder);
            }
        });
        if (potions.isEmpty()) {
            return stack;
        }
        Holder<Potion> potion = potions.get(context.getRandom().nextInt(potions.size()));
        stack.set(DataComponents.POTION_CONTENTS, new PotionContents(potion));
        return stack;
    }
}
