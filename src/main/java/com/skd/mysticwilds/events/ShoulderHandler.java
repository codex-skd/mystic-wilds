package com.skd.mysticwilds.events;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.api.Capabilities;
import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import com.skd.mysticwilds.network.Networking;
import com.skd.mysticwilds.network.ShoulderRide;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Port of the original {@code events/forge/ShoulderHandler}: the crouch + empty-hand block
 * interaction dismounts the carried animal, and death drops it again. The capability is also
 * copied on {@link PlayerEvent.Clone} so it survives respawn.
 */
@Mod.EventBusSubscriber(modid = MysticWilds.MODID)
public final class ShoulderHandler {
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        if (level.isClientSide()) {
            return;
        }

        Player player = event.getEntity();
        if (event.getHand() != InteractionHand.MAIN_HAND || !player.isCrouching()
                || !player.getMainHandItem().isEmpty()) {
            return;
        }

        BlockPos pos = event.getPos();
        if (!level.isEmptyBlock(pos.above())) {
            return;
        }

        LazyOptional<IPlayerShoulderCapability> lazyCap = player.getCapability(Capabilities.PLAYER_SHOULDER);
        if (!lazyCap.isPresent()) {
            return;
        }
        IPlayerShoulderCapability cap = lazyCap.orElseThrow(IllegalStateException::new);
        if (!cap.isShouldered()) {
            return;
        }

        EntityType<?> type = cap.getEntityType();
        if (type == null) {
            return;
        }
        Entity animal = type.create(level);
        if (animal == null) {
            return;
        }

        animal.load(cap.getAnimalSerialized());
        animal.setPos(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D);
        level.addFreshEntity(animal);
        player.swing(InteractionHand.MAIN_HAND);
        cap.drop();
        Networking.sendToAll(new ShoulderRide(player, cap));
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) {
            return;
        }

        LazyOptional<IPlayerShoulderCapability> lazyCap = player.getCapability(Capabilities.PLAYER_SHOULDER);
        if (!lazyCap.isPresent()) {
            return;
        }
        IPlayerShoulderCapability cap = lazyCap.orElseThrow(IllegalStateException::new);
        if (!cap.isShouldered()) {
            return;
        }

        EntityType<?> type = cap.getEntityType();
        if (type == null) {
            return;
        }
        Entity animal = type.create(player.level());
        if (animal == null) {
            return;
        }

        animal.load(cap.getAnimalSerialized());
        Vec3 pos = player.position();
        animal.setPos(pos.x, pos.y, pos.z);
        player.level().addFreshEntity(animal);
        player.swing(InteractionHand.MAIN_HAND);
        cap.drop();
        Networking.sendToAll(new ShoulderRide(player, cap));
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        Player original = event.getOriginal();
        Player replacement = event.getEntity();

        original.reviveCaps();
        original.getCapability(Capabilities.PLAYER_SHOULDER).ifPresent(oldCap ->
                replacement.getCapability(Capabilities.PLAYER_SHOULDER).ifPresent(newCap ->
                        newCap.deserializeNBT(replacement.level().registryAccess(),
                                oldCap.serializeNBT(original.level().registryAccess()))));
        original.invalidateCaps();
    }

    private ShoulderHandler() {
    }
}
