package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.block.BonesBlock;
import com.skd.mysticwilds.block.CharredLogBlock;
import com.skd.mysticwilds.block.OakAppleBlock;
import com.skd.mysticwilds.block.PetrifiedFlowerBlock;
import com.skd.mysticwilds.block.SeededCropsBlock;
import com.skd.mysticwilds.block.SoftObsidian;
import com.skd.mysticwilds.block.WaterloggedBlock;
import com.skd.mysticwilds.block.WetMudBlock;
import com.skd.mysticwilds.block.WildCropBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

/**
 * Plain (non-family) blocks for F2 step 3a. Slabs, stairs, walls, fences, gates, buttons,
 * pressure plates and posts are registered in step 3b through a BlockFamily helper.
 */
@SuppressWarnings("unused")
public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, MysticWilds.MODID);

    // ---------------------------------------------------------------------------------------------
    // Properties helpers. Material no longer exists in 1.21.1, so each helper reproduces the
    // vanilla-equivalent defaults for the original 1.18.2 Material (see docs/f2_block_properties.md).
    // ---------------------------------------------------------------------------------------------

    private static BlockBehaviour.Properties cropProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollission()
                .strength(0.0F)
                .sound(SoundType.CROP)
                .randomTicks();
    }

    // Equivalent to the 1.21.1 iron ore properties, rebuilt by hand so we do not inherit its
    // loot table (BlockBehaviour.Properties#ofFullCopy would copy the drops key).
    private static BlockBehaviour.Properties oreProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(3.0F, 3.0F);
    }

    private static BlockBehaviour.Properties deepslateOreProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DEEPSLATE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(4.5F, 3.0F)
                .sound(SoundType.DEEPSLATE);
    }

    // Equivalent to the 1.21.1 oak sapling properties (used by the original potted_stonepetal).
    private static BlockBehaviour.Properties saplingLikeProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollission()
                .randomTicks()
                .instabreak()
                .sound(SoundType.GRASS)
                .pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties metalProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .sound(SoundType.METAL)
                .strength(5.0F, 6.0F)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties woodProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .sound(SoundType.WOOD)
                .strength(2.0F, 3.0F);
    }

    private static BlockBehaviour.Properties mushroomProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .sound(SoundType.GRASS)
                .strength(2.0F, 3.0F);
    }

    private static BlockBehaviour.Properties dirtProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DIRT)
                .sound(SoundType.GRAVEL)
                .strength(0.5F, 0.5F);
    }

    private static BlockBehaviour.Properties wetMudProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DIRT)
                .sound(SoundType.SLIME_BLOCK)
                .strength(1.0F);
    }

    private static BlockBehaviour.Properties stoneProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .sound(SoundType.STONE)
                .strength(2.0F)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties ironBrickProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .sound(SoundType.METAL)
                .strength(3.2F)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties softStoneProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .sound(SoundType.STONE)
                .strength(1.0F)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties softObsidianProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .sound(SoundType.STONE)
                .strength(25.0F, 600.0F)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties pearlProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .sound(SoundType.STONE)
                .strength(1.2F)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties carapaceProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOL)
                .sound(SoundType.CALCITE)
                .strength(1.0F);
    }

    private static BlockBehaviour.Properties boneProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.SAND)
                .sound(SoundType.BONE_BLOCK)
                .strength(0.2F)
                .noOcclusion()
                .lightLevel(state -> 1);
    }

    // ---------------------------------------------------------------------------------------------
    // Crops and decoration (no block item in the original)
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, FlowerPotBlock> POTTED_STONEPETAL = BLOCKS.register("potted_stonepetal",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> ModBlocks.STONEPETAL.get(),
                    saplingLikeProps()));
    // TODO(F2 step 3+): add the stonepetal plant to the vanilla flower pot's plant map
    // (FlowerPotBlock#addPlant) once the common-setup hook is ported.

    public static final DeferredHolder<Block, OakAppleBlock> GALL_APPLE = BLOCKS.register("gall_apple_crop",
            () -> new OakAppleBlock(cropProps()));

    public static final DeferredHolder<Block, SeededCropsBlock> AUBERGINE_CROP = BLOCKS.register("aubergine_crop",
            () -> new SeededCropsBlock(cropProps(), () -> ModItems.AUBERGINE_SEEDS.get()::asItem));

    public static final DeferredHolder<Block, WildCropBlock> WILD_AUBERGINE = BLOCKS.register("wild_aubergine",
            () -> new WildCropBlock(cropProps(), ModTags.Blocks.SUPPORTS_WILD_AUBERGINE));

    public static final DeferredHolder<Block, WildCropBlock> WILD_WART = BLOCKS.register("wild_wart",
            // TODO(F2 step 3+): the original also used SUPPORTS_WILD_AUBERGINE here (TODO in upstream).
            () -> new WildCropBlock(cropProps(), ModTags.Blocks.SUPPORTS_WILD_AUBERGINE));

    // ---------------------------------------------------------------------------------------------
    // Ores
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, DropExperienceBlock> GRANITE_QUARTZ_ORE = BLOCKS.register("granite_quartz_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5), oreProps()));

    public static final DeferredHolder<Block, DropExperienceBlock> TIN_ORE = BLOCKS.register("tin_ore",
            () -> new DropExperienceBlock(ConstantInt.ZERO, oreProps()));

    public static final DeferredHolder<Block, DropExperienceBlock> DEEPSLATE_TIN_ORE = BLOCKS.register("deepslate_tin_ore",
            () -> new DropExperienceBlock(ConstantInt.ZERO, deepslateOreProps()));

    public static final DeferredHolder<Block, DropExperienceBlock> LEAD_ORE = BLOCKS.register("lead_ore",
            () -> new DropExperienceBlock(ConstantInt.ZERO, oreProps()));

    public static final DeferredHolder<Block, DropExperienceBlock> DEEPSLATE_LEAD_ORE = BLOCKS.register("deepslate_lead_ore",
            () -> new DropExperienceBlock(ConstantInt.ZERO, deepslateOreProps()));

    public static final DeferredHolder<Block, DropExperienceBlock> SILVER_ORE = BLOCKS.register("silver_ore",
            () -> new DropExperienceBlock(ConstantInt.ZERO, oreProps()));

    public static final DeferredHolder<Block, DropExperienceBlock> DEEPSLATE_SILVER_ORE = BLOCKS.register("deepslate_silver_ore",
            () -> new DropExperienceBlock(ConstantInt.ZERO, deepslateOreProps()));

    public static final DeferredHolder<Block, DropExperienceBlock> SAPPHIRE_ORE = BLOCKS.register("sapphire_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7), oreProps()));

    public static final DeferredHolder<Block, DropExperienceBlock> DEEPSLATE_SAPPHIRE_ORE = BLOCKS.register("deepslate_sapphire_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7), deepslateOreProps()));

    // ---------------------------------------------------------------------------------------------
    // Raw storage blocks
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, Block> RAW_TIN_BLOCK = BLOCKS.register("raw_tin_block",
            () -> new Block(metalProps()));

    public static final DeferredHolder<Block, Block> RAW_LEAD_BLOCK = BLOCKS.register("raw_lead_block",
            () -> new Block(metalProps()));

    public static final DeferredHolder<Block, Block> RAW_SILVER_BLOCK = BLOCKS.register("raw_silver_block",
            () -> new Block(metalProps()));

    // ---------------------------------------------------------------------------------------------
    // Thatch and mushroom blocks
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, WaterloggedBlock> THATCH_BASE = BLOCKS.register("thatch",
            () -> new WaterloggedBlock(woodProps()));

    public static final DeferredHolder<Block, Block> RED_MUSHROOM_FULL = BLOCKS.register("red_mushroom_full",
            () -> new Block(mushroomProps()));

    public static final DeferredHolder<Block, Block> BROWN_MUSHROOM_FULL = BLOCKS.register("brown_mushroom_full",
            () -> new Block(mushroomProps()));

    public static final DeferredHolder<Block, Block> STEM_MUSHROOM_FULL = BLOCKS.register("stem_mushroom_full",
            () -> new Block(mushroomProps()));

    public static final DeferredHolder<Block, Block> MUSHROOM_INSIDE_BASE = BLOCKS.register("mushroom_inside_block",
            () -> new Block(mushroomProps()));

    // ---------------------------------------------------------------------------------------------
    // Mud, terracotta and brick blocks
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, WetMudBlock> WET_MUD_BLOCK = BLOCKS.register("wet_mud_block",
            () -> new WetMudBlock(wetMudProps()));

    public static final DeferredHolder<Block, Block> WET_MUD_BRICK = BLOCKS.register("wet_mud_brick",
            () -> new Block(wetMudProps()));

    public static final DeferredHolder<Block, Block> MUD_BLOCK_BASE = BLOCKS.register("mud_block",
            () -> new Block(stoneProps()));

    public static final DeferredHolder<Block, Block> MUD_BRICK_BASE = BLOCKS.register("mud_brick",
            () -> new Block(stoneProps()));

    public static final DeferredHolder<Block, Block> TERRACOTTA_BRICK_BASE = BLOCKS.register("terracotta_brick",
            () -> new Block(stoneProps()));

    public static final DeferredHolder<Block, Block> IRON_BRICK_BASE = BLOCKS.register("iron_brick",
            () -> new Block(ironBrickProps()));

    // ---------------------------------------------------------------------------------------------
    // Stone variants
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, Block> SOFT_STONE_BASE = BLOCKS.register("soft_stone",
            () -> new Block(softStoneProps()));

    public static final DeferredHolder<Block, Block> BLACKENED_STONE_BASE = BLOCKS.register("blackened_stone",
            () -> new Block(softStoneProps()));

    public static final DeferredHolder<Block, SoftObsidian.SoftObsidianBlock> SOFT_OBSIDIAN_BASE = BLOCKS.register("soft_obsidian",
            () -> new SoftObsidian.SoftObsidianBlock(softObsidianProps()));

    // ---------------------------------------------------------------------------------------------
    // Charred wood
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, CharredLogBlock> CHARRED_WOOD = BLOCKS.register("charred_wood",
            () -> new CharredLogBlock(woodProps(), true));

    public static final DeferredHolder<Block, CharredLogBlock> CHARRED_LOG = BLOCKS.register("charred_log",
            () -> new CharredLogBlock(woodProps(), false));

    public static final DeferredHolder<Block, RotatedPillarBlock> STRIPPED_CHARRED_WOOD = BLOCKS.register("stripped_charred_wood",
            () -> new RotatedPillarBlock(woodProps()));

    public static final DeferredHolder<Block, RotatedPillarBlock> STRIPPED_CHARRED_LOG = BLOCKS.register("stripped_charred_log",
            () -> new RotatedPillarBlock(woodProps()));

    public static final DeferredHolder<Block, Block> CHARRED_PLANKS = BLOCKS.register("charred_planks",
            () -> new Block(woodProps()));

    // ---------------------------------------------------------------------------------------------
    // Metal / gem storage blocks
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, Block> SAPPHIRE_BLOCK = BLOCKS.register("sapphire_block",
            () -> new Block(metalProps()));

    public static final DeferredHolder<Block, Block> LEAD_BLOCK = BLOCKS.register("lead_block",
            () -> new Block(metalProps()));

    public static final DeferredHolder<Block, Block> ORICHALCUM_BLOCK = BLOCKS.register("orichalcum_block",
            () -> new Block(metalProps()));

    public static final DeferredHolder<Block, Block> SILVER_BLOCK = BLOCKS.register("silver_block",
            () -> new Block(metalProps()));

    public static final DeferredHolder<Block, Block> TIN_BLOCK = BLOCKS.register("tin_block",
            () -> new Block(metalProps()));

    public static final DeferredHolder<Block, Block> PEARL_BLOCK = BLOCKS.register("pearl_block",
            () -> new Block(pearlProps()));

    public static final DeferredHolder<Block, Block> CARAPACE_BLOCK = BLOCKS.register("carapace_block",
            () -> new Block(carapaceProps()));

    // ---------------------------------------------------------------------------------------------
    // Bones
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, BonesBlock> BONE_PILE_1 = BLOCKS.register("bone_pile_1",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.PILE));

    public static final DeferredHolder<Block, BonesBlock> BONE_PILE_2 = BLOCKS.register("bone_pile_2",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.PILE));

    public static final DeferredHolder<Block, BonesBlock> BONE_PILE_3 = BLOCKS.register("bone_pile_3",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.PILE));

    public static final DeferredHolder<Block, BonesBlock> BONE_PILE_4 = BLOCKS.register("bone_pile_4",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.PILE));

    public static final DeferredHolder<Block, BonesBlock> SKELETON_BOTTOM_1 = BLOCKS.register("skeleton_bottom_1",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.BOTTOM));

    public static final DeferredHolder<Block, BonesBlock> SKELETON_BOTTOM_2 = BLOCKS.register("skeleton_bottom_2",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.BOTTOM));

    public static final DeferredHolder<Block, BonesBlock> SKELETON_BOTTOM_3 = BLOCKS.register("skeleton_bottom_3",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.BOTTOM));

    public static final DeferredHolder<Block, BonesBlock> SKELETON_TOP_1 = BLOCKS.register("skeleton_top_1",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.TOP));

    public static final DeferredHolder<Block, BonesBlock> SKELETON_TOP_2 = BLOCKS.register("skeleton_top_2",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.TOP));

    public static final DeferredHolder<Block, BonesBlock> SKELETON_TOP_3 = BLOCKS.register("skeleton_top_3",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.TOP));

    public static final DeferredHolder<Block, BonesBlock> SKELETON_TOP_4 = BLOCKS.register("skeleton_top_4",
            () -> new BonesBlock(boneProps(), BonesBlock.BoneType.TOP));

    // ---------------------------------------------------------------------------------------------
    // Flowers
    // ---------------------------------------------------------------------------------------------

    public static final DeferredHolder<Block, PetrifiedFlowerBlock> STONEPETAL = BLOCKS.register("stonepetal",
            () -> new PetrifiedFlowerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)));

    // ---------------------------------------------------------------------------------------------
    // F2 step 3b: block families. The base full blocks above are registered before these families,
    // so the stair block can capture its base default state at registration time. Properties
    // reproduce the original per-family `.properties(...)` operator applied to the original
    // Material (see docs/f2_block_properties.md).
    // ---------------------------------------------------------------------------------------------

    private static BlockBehaviour.Properties thatchFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).sound(SoundType.GRASS).strength(1.0F, 1.0F);
    }

    private static BlockBehaviour.Properties mushroomFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).sound(SoundType.WOOD).strength(0.2F, 0.2F);
    }

    private static BlockBehaviour.Properties stoneFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE)
                .requiresCorrectToolForDrops().strength(2.0F, 2.0F);
    }

    private static BlockBehaviour.Properties softStoneFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE)
                .requiresCorrectToolForDrops().strength(1.0F, 1.0F);
    }

    private static BlockBehaviour.Properties softObsidianFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE)
                .requiresCorrectToolForDrops().strength(25.0F, 600.0F);
    }

    private static BlockBehaviour.Properties pearlFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE)
                .requiresCorrectToolForDrops().strength(1.2F, 1.2F);
    }

    private static BlockBehaviour.Properties carapaceFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.CALCITE)
                .requiresCorrectToolForDrops().strength(1.0F, 1.0F);
    }

    private static BlockBehaviour.Properties ironBrickFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).sound(SoundType.METAL)
                .requiresCorrectToolForDrops().strength(3.2F, 3.2F);
    }

    private static BlockBehaviour.Properties metalFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).sound(SoundType.METAL)
                .requiresCorrectToolForDrops().strength(5.0F, 6.0F);
    }

    private static BlockBehaviour.Properties charredFamilyProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).sound(SoundType.WOOD).strength(2.0F, 3.0F);
    }

    // Wooden families with a full shape set (slab, stairs, wall, fence, fence gate, button,
    // pressure plate, wide post, small post).
    public static final BlockFamily THATCH = BlockFamily.builder(BLOCKS, "thatch", THATCH_BASE)
            .properties(ModBlocks::thatchFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    public static final BlockFamily RED_MUSHROOM = BlockFamily.builder(BLOCKS, "red_mushroom", RED_MUSHROOM_FULL)
            .properties(ModBlocks::mushroomFamilyProps)
            .woodButton(BlockSetType.OAK)
            .pressurePlate(BlockSetType.OAK)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    public static final BlockFamily BROWN_MUSHROOM = BlockFamily.builder(BLOCKS, "brown_mushroom", BROWN_MUSHROOM_FULL)
            .properties(ModBlocks::mushroomFamilyProps)
            .woodButton(BlockSetType.OAK)
            .pressurePlate(BlockSetType.OAK)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    public static final BlockFamily MUSHROOM_STEM = BlockFamily.builder(BLOCKS, "mushroom_stem", STEM_MUSHROOM_FULL)
            .properties(ModBlocks::mushroomFamilyProps)
            .woodButton(BlockSetType.OAK)
            .pressurePlate(BlockSetType.OAK)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    public static final BlockFamily MUSHROOM_INSIDE = BlockFamily.builder(BLOCKS, "mushroom_inside", MUSHROOM_INSIDE_BASE)
            .properties(ModBlocks::mushroomFamilyProps)
            .woodButton(BlockSetType.OAK)
            .pressurePlate(BlockSetType.OAK)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    public static final BlockFamily MUD_BLOCK = BlockFamily.builder(BLOCKS, "mud_block", MUD_BLOCK_BASE)
            .properties(ModBlocks::stoneFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    public static final BlockFamily MUD_BRICK = BlockFamily.builder(BLOCKS, "mud_brick", MUD_BRICK_BASE)
            .properties(ModBlocks::stoneFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    public static final BlockFamily CHARRED = BlockFamily.builder(BLOCKS, "charred", CHARRED_PLANKS)
            .properties(ModBlocks::charredFamilyProps)
            .woodButton(BlockSetType.OAK)
            .pressurePlate(BlockSetType.OAK)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    public static final BlockFamily TERRACOTTA_BRICK = BlockFamily.builder(BLOCKS, "terracotta_brick", TERRACOTTA_BRICK_BASE)
            .properties(ModBlocks::stoneFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .woodType(WoodType.OAK)
            .allShapes()
            .build();

    // Stone/metal families without fences or fence gates.
    private static final BlockFamily.Shape[] NO_FENCE = {
            BlockFamily.Shape.SLAB, BlockFamily.Shape.STAIRS, BlockFamily.Shape.WALL,
            BlockFamily.Shape.BUTTON, BlockFamily.Shape.PRESSURE_PLATE,
            BlockFamily.Shape.WIDE_POST, BlockFamily.Shape.SMALL_POST
    };

    public static final BlockFamily IRON_BRICK = BlockFamily.builder(BLOCKS, "iron_brick", IRON_BRICK_BASE)
            .properties(ModBlocks::ironBrickFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .shapes(NO_FENCE)
            .build();

    public static final BlockFamily SOFT_STONE = BlockFamily.builder(BLOCKS, "soft_stone", SOFT_STONE_BASE)
            .properties(ModBlocks::softStoneFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.STONE)
            .shapes(NO_FENCE)
            .build();

    public static final BlockFamily BLACKENED_STONE = BlockFamily.builder(BLOCKS, "blackened_stone", BLACKENED_STONE_BASE)
            .properties(ModBlocks::softStoneFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.STONE)
            .shapes(NO_FENCE)
            .build();

    public static final BlockFamily SOFT_OBSIDIAN = BlockFamily.builder(BLOCKS, "soft_obsidian", SOFT_OBSIDIAN_BASE)
            .properties(ModBlocks::softObsidianFamilyProps)
            .stoneButton(BlockSetType.STONE)
            .pressurePlate(BlockSetType.STONE)
            .shapes(NO_FENCE)
            .build();

    public static final BlockFamily SAPPHIRE = BlockFamily.builder(BLOCKS, "sapphire", SAPPHIRE_BLOCK)
            .properties(ModBlocks::metalFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .shapes(NO_FENCE)
            .build();

    // The original copper family uses the vanilla copper block as its base, so it only contributes
    // the four non-material shapes.
    public static final BlockFamily COPPER = BlockFamily.builder(BLOCKS, "copper", () -> Blocks.COPPER_BLOCK)
            .properties(ModBlocks::metalFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .shapes(BlockFamily.Shape.BUTTON, BlockFamily.Shape.PRESSURE_PLATE,
                    BlockFamily.Shape.WIDE_POST, BlockFamily.Shape.SMALL_POST)
            .build();

    public static final BlockFamily LEAD = BlockFamily.builder(BLOCKS, "lead", LEAD_BLOCK)
            .properties(ModBlocks::metalFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .shapes(NO_FENCE)
            .build();

    public static final BlockFamily ORICHALCUM = BlockFamily.builder(BLOCKS, "orichalcum", ORICHALCUM_BLOCK)
            .properties(ModBlocks::metalFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .shapes(NO_FENCE)
            .build();

    public static final BlockFamily SILVER = BlockFamily.builder(BLOCKS, "silver", SILVER_BLOCK)
            .properties(ModBlocks::metalFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .shapes(NO_FENCE)
            .build();

    public static final BlockFamily TIN = BlockFamily.builder(BLOCKS, "tin", TIN_BLOCK)
            .properties(ModBlocks::metalFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.IRON)
            .shapes(NO_FENCE)
            .build();

    // Fence without a fence gate.
    private static final BlockFamily.Shape[] FENCE_NO_GATE = {
            BlockFamily.Shape.SLAB, BlockFamily.Shape.STAIRS, BlockFamily.Shape.WALL,
            BlockFamily.Shape.FENCE, BlockFamily.Shape.BUTTON, BlockFamily.Shape.PRESSURE_PLATE,
            BlockFamily.Shape.WIDE_POST, BlockFamily.Shape.SMALL_POST
    };

    public static final BlockFamily PEARL = BlockFamily.builder(BLOCKS, "pearl", PEARL_BLOCK)
            .properties(ModBlocks::pearlFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.STONE)
            .shapes(FENCE_NO_GATE)
            .build();

    public static final BlockFamily CARAPACE = BlockFamily.builder(BLOCKS, "carapace", CARAPACE_BLOCK)
            .properties(ModBlocks::carapaceFamilyProps)
            .stoneButton(BlockSetType.IRON)
            .pressurePlate(BlockSetType.STONE)
            .shapes(FENCE_NO_GATE)
            .build();

    /** Every family, in creative-tab order. */
    public static final List<BlockFamily> FAMILIES = List.of(
            THATCH, RED_MUSHROOM, BROWN_MUSHROOM, MUSHROOM_STEM, MUSHROOM_INSIDE,
            MUD_BLOCK, MUD_BRICK, CHARRED, TERRACOTTA_BRICK, IRON_BRICK, SOFT_STONE,
            BLACKENED_STONE, SOFT_OBSIDIAN, SAPPHIRE, COPPER, LEAD, ORICHALCUM, SILVER, TIN,
            PEARL, CARAPACE);

    private ModBlocks() {
    }

    public static void register(IEventBus modBus) {
        BLOCKS.register(modBus);
    }
}
