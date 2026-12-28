package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * One creative tab holding every item registered by this mod, in registration order.
 */
public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MysticWilds.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MYSTIC_WILDS = CREATIVE_MODE_TABS.register("mystic_wilds",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.mystic_wilds"))
                    .icon(() -> new ItemStack(ModBlocks.SAPPHIRE_BLOCK.get()))
                    .displayItems((parameters, output) -> {
                        for (DeferredHolder<Item, ? extends Item> item : ModItems.ITEMS.getEntries()) {
                            output.accept(item.get());
                        }
                    })
                    .build());

    private ModCreativeTabs() {
    }

    public static void register(IEventBus modBus) {
        CREATIVE_MODE_TABS.register(modBus);
    }
}
