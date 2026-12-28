package com.skd.mysticwilds.loot.modifiers;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.mysticwilds.init.ModModifiers;
import com.skd.mysticwilds.loot.Serendipity;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;

import java.util.Map;
import java.util.Set;

/**
 * Approximates the original MixinApplyBonusCount for block drops without a mixin (F3 step f).
 * Scoped to mod block loot tables that contain minecraft:apply_bonus. See docs/f3f_notes.md.
 *
 * @deprecated Superseded by {@code com.skd.mysticwilds.mixin.ApplyBonusCountMixin}, which applies
 * the serendipity fortune bonus for every loot table (vanilla and modded). The entry
 * {@code mystic_wilds:serendipity_block_drops} has been removed from
 * {@code data/forge/loot_modifiers/global_loot_modifiers.json}, so this class is no longer active;
 * the class, its codec registration and its JSON file are kept unused to avoid deleting files.
 */
public class SerendipityBlockDropsModifier extends LootModifier {
    public static final MapCodec<SerendipityBlockDropsModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).apply(instance, SerendipityBlockDropsModifier::new));

    private enum Formula {
        ORE_DROPS, BINOMIAL
    }

    private record Target(Item drop, Formula formula, int baseCount, int extra, float probability) {
        static Target ore(Item drop) {
            return new Target(drop, Formula.ORE_DROPS, 1, 0, 0f);
        }

        static Target binomial(Item drop, int baseCount, int extra, float probability) {
            return new Target(drop, Formula.BINOMIAL, baseCount, extra, probability);
        }
    }

    private static final Map<ResourceLocation, Target> TARGETS = Map.ofEntries(
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "sapphire_ore"),
                    Target.ore(item("mystic_wilds:sapphire"))),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "deepslate_sapphire_ore"),
                    Target.ore(item("mystic_wilds:sapphire"))),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "tin_ore"),
                    Target.ore(item("mystic_wilds:raw_tin"))),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "deepslate_tin_ore"),
                    Target.ore(item("mystic_wilds:raw_tin"))),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "lead_ore"),
                    Target.ore(item("mystic_wilds:raw_lead"))),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "deepslate_lead_ore"),
                    Target.ore(item("mystic_wilds:raw_lead"))),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "silver_ore"),
                    Target.ore(item("mystic_wilds:raw_silver"))),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "deepslate_silver_ore"),
                    Target.ore(item("mystic_wilds:raw_silver"))),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "granite_quartz_ore"),
                    Target.ore(Items.QUARTZ)),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "aubergine_crop"),
                    Target.binomial(item("mystic_wilds:aubergine_seeds"), 1, 3, 0.5714286f)),
            Map.entry(ResourceLocation.fromNamespaceAndPath("mystic_wilds", "gall_apple_crop"),
                    Target.binomial(item("mystic_wilds:gall_apple"), 1, 3, 0.5714286f))
    );

    private static final Set<ResourceLocation> ORE_TABLES = Set.of(
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "sapphire_ore"),
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "deepslate_sapphire_ore"),
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "tin_ore"),
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "deepslate_tin_ore"),
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "lead_ore"),
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "deepslate_lead_ore"),
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "silver_ore"),
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "deepslate_silver_ore"),
            ResourceLocation.fromNamespaceAndPath("mystic_wilds", "granite_quartz_ore")
    );

    protected SerendipityBlockDropsModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        ResourceLocation tableId = context.getQueriedLootTableId();
        Target target = TARGETS.get(tableId);
        if (target == null) {
            return generatedLoot;
        }

        Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        if (!(entity instanceof Player player)) {
            return generatedLoot;
        }
        double serendipity = player.getAttributeValue(ModModifiers.SERENDIPITY.getHolder().orElseThrow());
        if (serendipity <= 0.0D) {
            return generatedLoot;
        }
        int extraLevels = Serendipity.calculateAdditional(serendipity);
        if (extraLevels <= 0) {
            return generatedLoot;
        }

        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        if (hasSilkTouch(tool, context)) {
            return generatedLoot;
        }

        if (!containsItem(generatedLoot, target.drop)) {
            return generatedLoot;
        }

        int fortune = getFortuneLevel(tool, context);
        int extraCount = computeExtra(target, fortune, fortune + extraLevels, context);
        if (extraCount <= 0) {
            return generatedLoot;
        }

        if (ORE_TABLES.contains(tableId)) {
            addToExisting(generatedLoot, target.drop, extraCount);
        } else {
            generatedLoot.add(new ItemStack(target.drop, extraCount));
        }
        return generatedLoot;
    }

    private static int computeExtra(Target target, int fortune, int boostedFortune, LootContext context) {
        return switch (target.formula) {
            case ORE_DROPS -> oreDrops(context, target.baseCount, boostedFortune)
                    - oreDrops(context, target.baseCount, fortune);
            case BINOMIAL -> binomial(context, target.baseCount, boostedFortune, target.extra, target.probability)
                    - binomial(context, target.baseCount, fortune, target.extra, target.probability);
        };
    }

    private static int oreDrops(LootContext context, int count, int level) {
        if (level <= 0) {
            return count;
        }
        int multiplier = context.getRandom().nextInt(level + 2) - 1;
        if (multiplier < 0) {
            multiplier = 0;
        }
        return count * (multiplier + 1);
    }

    private static int binomial(LootContext context, int count, int level, int extra, float probability) {
        int result = count;
        for (int i = 0; i < level + extra; i++) {
            if (context.getRandom().nextFloat() < probability) {
                result++;
            }
        }
        return result;
    }

    private static boolean containsItem(ObjectArrayList<ItemStack> stacks, Item item) {
        for (ItemStack stack : stacks) {
            if (stack.is(item)) {
                return true;
            }
        }
        return false;
    }

    private static void addToExisting(ObjectArrayList<
ItemStack> stacks, Item item, int amount) {
        for (ItemStack stack : stacks) {
            if (stack.is(item)) {
                stack.grow(amount);
                return;
            }
        }
        stacks.add(new ItemStack(item, amount));
    }

    private static boolean hasSilkTouch(ItemStack tool, LootContext context) {
        if (tool == null || tool.isEmpty()) {
            return false;
        }
        HolderLookup.RegistryLookup<Enchantment> lookup =
                context.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        Holder<Enchantment> silkTouch = lookup.getOrThrow(Enchantments.SILK_TOUCH);
        return EnchantmentHelper.getItemEnchantmentLevel(silkTouch, tool) > 0;
    }

    private static int getFortuneLevel(ItemStack tool, LootContext context) {
        if (tool == null || tool.isEmpty()) {
            return 0;
        }
        HolderLookup.RegistryLookup<Enchantment> lookup =
                context.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        Holder<Enchantment> fortune = lookup.getOrThrow(Enchantments.FORTUNE);
        return EnchantmentHelper.getItemEnchantmentLevel(fortune, tool);
    }

    @SuppressWarnings("removal")
    private static Item item(String id) {
        Item value = net.minecraftforge.registries.ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(id));
        if (value == null) {
            throw new IllegalStateException("Unknown item for serendipity block drops: " + id);
        }
        return value;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
