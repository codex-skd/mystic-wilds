package com.skd.mysticwilds.events;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.network.Networking;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

/**
 * Builds the mod's network channel on common setup. Forge locks the network registry during the
 * {@code COMPLETE} loading phase, after {@code FMLCommonSetupEvent}, so registering here is safe.
 */
@Mod.EventBusSubscriber(modid = MysticWilds.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class NetworkSetup {
    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(Networking::init);
    }

    private NetworkSetup() {
    }
}
