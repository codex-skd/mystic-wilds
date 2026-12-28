package com.skd.mysticwilds.item;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.compat.VellumliCompat;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.ModList;

import java.util.List;

/**
 * The guide book item. The book content is provided by Vellumli, which is an optional
 * dependency: every reference to its API lives in {@link VellumliCompat} and is only
 * reached after checking that the mod is loaded.
 */
public class GuideItem extends Item {
    public static final ResourceLocation BOOK_ID =
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "world_guide");
    private static final String VELLUMLI_MOD_ID = "vellumli";

    public GuideItem(Properties properties) {
        super(properties);
    }

    private static boolean isVellumliLoaded() {
        return ModList.get().isLoaded(VELLUMLI_MOD_ID);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            if (isVellumliLoaded()) {
                if (player instanceof ServerPlayer serverPlayer) {
                    VellumliCompat.openBook(serverPlayer);
                }
            } else {
                player.sendSystemMessage(Component.translatable("item.mystic_wilds.encyclopedia.missing_vellumli"));
            }
        }
        return InteractionResultHolder.success(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        if (isVellumliLoaded()) {
            VellumliCompat.appendSubtitle(tooltip);
        }
    }
}
