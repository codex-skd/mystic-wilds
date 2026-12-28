package com.skd.mysticwilds.init;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

import java.util.function.Supplier;

/**
 * Tool tiers ported from the original {@code ModMaterials}. The original numeric values are kept:
 * uses, mining speed, attack damage bonus, harvest level and enchantment value.
 * <p>
 * The old numeric harvest level has no equivalent in 1.21.1, so it is mapped to the vanilla
 * {@code INCORRECT_FOR_*_TOOL} block tag of the same tier. Repair ingredients are resolved lazily
 * so this class can be loaded before the item registry is filled.
 */
public final class ModMaterials {
    public static final String SAPPHIRE_NAME = "sapphire";
    public static final String COPPER_NAME = "copper";
    public static final String LEAD_NAME = "lead";
    public static final String ORICHALCUM_NAME = "orichalcum";
    public static final String SILVER_NAME = "silver";
    public static final String TIN_NAME = "tin";
    public static final String CACTUS_NAME = "cactus";

    // Original itemMaterial(maxUses, efficiency, attackDamage, harvestLevel, enchantability, repair).
    public static final Tier SAPPHIRE = new MaterialTier(960, 8.0F, 3.0F,
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 14, () -> Ingredient.of(ModItems.SAPPHIRE.get()));
    public static final Tier COPPER = new MaterialTier(200, 4.0F, 2.0F,
            BlockTags.INCORRECT_FOR_IRON_TOOL, 7, () -> Ingredient.of(Tags.Items.INGOTS_COPPER));
    public static final Tier LEAD = new MaterialTier(650, 4.0F, 2.5F,
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 5, () -> Ingredient.of(ModItems.LEAD_INGOT.get()));
    public static final Tier ORICHALCUM = new MaterialTier(75, 6.0F, 2.5F,
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 22, () -> Ingredient.of(ModItems.ORICHALCUM_INGOT.get()));
    public static final Tier SILVER = new MaterialTier(175, 6.0F, 2.5F,
            BlockTags.INCORRECT_FOR_IRON_TOOL, 22, () -> Ingredient.of(ModItems.SILVER_INGOT.get()));
    public static final Tier TIN = new MaterialTier(165, 6.5F, 2.0F,
            BlockTags.INCORRECT_FOR_IRON_TOOL, 7, () -> Ingredient.of(ModItems.TIN_INGOT.get()));
    public static final Tier CACTUS = new MaterialTier(76, 4.0F, 1.5F,
            BlockTags.INCORRECT_FOR_STONE_TOOL, 3, () -> Ingredient.of(Blocks.CACTUS));

    private ModMaterials() {
    }

    private record MaterialTier(int uses, float speed, float attackDamageBonus,
                                TagKey<Block> incorrectBlocksForDrops, int enchantmentValue,
                                Supplier<Ingredient> repair) implements Tier {
        @Override
        public int getUses() {
            return uses;
        }

        @Override
        public float getSpeed() {
            return speed;
        }

        @Override
        public float getAttackDamageBonus() {
            return attackDamageBonus;
        }

        @Override
        public TagKey<Block> getIncorrectBlocksForDrops() {
            return incorrectBlocksForDrops;
        }

        @Override
        public int getEnchantmentValue() {
            return enchantmentValue;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return repair.get();
        }
    }
}
