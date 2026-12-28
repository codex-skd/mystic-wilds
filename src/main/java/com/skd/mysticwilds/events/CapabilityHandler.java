package com.skd.mysticwilds.events;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.api.IAnimalCooldownCapability;
import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import com.skd.mysticwilds.init.ModAttachments;
import com.skd.mysticwilds.init.ModItems;
import com.skd.mysticwilds.init.ModSounds;
import com.skd.mysticwilds.init.ModTags;
import com.skd.mysticwilds.network.Networking;
import com.skd.mysticwilds.network.ShoulderRide;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/**
 * Port of the original {@code events/forge/CapabilityHandler}: shoulder packet sync on join/tracking
 * and squid milking (animal cooldown). Capability attachment is no longer needed; the data
 * attachments are registered in {@code init/ModAttachments}.
 */
@EventBusSubscriber(modid = MysticWilds.MODID)
public final class CapabilityHandler {
    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        IPlayerShoulderCapability cap = player.getData(ModAttachments.PLAYER_SHOULDER);
        if (cap.isShouldered()) {
            Networking.sendToAll(new ShoulderRide(player, cap));
        }
    }

    @SubscribeEvent
    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (!(event.getTarget() instanceof ServerPlayer target)
                || !(event.getEntity() instanceof ServerPlayer tracker)) {
            return;
        }
        IPlayerShoulderCapability cap = target.getData(ModAttachments.PLAYER_SHOULDER);
        if (cap.isShouldered()) {
            Networking.sendTo(new ShoulderRide(target, cap), tracker);
        }
    }

    @SubscribeEvent
    public static void onSquidMilked(PlayerInteractEvent.EntityInteract event) {
        Player player = event.getEntity();
        ItemStack heldItem = player.getItemInHand(event.getHand());
        if (!heldItem.is(ModTags.Items.BOTTLES)) {
            return;
        }
        Entity target = event.getTarget();
        if (target.getType() != EntityType.SQUID && target.getType() != EntityType.GLOW_SQUID) {
            return;
        }

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        if (event.getLevel().isClientSide()) {
            return;
        }

        IAnimalCooldownCapability cap = target.getData(ModAttachments.ANIMAL_COOLDOWN);
        if (cap.hasExpired()) {
            cap.setCooldown(20 * 15);
            event.getLevel().playLocalSound(player.getX(), player.getY(), player.getZ(),
                    ModSounds.SQUID_MILK.get(), SoundSource.PLAYERS, 0.5F,
                    event.getLevel().getRandom().nextFloat() * 0.25F + 0.6F, true);
            if (!player.isCreative()) {
                heldItem.shrink(1);
            }
            player.getInventory().add(new ItemStack(ModItems.INK_BOTTLE.get()));
        } else {
            player.displayClientMessage(Component.translatable("message.squid.cooldown")
                    .withStyle(ChatFormatting.BLUE, ChatFormatting.BOLD), true);
        }
    }

    private CapabilityHandler() {
    }
}
