package com.skd.mysticwilds;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.init.ModArmorMaterials;
import com.skd.mysticwilds.init.ModAttachments;
import com.skd.mysticwilds.init.ModBlocks;
import com.skd.mysticwilds.init.ModCreativeTabs;
import com.skd.mysticwilds.init.ModEffects;
import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.init.ModItems;
import com.skd.mysticwilds.init.ModLoot;
import com.skd.mysticwilds.init.ModLootModifiers;
import com.skd.mysticwilds.init.ModModifiers;
import com.skd.mysticwilds.init.ModPotions;
import com.skd.mysticwilds.init.ModRecipes;
import com.skd.mysticwilds.init.ModSounds;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(MysticWilds.MODID)
public class MysticWilds {

    public static final String MODID = "mystic_wilds";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MysticWilds(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, ConfigManager.COMMON_CONFIG, MODID + "-common.toml");

        ModBlocks.register(modEventBus);
        ModArmorMaterials.register(modEventBus);
        ModEntities.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        ModEffects.register(modEventBus);
        ModSounds.register(modEventBus);
        ModModifiers.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModLoot.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModPotions.register(modEventBus);
        ModAttachments.ATTACHMENT_TYPES.register(modEventBus);

        LOGGER.info("Mystic Wilds initialized");
    }
}
