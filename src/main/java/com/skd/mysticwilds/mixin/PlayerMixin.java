package com.skd.mysticwilds.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Port of the original {@code mixins/MixinPlayer} (F4).
 *
 * <p>Reimplements vanilla {@code Player#removeEntitiesOnShoulder()} so that the beetle
 * ({@code mystic_wilds:beetle}) is never dropped from the shoulder, while every other shoulder
 * entity (e.g. parrots) keeps the vanilla behaviour: it is respawned and the slot cleared once the
 * carry timer has expired. The vanilla implementation is always cancelled; the replacement above
 * already runs it in full.</p>
 */
@Mixin(Player.class)
public abstract class PlayerMixin {
    @Shadow
    private long timeEntitySatOnShoulder;

    @Shadow
    protected abstract void respawnEntityOnShoulder(CompoundTag tag);

    @Shadow
    protected abstract void setShoulderEntityLeft(CompoundTag tag);

    @Shadow
    protected abstract void setShoulderEntityRight(CompoundTag tag);

    @Inject(method = "removeEntitiesOnShoulder", at = @At("HEAD"), cancellable = true)
    private void mysticwilds$keepBeetleOnShoulder(CallbackInfo ci) {
        Player player = (Player) (Object) this;

        if (this.timeEntitySatOnShoulder + 20L < player.level().getGameTime()) {
            CompoundTag leftTag = player.getShoulderEntityLeft();
            CompoundTag rightTag = player.getShoulderEntityRight();
            if (!leftTag.isEmpty() && !leftTag.getString("id").equals("mystic_wilds:beetle")) {
                this.respawnEntityOnShoulder(leftTag);
                this.setShoulderEntityLeft(new CompoundTag());
            }
            if (!rightTag.isEmpty() && !rightTag.getString("id").equals("mystic_wilds:beetle")) {
                this.respawnEntityOnShoulder(rightTag);
                this.setShoulderEntityRight(new CompoundTag());
            }
        }

        ci.cancel();
    }
}
