package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.item.AntlerHatItem;
import com.skd.mysticwilds.item.BeetleArmorItem;
import com.skd.mysticwilds.item.BowlFoodItem;
import com.skd.mysticwilds.item.ClamBucketItem;
import com.skd.mysticwilds.item.EffectItem;
import com.skd.mysticwilds.item.FastFoodItem;
import com.skd.mysticwilds.item.GuideItem;
import com.skd.mysticwilds.item.KnifeItem;
import com.skd.mysticwilds.item.MetalArmorItem;
import com.skd.mysticwilds.item.NautilusHornBase;
import com.skd.mysticwilds.item.PearleporterItem;
import com.skd.mysticwilds.item.SilkwormEggItem;
import com.skd.mysticwilds.item.SmitingAxeItem;
import com.skd.mysticwilds.item.SmitingHoeItem;
import com.skd.mysticwilds.item.SmitingKnifeItem;
import com.skd.mysticwilds.item.SmitingPickaxeItem;
import com.skd.mysticwilds.item.SmitingShovelItem;
import com.skd.mysticwilds.item.SmitingSwordItem;
import com.skd.mysticwilds.item.TooltipDrinkItem;
import com.skd.mysticwilds.item.UnripePearlItem;
import com.skd.mysticwilds.item.WaspAttractantItem;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Item registry. F2 step 3a registers the block items for the blocks that had an item in the
 * original mod, F2 step 3c adds the plain material/crafting items, and F2 step 4 adds the
 * food/drink items (plain food, fast food, bowl food, effect food and tooltip drinks).
 */
@SuppressWarnings("unused")
public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, MysticWilds.MODID);

    private static DeferredHolder<Item,  Item> blockItem(String name, DeferredHolder<net.minecraft.world.level.block.Block, ? extends net.minecraft.world.level.block.Block> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private static DeferredHolder<Item, Item> simple(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private static DeferredHolder<Item, Item> food(String name, FoodProperties food) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().food(food)));
    }

    private static DeferredHolder<Item, Item> fastFood(String name, FoodProperties food) {
        return ITEMS.register(name, () -> new FastFoodItem(new Item.Properties().food(food)));
    }

    private static DeferredHolder<Item, Item> bowlFood(String name, FoodProperties food) {
        return ITEMS.register(name,
                () -> new BowlFoodItem(new Item.Properties().food(food).craftRemainder(Items.BOWL)));
    }

    private static DeferredHolder<Item, Item> drink(String name, java.util.function.Supplier<FoodProperties> food, String tooltipKey) {
        return ITEMS.register(name,
                () -> new TooltipDrinkItem(new Item.Properties().food(food.get()).craftRemainder(Items.GLASS_BOTTLE), tooltipKey));
    }

    private static DeferredHolder<Item, Item> sword(String name, Tier tier, int damage, float speed) {
        return ITEMS.register(name,
                () -> new SwordItem(tier, new Item.Properties().attributes(SwordItem.createAttributes(tier, damage, speed))));
    }

    private static DeferredHolder<Item, Item> axe(String name, Tier tier, float damage, float speed) {
        return ITEMS.register(name,
                () -> new AxeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, damage, speed))));
    }

    private static DeferredHolder<Item, Item> hoe(String name, Tier tier, float damage, float speed) {
        return ITEMS.register(name,
                () -> new HoeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, damage, speed))));
    }

    private static DeferredHolder<Item, Item> pickaxe(String name, Tier tier, float damage, float speed) {
        return ITEMS.register(name,
                () -> new PickaxeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, damage, speed))));
    }

    private static DeferredHolder<Item, Item> shovel(String name, Tier tier, float damage, float speed) {
        return ITEMS.register(name,
                () -> new ShovelItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, damage, speed))));
    }

    private static DeferredHolder<Item, Item> knife(String name, Tier tier, float damage, float speed) {
        return ITEMS.register(name,
                () -> new KnifeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, damage, speed))));
    }

    private static DeferredHolder<Item, Item> armor(String name, Holder<ArmorMaterial> material, ArmorItem.Type type, int durabilityMultiplier) {
        return ITEMS.register(name,
                () -> new ArmorItem(material, type, new Item.Properties().durability(type.getDurability(durabilityMultiplier))));
    }

    private static DeferredHolder<Item, Item> metalArmor(String name, ArmorMaterial material, ArmorItem.Type type,
                                                   int durabilityMultiplier, MetalArmorItem.Metal metal) {
        return ITEMS.register(name,
                () -> new MetalArmorItem(Holder.direct(material), type,
                        new Item.Properties().durability(type.getDurability(durabilityMultiplier)), metal));
    }

    private static DeferredHolder<Item, Item> spawnEgg(String name,
                                                 java.util.function.Supplier<? extends EntityType<? extends Mob>> type,
                                                 int backgroundColor, int highlightColor) {
        return ITEMS.register(name, () -> new DeferredSpawnEggItem(type, backgroundColor, highlightColor, new Item.Properties()));
    }

    // Ores (registration order mirrors ModBlocks / the original).
    public static final DeferredHolder<Item, Item> GRANITE_QUARTZ_ORE = blockItem("granite_quartz_ore", ModBlocks.GRANITE_QUARTZ_ORE);
    public static final DeferredHolder<Item, Item> TIN_ORE = blockItem("tin_ore", ModBlocks.TIN_ORE);
    public static final DeferredHolder<Item, Item> DEEPSLATE_TIN_ORE = blockItem("deepslate_tin_ore", ModBlocks.DEEPSLATE_TIN_ORE);
    public static final DeferredHolder<Item, Item> LEAD_ORE = blockItem("lead_ore", ModBlocks.LEAD_ORE);
    public static final DeferredHolder<Item, Item> DEEPSLATE_LEAD_ORE = blockItem("deepslate_lead_ore", ModBlocks.DEEPSLATE_LEAD_ORE);
    public static final DeferredHolder<Item, Item> SILVER_ORE = blockItem("silver_ore", ModBlocks.SILVER_ORE);
    public static final DeferredHolder<Item, Item> DEEPSLATE_SILVER_ORE = blockItem("deepslate_silver_ore", ModBlocks.DEEPSLATE_SILVER_ORE);
    public static final DeferredHolder<Item, Item> SAPPHIRE_ORE = blockItem("sapphire_ore", ModBlocks.SAPPHIRE_ORE);
    public static final DeferredHolder<Item, Item> DEEPSLATE_SAPPHIRE_ORE = blockItem("deepslate_sapphire_ore", ModBlocks.DEEPSLATE_SAPPHIRE_ORE);

    // Raw storage blocks.
    public static final DeferredHolder<Item, Item> RAW_TIN_BLOCK = blockItem("raw_tin_block", ModBlocks.RAW_TIN_BLOCK);
    public static final DeferredHolder<Item, Item> RAW_LEAD_BLOCK = blockItem("raw_lead_block", ModBlocks.RAW_LEAD_BLOCK);
    public static final DeferredHolder<Item, Item> RAW_SILVER_BLOCK = blockItem("raw_silver_block", ModBlocks.RAW_SILVER_BLOCK);

    // Thatch and mushroom blocks.
    public static final DeferredHolder<Item, Item> THATCH = blockItem("thatch", ModBlocks.THATCH_BASE);
    public static final DeferredHolder<Item, Item> RED_MUSHROOM_FULL = blockItem("red_mushroom_full", ModBlocks.RED_MUSHROOM_FULL);
    public static final DeferredHolder<Item, Item> BROWN_MUSHROOM_FULL = blockItem("brown_mushroom_full", ModBlocks.BROWN_MUSHROOM_FULL);
    public static final DeferredHolder<Item, Item> STEM_MUSHROOM_FULL = blockItem("stem_mushroom_full", ModBlocks.STEM_MUSHROOM_FULL);
    public static final DeferredHolder<Item, Item> MUSHROOM_INSIDE = blockItem("mushroom_inside_block", ModBlocks.MUSHROOM_INSIDE_BASE);

    // Mud, terracotta and brick blocks.
    public static final DeferredHolder<Item, Item> WET_MUD_BLOCK = blockItem("wet_mud_block", ModBlocks.WET_MUD_BLOCK);
    public static final DeferredHolder<Item, Item> WET_MUD_BRICK = blockItem("wet_mud_brick", ModBlocks.WET_MUD_BRICK);
    public static final DeferredHolder<Item, Item> MUD_BLOCK = blockItem("mud_block", ModBlocks.MUD_BLOCK_BASE);
    public static final DeferredHolder<Item, Item> MUD_BRICK = blockItem("mud_brick", ModBlocks.MUD_BRICK_BASE);
    public static final DeferredHolder<Item, Item> TERRACOTTA_BRICK = blockItem("terracotta_brick", ModBlocks.TERRACOTTA_BRICK_BASE);
    public static final DeferredHolder<Item, Item> IRON_BRICK = blockItem("iron_brick", ModBlocks.IRON_BRICK_BASE);

    // Stone variants.
    public static final DeferredHolder<Item, Item> SOFT_STONE = blockItem("soft_stone", ModBlocks.SOFT_STONE_BASE);
    public static final DeferredHolder<Item, Item> BLACKENED_STONE = blockItem("blackened_stone", ModBlocks.BLACKENED_STONE_BASE);
    public static final DeferredHolder<Item, Item> SOFT_OBSIDIAN = blockItem("soft_obsidian", ModBlocks.SOFT_OBSIDIAN_BASE);

    // Charred wood.
    public static final DeferredHolder<Item, Item> CHARRED_WOOD = blockItem("charred_wood", ModBlocks.CHARRED_WOOD);
    public static final DeferredHolder<Item, Item> CHARRED_LOG = blockItem("charred_log", ModBlocks.CHARRED_LOG);
    public static final DeferredHolder<Item, Item> STRIPPED_CHARRED_WOOD = blockItem("stripped_charred_wood", ModBlocks.STRIPPED_CHARRED_WOOD);
    public static final DeferredHolder<Item, Item> STRIPPED_CHARRED_LOG = blockItem("stripped_charred_log", ModBlocks.STRIPPED_CHARRED_LOG);
    public static final DeferredHolder<Item, Item> CHARRED_PLANKS = blockItem("charred_planks", ModBlocks.CHARRED_PLANKS);

    // Metal / gem storage blocks.
    public static final DeferredHolder<Item, Item> SAPPHIRE_BLOCK = blockItem("sapphire_block", ModBlocks.SAPPHIRE_BLOCK);
    public static final DeferredHolder<Item, Item> LEAD_BLOCK = blockItem("lead_block", ModBlocks.LEAD_BLOCK);
    public static final DeferredHolder<Item, Item> ORICHALCUM_BLOCK = blockItem("orichalcum_block", ModBlocks.ORICHALCUM_BLOCK);
    public static final DeferredHolder<Item, Item> SILVER_BLOCK = blockItem("silver_block", ModBlocks.SILVER_BLOCK);
    public static final DeferredHolder<Item, Item> TIN_BLOCK = blockItem("tin_block", ModBlocks.TIN_BLOCK);
    public static final DeferredHolder<Item, Item> PEARL_BLOCK = blockItem("pearl_block", ModBlocks.PEARL_BLOCK);
    public static final DeferredHolder<Item, Item> CARAPACE_BLOCK = blockItem("carapace_block", ModBlocks.CARAPACE_BLOCK);

    // Bones.
    public static final DeferredHolder<Item, Item> BONE_PILE_1 = blockItem("bone_pile_1", ModBlocks.BONE_PILE_1);
    public static final DeferredHolder<Item, Item> BONE_PILE_2 = blockItem("bone_pile_2", ModBlocks.BONE_PILE_2);
    public static final DeferredHolder<Item, Item> BONE_PILE_3 = blockItem("bone_pile_3", ModBlocks.BONE_PILE_3);
    public static final DeferredHolder<Item, Item> BONE_PILE_4 = blockItem("bone_pile_4", ModBlocks.BONE_PILE_4);
    public static final DeferredHolder<Item, Item> SKELETON_BOTTOM_1 = blockItem("skeleton_bottom_1", ModBlocks.SKELETON_BOTTOM_1);
    public static final DeferredHolder<Item, Item> SKELETON_BOTTOM_2 = blockItem("skeleton_bottom_2", ModBlocks.SKELETON_BOTTOM_2);
    public static final DeferredHolder<Item, Item> SKELETON_BOTTOM_3 = blockItem("skeleton_bottom_3", ModBlocks.SKELETON_BOTTOM_3);
    public static final DeferredHolder<Item, Item> SKELETON_TOP_1 = blockItem("skeleton_top_1", ModBlocks.SKELETON_TOP_1);
    public static final DeferredHolder<Item, Item> SKELETON_TOP_2 = blockItem("skeleton_top_2", ModBlocks.SKELETON_TOP_2);
    public static final DeferredHolder<Item, Item> SKELETON_TOP_3 = blockItem("skeleton_top_3", ModBlocks.SKELETON_TOP_3);
    public static final DeferredHolder<Item, Item> SKELETON_TOP_4 = blockItem("skeleton_top_4", ModBlocks.SKELETON_TOP_4);

    // Flowers.
    public static final DeferredHolder<Item, Item> STONEPETAL = blockItem("stonepetal", ModBlocks.STONEPETAL);

    // Family blocks (F2 step 3b): one block item per shape, grouped by family in the creative tab.
    static {
        for (BlockFamily family : ModBlocks.FAMILIES) {
            for (BlockFamily.Shape shape : BlockFamily.Shape.values()) {
                family.optional(shape).ifPresent(block -> ITEMS.register(
                        family.name() + "_" + shape.suffix(),
                        () -> new BlockItem(block.get(), new Item.Properties())));
            }
        }
    }

    // ---------------------------------------------------------------------------------------------
    // Standalone material / crafting items (F2 step 3c). Registered after the block items so the
    // creative tab lists all blocks first and these plain items afterwards.
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Item, Item> CARAPACE = simple("carapace");
    public static final DeferredHolder<Item, Item> PELT = simple("pelt");
    public static final DeferredHolder<Item, Item> ANTLERS = simple("antlers");
    public static final DeferredHolder<Item, Item> SILK_COCOON = simple("silk_cocoon");
    public static final DeferredHolder<Item, Item> SILK_THREAD = simple("silk_thread");
    public static final DeferredHolder<Item, Item> ASSORTED_SEEDS = simple("assorted_seeds");
    public static final DeferredHolder<Item, Item> INK_BOTTLE = ITEMS.register("ink_bottle",
            () -> new Item(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE)));
    public static final DeferredHolder<Item, Item> TANNIN_VIAL = ITEMS.register("tannin_vial",
            () -> new Item(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE)));
    public static final DeferredHolder<Item, Item> SPINDLE = ITEMS.register("spindle",
            () -> new Item(new Item.Properties().durability(64)));
    public static final DeferredHolder<Item, ItemNameBlockItem> AUBERGINE_SEEDS = ITEMS.register("aubergine_seeds",
            () -> new ItemNameBlockItem(ModBlocks.AUBERGINE_CROP.get(), new Item.Properties()));

    // Raw materials.
    public static final DeferredHolder<Item, Item> RAW_TIN = simple("raw_tin");
    public static final DeferredHolder<Item, Item> RAW_LEAD = simple("raw_lead");
    public static final DeferredHolder<Item, Item> RAW_SILVER = simple("raw_silver");
    public static final DeferredHolder<Item, Item> ORICHALCUM_BLEND = simple("orichalcum_blend");

    // Gems and ingots.
    public static final DeferredHolder<Item, Item> SAPPHIRE = simple("sapphire");
    public static final DeferredHolder<Item, Item> LUSTROUS_PEARL = simple("lustrous_pearl");
    public static final DeferredHolder<Item, Item> TIN_INGOT = simple("tin_ingot");
    public static final DeferredHolder<Item, Item> LEAD_INGOT = simple("lead_ingot");
    public static final DeferredHolder<Item, Item> SILVER_INGOT = simple("silver_ingot");
    public static final DeferredHolder<Item, Item> ORICHALCUM_INGOT = simple("orichalcum_ingot");

    // Nuggets.
    public static final DeferredHolder<Item, Item> COPPER_NUGGET = simple("copper_nugget");
    public static final DeferredHolder<Item, Item> TIN_NUGGET = simple("tin_nugget");
    public static final DeferredHolder<Item, Item> LEAD_NUGGET = simple("lead_nugget");
    public static final DeferredHolder<Item, Item> SILVER_NUGGET = simple("silver_nugget");
    public static final DeferredHolder<Item, Item> ORICHALCUM_NUGGET = simple("orichalcum_nugget");

    // Dusts.
    public static final DeferredHolder<Item, Item> COPPER_DUST = simple("copper_dust");
    public static final DeferredHolder<Item, Item> TIN_DUST = simple("tin_dust");
    public static final DeferredHolder<Item, Item> IRON_DUST = simple("iron_dust");
    public static final DeferredHolder<Item, Item> LEAD_DUST = simple("lead_dust");
    public static final DeferredHolder<Item, Item> SILVER_DUST = simple("silver_dust");
    public static final DeferredHolder<Item, Item> GOLD_DUST = simple("gold_dust");
    public static final DeferredHolder<Item, Item> ORICHALCUM_DUST = simple("orichalcum_dust");

    // ---------------------------------------------------------------------------------------------
    // Food and drink (F2 step 4). Registered after the materials so the creative tab keeps the
    // block, material and food groups in that order.
    // ---------------------------------------------------------------------------------------------

    // Plain food.
    public static final DeferredHolder<Item, Item> VENISON = food("venison", ModFoods.VENISON);
    public static final DeferredHolder<Item, Item> COOKED_VENISON = food("cooked_venison", ModFoods.COOKED_VENISON);
    public static final DeferredHolder<Item, Item> RAW_SQUID = food("raw_squid", ModFoods.RAW_SQUID);
    public static final DeferredHolder<Item, Item> COOKED_SQUID = food("cooked_squid", ModFoods.COOKED_SQUID);
    public static final DeferredHolder<Item, Item> FISH_AND_CHIPS = food("fish_and_chips", ModFoods.FISH_AND_CHIPS);
    public static final DeferredHolder<Item, Item> COOKED_BEETROOT = food("cooked_beetroot", ModFoods.COOKED_BEETROOT);
    public static final DeferredHolder<Item, Item> COOKED_CARROT = food("cooked_carrot", ModFoods.COOKED_CARROT);
    public static final DeferredHolder<Item, Item> AUBERGINE = food("aubergine", ModFoods.AUBERGINE);
    public static final DeferredHolder<Item, Item> COOKED_AUBERGINE = food("cooked_aubergine", ModFoods.COOKED_AUBERGINE);
    public static final DeferredHolder<Item, Item> STUFFED_AUBERGINE = food("stuffed_aubergine", ModFoods.STUFFED_AUBERGINE);

    // Fast food.
    public static final DeferredHolder<Item, Item> COOKED_SEEDS = fastFood("cooked_seeds", ModFoods.COOKED_SEEDS);
    public static final DeferredHolder<Item, Item> SLICED_CARROT = fastFood("sliced_carrot", ModFoods.SLICED_CARROT);

    // Effect food.
    public static final DeferredHolder<Item, Item> EPIC_SQUID = ITEMS.register("epic_squid",
            () -> new EffectItem(new Item.Properties().food(ModFoods.EPIC_SQUID).rarity(Rarity.EPIC)));

    // Bowl food (salads).
    public static final DeferredHolder<Item, Item> AUBERGINE_SALAD = bowlFood("aubergine_salad", ModFoods.AUBERGINE_SALAD);
    public static final DeferredHolder<Item, Item> BEETROOT_SALAD = bowlFood("beetroot_salad", ModFoods.BEETROOT_SALAD);
    public static final DeferredHolder<Item, Item> CACTUS_DANDELION_SALAD =
            bowlFood("cactus_dandelion_salad", ModFoods.CACTUS_DANDELION_SALAD);
    public static final DeferredHolder<Item, Item> DANDELION_CORNFLOWER_SALAD =
            bowlFood("dandelion_cornflower_salad", ModFoods.DANDELION_CORNFLOWER_SALAD);
    public static final DeferredHolder<Item, Item> STEWED_EGGPLANT = bowlFood("stewed_eggplant", ModFoods.STEWED_EGGPLANT);

    // Drinks (glass bottle remainder and one tooltip line).
    public static final DeferredHolder<Item, Item> APPLE_CORDIAL =
            drink("apple_cordial", ModFoods.APPLE_CORDIAL, "mystic_wilds.drinks.slow_regen");
    public static final DeferredHolder<Item, Item> CACTUS_SYRUP =
            drink("cactus_syrup", ModFoods.CACTUS_SYRUP, "mystic_wilds.drinks.slow_regen");
    public static final DeferredHolder<Item, Item> DANDELION_CORDIAL =
            drink("dandelion_cordial", ModFoods.DANDELION_CORDIAL, "mystic_wilds.drinks.wakefulness");
    public static final DeferredHolder<Item, Item> LILAC_CORDIAL =
            drink("lilac_cordial", ModFoods.LILAC_CORDIAL, "mystic_wilds.drinks.slow_regen");
    public static final DeferredHolder<Item, Item> PEONY_CORDIAL =
            drink("peony_cordial", ModFoods.PEONY_CORDIAL, "mystic_wilds.drinks.slow_regen");
    public static final DeferredHolder<Item, Item> ROSE_CORDIAL =
            drink("rose_cordial", ModFoods.ROSE_CORDIAL, "mystic_wilds.drinks.slow_regen");
    public static final DeferredHolder<Item, Item> VINEGAR =
            drink("vinegar", () -> ModFoods.VINEGAR, "mystic_wilds.drinks.sour");
    public static final DeferredHolder<Item, Item> VEGETABLE_JUICE =
            drink("vegetable_juice", ModFoods.VEGETABLE_JUICE, "mystic_wilds.drinks.slow_regen");

    // ---------------------------------------------------------------------------------------------
    // Tools and armor (F2 step 5). Values come from the original ModMaterials / ArmorConfig.
    // The per-metal silver smite and armor bonuses were wired in F3 step a (see the item classes).
    // ---------------------------------------------------------------------------------------------

    // Cactus tools.
    public static final DeferredHolder<Item, Item> CACTUS_AXE = axe("cactus_axe", ModMaterials.CACTUS, 3F, -3.1F);
    public static final DeferredHolder<Item, Item> CACTUS_HOE = hoe("cactus_hoe", ModMaterials.CACTUS, 1F, -3.0F);
    public static final DeferredHolder<Item, Item> CACTUS_KNIFE = knife("cactus_knife", ModMaterials.CACTUS, 0F, -1.0F);
    public static final DeferredHolder<Item, Item> CACTUS_PICKAXE = pickaxe("cactus_pickaxe", ModMaterials.CACTUS, 1F, -2.8F);
    public static final DeferredHolder<Item, Item> CACTUS_SHOVEL = shovel("cactus_shovel", ModMaterials.CACTUS, 0F, -3.0F);
    public static final DeferredHolder<Item, Item> CACTUS_SWORD = sword("cactus_sword", ModMaterials.CACTUS, 1, -2.4F);

    // Tin tools.
    public static final DeferredHolder<Item, Item> TIN_AXE = axe("tin_axe", ModMaterials.TIN, 6F, -2.7F);
    public static final DeferredHolder<Item, Item> TIN_HOE = hoe("tin_hoe", ModMaterials.TIN, 1F, -1.0F);
    public static final DeferredHolder<Item, Item> TIN_KNIFE = knife("tin_knife", ModMaterials.TIN, 0F, -1.2F);
    public static final DeferredHolder<Item, Item> TIN_PICKAXE = pickaxe("tin_pickaxe", ModMaterials.TIN, 1F, -2.8F);
    public static final DeferredHolder<Item, Item> TIN_SHOVEL = shovel("tin_shovel", ModMaterials.TIN, 1F, -3.0F);
    public static final DeferredHolder<Item, Item> TIN_SWORD = sword("tin_sword", ModMaterials.TIN, 3, -2.4F);

    // Copper tools.
    public static final DeferredHolder<Item, Item> COPPER_AXE = axe("copper_axe", ModMaterials.COPPER, 5F, -3.1F);
    public static final DeferredHolder<Item, Item> COPPER_HOE = hoe("copper_hoe", ModMaterials.COPPER, 1F, -1.0F);
    public static final DeferredHolder<Item, Item> COPPER_KNIFE = knife("copper_knife", ModMaterials.COPPER, 0F, -1.5F);
    public static final DeferredHolder<Item, Item> COPPER_PICKAXE = pickaxe("copper_pickaxe", ModMaterials.COPPER, 1F, -2.8F);
    public static final DeferredHolder<Item, Item> COPPER_SHOVEL = shovel("copper_shovel", ModMaterials.COPPER, 1F, -3.0F);
    public static final DeferredHolder<Item, Item> COPPER_SWORD = sword("copper_sword", ModMaterials.COPPER, 3, -2.4F);

    // Lead tools.
    public static final DeferredHolder<Item, Item> LEAD_AXE = axe("lead_axe", ModMaterials.LEAD, 7F, -3.1F);
    public static final DeferredHolder<Item, Item> LEAD_HOE = hoe("lead_hoe", ModMaterials.LEAD, 1F, -1.0F);
    public static final DeferredHolder<Item, Item> LEAD_KNIFE = knife("lead_knife", ModMaterials.LEAD, 0F, -2.1F);
    public static final DeferredHolder<Item, Item> LEAD_PICKAXE = pickaxe("lead_pickaxe", ModMaterials.LEAD, 1F, -2.8F);
    public static final DeferredHolder<Item, Item> LEAD_SHOVEL = shovel("lead_shovel", ModMaterials.LEAD, 1F, -3.0F);
    public static final DeferredHolder<Item, Item> LEAD_SWORD = sword("lead_sword", ModMaterials.LEAD, 3, -2.4F);

    // Silver tools: grant the smite attribute while held in the main hand (original ISmitingItem).
    // The extra damage against undead is applied by DamageHandler.
    public static final DeferredHolder<Item, Item> SILVER_AXE = ITEMS.register("silver_axe",
            () -> new SmitingAxeItem(ModMaterials.SILVER, 6F, -3.1F, 1F));
    public static final DeferredHolder<Item, Item> SILVER_HOE = ITEMS.register("silver_hoe",
            () -> new SmitingHoeItem(ModMaterials.SILVER, 1F, -1.0F, 1F));
    public static final DeferredHolder<Item, Item> SILVER_KNIFE = ITEMS.register("silver_knife",
            () -> new SmitingKnifeItem(ModMaterials.SILVER, 0F, -1.0F, 2F));
    public static final DeferredHolder<Item, Item> SILVER_PICKAXE = ITEMS.register("silver_pickaxe",
            () -> new SmitingPickaxeItem(ModMaterials.SILVER, 1F, -2.8F, 1F));
    public static final DeferredHolder<Item, Item> SILVER_SHOVEL = ITEMS.register("silver_shovel",
            () -> new SmitingShovelItem(ModMaterials.SILVER, 1F, -3.0F, 1F));
    public static final DeferredHolder<Item, Item> SILVER_SWORD = ITEMS.register("silver_sword",
            () -> new SmitingSwordItem(ModMaterials.SILVER, 3, -2.4F, 2F));

    // Orichalcum tools.
    public static final DeferredHolder<Item, Item> ORICHALCUM_AXE = axe("orichalcum_axe", ModMaterials.ORICHALCUM, 6F, -2.6F);
    public static final DeferredHolder<Item, Item> ORICHALCUM_HOE = hoe("orichalcum_hoe", ModMaterials.ORICHALCUM, 1F, -1.0F);
    public static final DeferredHolder<Item, Item> ORICHALCUM_KNIFE = knife("orichalcum_knife", ModMaterials.ORICHALCUM, 0F, -1.0F);
    public static final DeferredHolder<Item, Item> ORICHALCUM_PICKAXE = pickaxe("orichalcum_pickaxe", ModMaterials.ORICHALCUM, 1F, -2.8F);
    public static final DeferredHolder<Item, Item> ORICHALCUM_SHOVEL = shovel("orichalcum_shovel", ModMaterials.ORICHALCUM, 1F, -3.0F);
    public static final DeferredHolder<Item, Item> ORICHALCUM_SWORD = sword("orichalcum_sword", ModMaterials.ORICHALCUM, 3, -2.4F);

    // Sapphire tools.
    public static final DeferredHolder<Item, Item> SAPPHIRE_AXE = axe("sapphire_axe", ModMaterials.SAPPHIRE, 6F, -3.1F);
    public static final DeferredHolder<Item, Item> SAPPHIRE_HOE = hoe("sapphire_hoe", ModMaterials.SAPPHIRE, 1F, -1.0F);
    public static final DeferredHolder<Item, Item> SAPPHIRE_KNIFE = knife("sapphire_knife", ModMaterials.SAPPHIRE, 0F, -1.5F);
    public static final DeferredHolder<Item, Item> SAPPHIRE_PICKAXE = pickaxe("sapphire_pickaxe", ModMaterials.SAPPHIRE, 1F, -2.8F);
    public static final DeferredHolder<Item, Item> SAPPHIRE_SHOVEL = shovel("sapphire_shovel", ModMaterials.SAPPHIRE, 1F, -3.0F);
    public static final DeferredHolder<Item, Item> SAPPHIRE_SWORD = sword("sapphire_sword", ModMaterials.SAPPHIRE, 3, -2.4F);

    // Vanilla-material knives.
    public static final DeferredHolder<Item, Item> WOOD_KNIFE = knife("wood_knife", Tiers.WOOD, 0F, -2.0F);
    public static final DeferredHolder<Item, Item> STONE_KNIFE = knife("stone_knife", Tiers.STONE, 0F, -1.0F);
    public static final DeferredHolder<Item, Item> IRON_KNIFE = knife("iron_knife", Tiers.IRON, 0F, -1.5F);
    public static final DeferredHolder<Item, Item> GOLD_KNIFE = knife("gold_knife", Tiers.GOLD, 0F, -1.0F);
    public static final DeferredHolder<Item, Item> DIAMOND_KNIFE = knife("diamond_knife", Tiers.DIAMOND, 0F, -1.2F);
    public static final DeferredHolder<Item, Item> NETHERITE_KNIFE = knife("netherite_knife", Tiers.NETHERITE, 0F, -1.2F);

    // Tin armor: reach distance (original TinArmorItem).
    public static final DeferredHolder<Item, Item> TIN_HELMET = metalArmor("tin_helmet",
            ModArmorMaterials.TIN, ArmorItem.Type.HELMET, ModArmorMaterials.TIN_DURABILITY, MetalArmorItem.Metal.TIN);
    public static final DeferredHolder<Item, Item> TIN_CHESTPLATE = metalArmor("tin_chestplate",
            ModArmorMaterials.TIN, ArmorItem.Type.CHESTPLATE, ModArmorMaterials.TIN_DURABILITY, MetalArmorItem.Metal.TIN);
    public static final DeferredHolder<Item, Item> TIN_LEGGINGS = metalArmor("tin_leggings",
            ModArmorMaterials.TIN, ArmorItem.Type.LEGGINGS, ModArmorMaterials.TIN_DURABILITY, MetalArmorItem.Metal.TIN);
    public static final DeferredHolder<Item, Item> TIN_BOOTS = metalArmor("tin_boots",
            ModArmorMaterials.TIN, ArmorItem.Type.BOOTS, ModArmorMaterials.TIN_DURABILITY, MetalArmorItem.Metal.TIN);

    // Copper armor: +1 max health per piece (original CopperArmorItem).
    public static final DeferredHolder<Item, Item> COPPER_HELMET = metalArmor("copper_helmet",
            ModArmorMaterials.COPPER, ArmorItem.Type.HELMET, ModArmorMaterials.COPPER_DURABILITY, MetalArmorItem.Metal.COPPER);
    public static final DeferredHolder<Item, Item> COPPER_CHESTPLATE = metalArmor("copper_chestplate",
            ModArmorMaterials.COPPER, ArmorItem.Type.CHESTPLATE, ModArmorMaterials.COPPER_DURABILITY, MetalArmorItem.Metal.COPPER);
    public static final DeferredHolder<Item, Item> COPPER_LEGGINGS = metalArmor("copper_leggings",
            ModArmorMaterials.COPPER, ArmorItem.Type.LEGGINGS, ModArmorMaterials.COPPER_DURABILITY, MetalArmorItem.Metal.COPPER);
    public static final DeferredHolder<Item, Item> COPPER_BOOTS = metalArmor("copper_boots",
            ModArmorMaterials.COPPER, ArmorItem.Type.BOOTS, ModArmorMaterials.COPPER_DURABILITY, MetalArmorItem.Metal.COPPER);

    // Lead armor: knockback resistance (original LeadArmorItem).
    public static final DeferredHolder<Item, Item> LEAD_HELMET = metalArmor("lead_helmet",
            ModArmorMaterials.LEAD, ArmorItem.Type.HELMET, ModArmorMaterials.LEAD_DURABILITY, MetalArmorItem.Metal.LEAD);
    public static final DeferredHolder<Item, Item> LEAD_CHESTPLATE = metalArmor("lead_chestplate",
            ModArmorMaterials.LEAD, ArmorItem.Type.CHESTPLATE, ModArmorMaterials.LEAD_DURABILITY, MetalArmorItem.Metal.LEAD);
    public static final DeferredHolder<Item, Item> LEAD_LEGGINGS = metalArmor("lead_leggings",
            ModArmorMaterials.LEAD, ArmorItem.Type.LEGGINGS, ModArmorMaterials.LEAD_DURABILITY, MetalArmorItem.Metal.LEAD);
    public static final DeferredHolder<Item, Item> LEAD_BOOTS = metalArmor("lead_boots",
            ModArmorMaterials.LEAD, ArmorItem.Type.BOOTS, ModArmorMaterials.LEAD_DURABILITY, MetalArmorItem.Metal.LEAD);

    // Silver armor: attack damage and blessed (original SilverArmorItem).
    public static final DeferredHolder<Item, Item> SILVER_HELMET = metalArmor("silver_helmet",
            ModArmorMaterials.SILVER, ArmorItem.Type.HELMET, ModArmorMaterials.SILVER_DURABILITY, MetalArmorItem.Metal.SILVER);
    public static final DeferredHolder<Item, Item> SILVER_CHESTPLATE = metalArmor("silver_chestplate",
            ModArmorMaterials.SILVER, ArmorItem.Type.CHESTPLATE, ModArmorMaterials.SILVER_DURABILITY, MetalArmorItem.Metal.SILVER);
    public static final DeferredHolder<Item, Item> SILVER_LEGGINGS = metalArmor("silver_leggings",
            ModArmorMaterials.SILVER, ArmorItem.Type.LEGGINGS, ModArmorMaterials.SILVER_DURABILITY, MetalArmorItem.Metal.SILVER);
    public static final DeferredHolder<Item, Item> SILVER_BOOTS = metalArmor("silver_boots",
            ModArmorMaterials.SILVER, ArmorItem.Type.BOOTS, ModArmorMaterials.SILVER_DURABILITY, MetalArmorItem.Metal.SILVER);

    // Orichalcum armor: movement and swim speed (original OrichalcumArmorItem).
    public static final DeferredHolder<Item, Item> ORICHALCUM_HELMET = metalArmor("orichalcum_helmet",
            ModArmorMaterials.ORICHALCUM, ArmorItem.Type.HELMET, ModArmorMaterials.ORICHALCUM_DURABILITY, MetalArmorItem.Metal.ORICHALCUM);
    public static final DeferredHolder<Item, Item> ORICHALCUM_CHESTPLATE = metalArmor("orichalcum_chestplate",
            ModArmorMaterials.ORICHALCUM, ArmorItem.Type.CHESTPLATE, ModArmorMaterials.ORICHALCUM_DURABILITY, MetalArmorItem.Metal.ORICHALCUM);
    public static final DeferredHolder<Item, Item> ORICHALCUM_LEGGINGS = metalArmor("orichalcum_leggings",
            ModArmorMaterials.ORICHALCUM, ArmorItem.Type.LEGGINGS, ModArmorMaterials.ORICHALCUM_DURABILITY, MetalArmorItem.Metal.ORICHALCUM);
    public static final DeferredHolder<Item, Item> ORICHALCUM_BOOTS = metalArmor("orichalcum_boots",
            ModArmorMaterials.ORICHALCUM, ArmorItem.Type.BOOTS, ModArmorMaterials.ORICHALCUM_DURABILITY, MetalArmorItem.Metal.ORICHALCUM);

    // Sapphire armor: serendipity and luck (original SapphireArmorItem).
    public static final DeferredHolder<Item, Item> SAPPHIRE_HELMET = metalArmor("sapphire_helmet",
            ModArmorMaterials.SAPPHIRE, ArmorItem.Type.HELMET, ModArmorMaterials.SAPPHIRE_DURABILITY, MetalArmorItem.Metal.SAPPHIRE);
    public static final DeferredHolder<Item, Item> SAPPHIRE_CHESTPLATE = metalArmor("sapphire_chestplate",
            ModArmorMaterials.SAPPHIRE, ArmorItem.Type.CHESTPLATE, ModArmorMaterials.SAPPHIRE_DURABILITY, MetalArmorItem.Metal.SAPPHIRE);
    public static final DeferredHolder<Item, Item> SAPPHIRE_LEGGINGS = metalArmor("sapphire_leggings",
            ModArmorMaterials.SAPPHIRE, ArmorItem.Type.LEGGINGS, ModArmorMaterials.SAPPHIRE_DURABILITY, MetalArmorItem.Metal.SAPPHIRE);
    public static final DeferredHolder<Item, Item> SAPPHIRE_BOOTS = metalArmor("sapphire_boots",
            ModArmorMaterials.SAPPHIRE, ArmorItem.Type.BOOTS, ModArmorMaterials.SAPPHIRE_DURABILITY, MetalArmorItem.Metal.SAPPHIRE);

    // Boundary item flagged in step 3c: the original is a plain Item (no food properties).
    public static final DeferredHolder<Item, Item> GALL_APPLE = simple("gall_apple");

    // Beetle armor and antler hat (F4 step b). Custom models/textures; antler hat has tick behaviour.
    public static final DeferredHolder<Item, Item> BEETLE_HELMET = ITEMS.register("beetle_helmet",
            () -> new BeetleArmorItem(Holder.direct(ModArmorMaterials.CARAPACE), ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(ModArmorMaterials.CARAPACE_DURABILITY))));
    public static final DeferredHolder<Item, Item> BEETLE_CHESTPLATE = ITEMS.register("beetle_chestplate",
            () -> new BeetleArmorItem(Holder.direct(ModArmorMaterials.CARAPACE), ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(ModArmorMaterials.CARAPACE_DURABILITY))));
    public static final DeferredHolder<Item, Item> BEETLE_LEGGINGS = ITEMS.register("beetle_leggings",
            () -> new BeetleArmorItem(Holder.direct(ModArmorMaterials.CARAPACE), ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(ModArmorMaterials.CARAPACE_DURABILITY))));
    public static final DeferredHolder<Item, Item> BEETLE_BOOTS = ITEMS.register("beetle_boots",
            () -> new BeetleArmorItem(Holder.direct(ModArmorMaterials.CARAPACE), ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(ModArmorMaterials.CARAPACE_DURABILITY))));
    public static final DeferredHolder<Item, Item> ANTLER_HAT = ITEMS.register("antler_hat",
            () -> new AntlerHatItem(Holder.direct(ModArmorMaterials.ANTLER), ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(ModArmorMaterials.ANTLER_DURABILITY))));

    // Deferred special items (F4 step a).
    public static final DeferredHolder<Item, Item> NAUTILUS_HORN = ITEMS.register("nautilus_horn",
            () -> new NautilusHornBase.NautilusHorn(new Item.Properties().durability(32).rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> GLISTERING_HORN = ITEMS.register("glistering_horn",
            () -> new NautilusHornBase.GlisteringHorn(new Item.Properties().durability(64).rarity(Rarity.EPIC)));
    public static final DeferredHolder<Item, Item> PEARLEPORTER = ITEMS.register("pearleporter",
            () -> new PearleporterItem(new Item.Properties().durability(211).rarity(Rarity.EPIC)));
    public static final DeferredHolder<Item, Item> YOUNG_PEARL = ITEMS.register("young_pearl",
            () -> new UnripePearlItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SILKWORM_EGG = ITEMS.register("silkworm_egg",
            () -> new SilkwormEggItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> CLAM_BUCKET = ITEMS.register("clam_bucket",
            () -> new ClamBucketItem(() -> net.minecraft.world.level.material.Fluids.WATER, new Item.Properties().stacksTo(1)));
    public static final DeferredHolder<Item, Item> WASP_ATTRACTANT = ITEMS.register("wasp_attractant",
            () -> new WaspAttractantItem(new Item.Properties()));

    // Guide book (F3 step e). The Vellumli API is only touched by GuideItem's optional helper.
    public static final DeferredHolder<Item, Item> ENCYCLOPEDIA = ITEMS.register("encyclopedia",
            () -> new GuideItem(new Item.Properties().stacksTo(1)));

    // Spawn eggs (F2 step 6a). The entity types are resolved lazily through suppliers.
    public static final DeferredHolder<Item, Item> BEETLE_SPAWN_EGG = spawnEgg("beetle_spawn_egg", ModEntities.BEETLE::get, 0x418594, 0x211D15);
    public static final DeferredHolder<Item, Item> DEER_SPAWN_EGG = spawnEgg("deer_spawn_egg", ModEntities.DEER::get, 0xa18458, 0x5e4d33);
    public static final DeferredHolder<Item, Item> FROG_SPAWN_EGG = spawnEgg("frog_spawn_egg", ModEntities.FROG::get, 0x285234, 0xDBE697);
    public static final DeferredHolder<Item, Item> FENNEC_SPAWN_EGG = spawnEgg("fennec_spawn_egg", ModEntities.FENNEC::get, 0xe9dcc2, 0xb1855c);
    public static final DeferredHolder<Item, Item> GREEN_SPROUT_SPAWN_EGG = spawnEgg("green_sprout_spawn_egg", ModEntities.GREEN_SPROUT::get, 0x9adb58, 0x2c9425);
    public static final DeferredHolder<Item, Item> TAN_SPROUT_SPAWN_EGG = spawnEgg("tan_sprout_spawn_egg", ModEntities.TAN_SPROUT::get, 0xeeca5f, 0xbb6c20);
    public static final DeferredHolder<Item, Item> RED_SPROUT_SPAWN_EGG = spawnEgg("red_sprout_spawn_egg", ModEntities.RED_SPROUT::get, 0xe6754c, 0xbd2637);
    public static final DeferredHolder<Item, Item> PURPLE_SPROUT_SPAWN_EGG = spawnEgg("purple_sprout_spawn_egg", ModEntities.PURPLE_SPROUT::get, 0xdd45e6, 0x6825ba);
    public static final DeferredHolder<Item, Item> ENDERMINI_SPAWN_EGG = spawnEgg("endermini_spawn_egg", ModEntities.ENDERMINI::get, 0xa11e78, 0x650cbe);
    public static final DeferredHolder<Item, Item> LAVA_CAT_SPAWN_EGG = spawnEgg("lava_cat_spawn_egg", ModEntities.LAVA_CAT::get, 0xde3535, 0xe89613);
    public static final DeferredHolder<Item, Item> OWL_SPAWN_EGG = spawnEgg("owl_spawn_egg", ModEntities.OWL::get, 0x8c654a, 0xdec9ba);
    public static final DeferredHolder<Item, Item> SILKWORM_SPAWN_EGG = spawnEgg("silkworm_spawn_egg", ModEntities.SILKWORM::get, 0xd1cecd, 0x635e5b);
    public static final DeferredHolder<Item, Item> HELL_SPROUT_SPAWN_EGG = spawnEgg("hell_sprout_spawn_egg", ModEntities.HELL_SPROUT::get, 0x8a0303, 0xe8f442);
    public static final DeferredHolder<Item, Item> DUCK_SPAWN_EGG = spawnEgg("duck_spawn_egg", ModEntities.DUCK::get, 0xe4d6a5, 0xe9ad36);
    public static final DeferredHolder<Item, Item> CLAM_SPAWN_EGG = spawnEgg("clam_spawn_egg", ModEntities.CLAM::get, 0xfffdd0, 0xfadadd);

    private ModItems() {
    }

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }
}
