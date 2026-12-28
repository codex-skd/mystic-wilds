package com.skd.mysticwilds;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.init.ModArmorMaterials;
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
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MysticWilds.MODID)
public class MysticWilds {

    public static final String MODID = "mystic_wilds";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MysticWilds(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.COMMON, ConfigManager.COMMON_CONFIG, MODID + "-common.toml");

        IEventBus modBus = context.getModEventBus();
        ModBlocks.register(modBus);
        ModArmorMaterials.register(modBus);
        ModEntities.register(modBus);
        ModItems.register(modBus);
        ModCreativeTabs.register(modBus);
        ModEffects.register(modBus);
        ModSounds.register(modBus);
        ModModifiers.register(modBus);
        ModRecipes.register(modBus);
        ModLoot.register(modBus);
        ModLootModifiers.register(modBus);
        ModPotions.register(modBus);

        LOGGER.info("Mystic Wilds initialized");
    }
}
