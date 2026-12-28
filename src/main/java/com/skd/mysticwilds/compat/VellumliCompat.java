package com.skd.mysticwilds.compat;

import com.skd.mysticwilds.item.GuideItem;
import com.skd.vellumli.api.VellumliAPI;
import com.skd.vellumli.common.base.VellumliSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;

/**
 * Optional Vellumli integration. This class must only be loaded when the Vellumli mod is
 * present, so it is never referenced directly by classes loaded during mod construction.
 */
public final class VellumliCompat {
    private VellumliCompat() {
    }

    public static void openBook(ServerPlayer player) {
        VellumliAPI.get().openBookGUI(player, GuideItem.BOOK_ID);
        player.playSound(VellumliSounds.BOOK_OPEN, 1.0F, (float) (0.7D + Math.random() * 0.4D));
    }

    public static void appendSubtitle(List<Component> tooltip) {
        try {
            tooltip.add(VellumliAPI.get().getSubtitle(GuideItem.BOOK_ID).copy().withStyle(ChatFormatting.GRAY));
        } catch (IllegalArgumentException ignored) {
            // The book is not registered yet (for example before the first resource reload).
        }
    }
}
