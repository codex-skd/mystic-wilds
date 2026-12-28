package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.potions.SupplierPotion;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** Port of the original {@code ModEffects.SERENDIPITY_POTION} registration plus item compost. */
public final class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(Registries.POTION, MysticWilds.MODID);

    public static final RegistryObject<Potion> SERENDIPITY = POTIONS.register("serendipity",
            () -> new SupplierPotion(() -> new MobEffectInstance(
                    ModEffects.SERENDIPITY.getHolder().orElseThrow(), 2 * 20 * 60, 2)));

    private ModPotions() {
    }

    public static void register(IEventBus modBus) {
        POTIONS.register(modBus);
        modBus.addListener(ModPotions::onCommonSetup);
    }

    private static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(ModCompost::init);
    }
}
