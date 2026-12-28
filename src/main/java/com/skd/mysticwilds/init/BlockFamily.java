package com.skd.mysticwilds.init;

import com.skd.mysticwilds.block.NarrowPostBlock;
import com.skd.mysticwilds.block.PressurePlateBlock;
import com.skd.mysticwilds.block.StoneButtonBlock;
import com.skd.mysticwilds.block.WidePostBlock;
import com.skd.mysticwilds.block.WoodButtonBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A base full block plus the decorative shapes registered for it (F2 step 3b). Every family block
 * is registered lazily through the same {@link DeferredRegister} as the base, after it, so that
 * stairs can capture the base default state and property suppliers can read the base block.
 *
 * <p>Accessors throw {@link IllegalStateException} when a family does not have the requested shape;
 * use {@link #has(Shape)} or {@link #optional(Shape)} to test first.</p>
 */
public final class BlockFamily {
    public enum Shape {
        SLAB("slab"),
        STAIRS("stairs"),
        WALL("wall"),
        FENCE("fence"),
        FENCE_GATE("fence_gate"),
        BUTTON("button"),
        PRESSURE_PLATE("pressure_plate"),
        WIDE_POST("wide_post"),
        SMALL_POST("small_post");

        private final String suffix;

        Shape(String suffix) {
            this.suffix = suffix;
        }

        public String suffix() {
            return suffix;
        }
    }

    private final String name;
    private final Supplier<? extends Block> base;
    private final Map<Shape, DeferredHolder<Block, ? extends Block>> blocks;

    private BlockFamily(String name, Supplier<? extends Block> base, Map<Shape, DeferredHolder<Block, ? extends Block>> blocks) {
        this.name = name;
        this.base = base;
        this.blocks = Collections.unmodifiableMap(blocks);
    }

    public String name() {
        return name;
    }

    public Supplier<? extends Block> base() {
        return base;
    }

    public boolean has(Shape shape) {
        return blocks.containsKey(shape);
    }

    public Optional<DeferredHolder<Block, ? extends Block>> optional(Shape shape) {
        return Optional.ofNullable(blocks.get(shape));
    }

    public Collection<DeferredHolder<Block, ? extends Block>> blocks() {
        return blocks.values();
    }

    @SuppressWarnings("unchecked")
    private <T extends Block> DeferredHolder<Block, T> require(Shape shape) {
        DeferredHolder<Block, ? extends Block> block = blocks.get(shape);
        if (block == null) {
            throw new IllegalStateException("Block family '" + name + "' has no " + shape.name().toLowerCase(Locale.ROOT) + " block");
        }
        return (DeferredHolder<Block, T>) block;
    }

    public DeferredHolder<Block, SlabBlock> slab() {
        return require(Shape.SLAB);
    }

    public DeferredHolder<Block, StairBlock> stairs() {
        return require(Shape.STAIRS);
    }

    public DeferredHolder<Block, WallBlock> wall() {
        return require(Shape.WALL);
    }

    public DeferredHolder<Block, FenceBlock> fence() {
        return require(Shape.FENCE);
    }

    public DeferredHolder<Block, FenceGateBlock> fenceGate() {
        return require(Shape.FENCE_GATE);
    }

    public DeferredHolder<Block, ButtonBlock> button() {
        return require(Shape.BUTTON);
    }

    public DeferredHolder<Block, net.minecraft.world.level.block.PressurePlateBlock> pressurePlate() {
        return require(Shape.PRESSURE_PLATE);
    }

    public DeferredHolder<Block, WidePostBlock> widePost() {
        return require(Shape.WIDE_POST);
    }

    public DeferredHolder<Block, NarrowPostBlock> smallPost() {
        return require(Shape.SMALL_POST);
    }

    public static Builder builder(DeferredRegister<Block> registry, String name, Supplier<? extends Block> base) {
        return new Builder(registry, name, base);
    }

    /** Builder-style family declaration; one chain per material. */
    public static final class Builder {
        private final DeferredRegister<Block> registry;
        private final String name;
        private final Supplier<? extends Block> base;
        private final EnumSet<Shape> shapes = EnumSet.noneOf(Shape.class);
        private Supplier<BlockBehaviour.Properties> properties;
        private BlockSetType buttonSetType = BlockSetType.STONE;
        private boolean woodenButton;
        private BlockSetType pressurePlateSetType = BlockSetType.STONE;
        private WoodType woodType = WoodType.OAK;

        private Builder(DeferredRegister<Block> registry, String name, Supplier<? extends Block> base) {
            this.registry = registry;
            this.name = name;
            this.base = base;
        }

        /** Evaluated lazily for every family block, after the base block has been registered. */
        public Builder properties(Supplier<BlockBehaviour.Properties> properties) {
            this.properties = properties;
            return this;
        }

        /** Uses the ported stone button class (20 ticks to stay pressed). */
        public Builder stoneButton(BlockSetType setType) {
            this.woodenButton = false;
            this.buttonSetType = setType;
            return this;
        }

        /** Uses the ported wooden button class (30 ticks to stay pressed). */
        public Builder woodButton(BlockSetType setType) {
            this.woodenButton = true;
            this.buttonSetType = setType;
            return this;
        }

        public Builder pressurePlate(BlockSetType setType) {
            this.pressurePlateSetType = setType;
            return this;
        }

        public Builder woodType(WoodType woodType) {
            this.woodType = woodType;
            return this;
        }

        public Builder shapes(Shape... shapes) {
            this.shapes.addAll(Arrays.asList(shapes));
            return this;
        }

        public Builder allShapes() {
            this.shapes.addAll(EnumSet.allOf(Shape.class));
            return this;
        }

        public BlockFamily build() {
            if (properties == null) {
                throw new IllegalStateException("Block family '" + name + "' has no properties source");
            }

            Map<Shape, DeferredHolder<Block, ? extends Block>> registered = new EnumMap<>(Shape.class);
            for (Shape shape : shapes) {
                registered.put(shape, registry.register(name + "_" + shape.suffix(), () -> create(shape)));
            }
            return new BlockFamily(name, base, registered);
        }

        private Block create(Shape shape) {
            BlockBehaviour.Properties props = properties.get();
            return switch (shape) {
                case SLAB -> new SlabBlock(props);
                case STAIRS -> new StairBlock(base.get().defaultBlockState(), props);
                case WALL -> new WallBlock(props);
                case FENCE -> new FenceBlock(props);
                case FENCE_GATE -> new FenceGateBlock(woodType, props);
                case BUTTON -> woodenButton
                        ? new WoodButtonBlock(buttonSetType, props)
                        : new StoneButtonBlock(buttonSetType, props);
                case PRESSURE_PLATE -> new PressurePlateBlock(pressurePlateSetType, props);
                case WIDE_POST -> new WidePostBlock(props);
                case SMALL_POST -> new NarrowPostBlock(props);
            };
        }
    }
}
