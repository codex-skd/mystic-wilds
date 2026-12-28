package com.skd.mysticwilds.events;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.api.Capabilities;
import com.skd.mysticwilds.capability.AnimalCooldownCapability;
import com.skd.mysticwilds.capability.PlayerShoulderCapability;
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
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Port of the original {@code events/forge/CapabilityHandler}: capability attachment, shoulder
 * packet sync on join/tracking, and squid milking (animal cooldown).
 */
@Mod.EventBusSubscriber(modid = MysticWilds.MODID)
public final class CapabilityHandler {
    @SubscribeEvent
    public static void attachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        Entity entity = event.getObject();
        if (entity.getType() == EntityType.SQUID || entity.getType() == EntityType.GLOW_SQUID) {
            event.addCapability(Capabilities.ANIMAL_COOLDOWN_ID, new AnimalCooldownCapability());
        } else if (entity.getType() == EntityType.PLAYER) {
            event.addCapability(Capabilities.PLAYER_SHOULDER_ID, new PlayerShoulderCapability());
        }
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        player.getCapability(Capabilities.PLAYER_SHOULDER).ifPresent(cap -> {
            if (cap.isShouldered()) {
                Networking.sendToAll(new ShoulderRide(player, cap));
            }
        });
    }

    @SubscribeEvent
    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (!(event.getTarget() instanceof ServerPlayer target)
                || !(event.getEntity() instanceof ServerPlayer tracker)) {
            return;
        }
        target.getCapability(Capabilities.PLAYER_SHOULDER).ifPresent(cap -> {
            if (cap.isShouldered()) {
                Networking.sendTo(new ShoulderRide(target, cap), tracker);
            }
        });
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

        target.getCapability(Capabilities.ANIMAL_COOLDOWN).ifPresent(cap -> {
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
        });
    }

    private CapabilityHandler() {
    }
}
