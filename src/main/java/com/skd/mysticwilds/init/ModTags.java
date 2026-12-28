package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/**
 * Local tag keys used by the ported block classes. The actual tag data is added in a later
 * datagen/conversion step (F2 step 3+); these keys only keep the block constructors compiling.
 */
public final class ModTags {
    private ModTags() {
    }

    public static final class Blocks {
        private Blocks() {
        }

        public static final TagKey<Block> SUPPORTS_WILD_AUBERGINE = create("supports_wild_aubergine");
        public static final TagKey<Block> SUPPORTS_STONEPETAL = create("supports_stonepetal");
        public static final TagKey<Block> SUPPORTS_GALL_APPLE = create("supports_gall_apple");
        public static final TagKey<Block> SUPPORTS_LAVA_CAT_SPAWN = create("supports_lava_cat_spawn");

        private static TagKey<Block> create(String name) {
            return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, name));
        }
    }

    public static final class Items {
        private Items() {
        }

        public static final TagKey<Item> AUBERGINE = compatTag("crops/aubergine");
        public static final TagKey<Item> OWL_FOOD = modTag("owl_food");
        public static final TagKey<Item> BOTTLES = compatTag("bottles");
        public static final TagKey<Item> PEARL_GEM = compatTag("gems/pearl");

        private static TagKey<Item> modTag(String name) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, name));
        }

        private static TagKey<Item> compatTag(String name) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("forge", name));
        }
    }
}
