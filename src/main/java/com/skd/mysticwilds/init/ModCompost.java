package com.skd.mysticwilds.init;

import net.minecraft.world.level.block.ComposterBlock;

/** Port of the original {@code init/ModCompost}: composter values for the mod food items. */
public final class ModCompost {
    private ModCompost() {
    }

    public static void init() {
        ComposterBlock.COMPOSTABLES.put(ModItems.AUBERGINE.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(ModItems.STUFFED_AUBERGINE.get(), 1.5F);
        ComposterBlock.COMPOSTABLES.put(ModItems.COOKED_AUBERGINE.get(), 0.95F);
        ComposterBlock.COMPOSTABLES.put(ModItems.AUBERGINE_SALAD.get(), 0.95F);
        ComposterBlock.COMPOSTABLES.put(ModItems.BEETROOT_SALAD.get(), 0.95F);
        ComposterBlock.COMPOSTABLES.put(ModItems.CACTUS_DANDELION_SALAD.get(), 0.95F);
        ComposterBlock.COMPOSTABLES.put(ModItems.DANDELION_CORNFLOWER_SALAD.get(), 0.95F);
        ComposterBlock.COMPOSTABLES.put(ModItems.STEWED_EGGPLANT.get(), 0.95F);
        ComposterBlock.COMPOSTABLES.put(ModItems.AUBERGINE_SEEDS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ModItems.ASSORTED_SEEDS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ModItems.COOKED_SEEDS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ModItems.COOKED_BEETROOT.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(ModItems.COOKED_CARROT.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(ModItems.SLICED_CARROT.get(), 0.1625F);
    }
}
