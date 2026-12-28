package com.skd.mysticwilds.loot.modifiers;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.config.ConfigManager;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

/**
 * Port of the original {@code SilkwormEggModifier}: leaf blocks have a chance to drop a silkworm
 * egg when broken without shears.
 *
 * <p>The modifier looks up {@code silkworm_egg} at runtime so it remains safe if the item is absent.</p>
 */
@SuppressWarnings("removal")
public class SilkwormEggModifier extends LootModifier {
    public static final MapCodec<SilkwormEggModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).apply(instance, SilkwormEggModifier::new));

    private static final ResourceLocation SILKWORM_EGG_ID =
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "silkworm_egg");

    protected SilkwormEggModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (!ConfigManager.SILKWORM_CONFIG.getLeafDropsEnabled()) {
            return generatedLoot;
        }
        if (context.getLevel().random.nextInt(Math.max(1, ConfigManager.SILKWORM_CONFIG.getLeafDropChance())) != 0) {
            return generatedLoot;
        }
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        if (tool == null || !tool.is(Tags.Items.TOOLS_SHEAR)) {
            Item egg = BuiltInRegistries.ITEM.get(SILKWORM_EGG_ID);
            if (egg != Items.AIR) {
                generatedLoot.add(new ItemStack(egg));
            }
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
