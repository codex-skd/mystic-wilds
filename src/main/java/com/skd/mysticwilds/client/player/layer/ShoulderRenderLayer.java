package com.skd.mysticwilds.client.player.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.mysticwilds.api.Capabilities;
import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import com.skd.mysticwilds.client.model.ModelState;
import com.skd.mysticwilds.client.model.ShoulderRidingModel;
import com.skd.mysticwilds.init.ModEntities;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.Nullable;

/**
 * Port of the original {@code client/player/layer/ShoulderRenderLayer}. The carried animal is read
 * from the capability (synced by {@code ShoulderRide}) and rendered on top of the player model.
 */
@SuppressWarnings("rawtypes")
public class ShoulderRenderLayer<T extends Player> extends RenderLayer<T, PlayerModel<T>> {
    public static ShoulderRidingModel<?> beetleModel;

    public ShoulderRenderLayer(RenderLayerParent<T, PlayerModel<T>> parent) {
        super(parent);
    }

    @Nullable
    public ShoulderRidingModel<?> getModelFor(EntityType<?> type) {
        if (type == ModEntities.BEETLE.get()) {
            return beetleModel;
        }
        return null;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T livingEntity,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        LazyOptional<IPlayerShoulderCapability> lazyCap = livingEntity.getCapability(Capabilities.PLAYER_SHOULDER);
        if (!lazyCap.isPresent()) {
            return;
        }

        IPlayerShoulderCapability cap = lazyCap.orElseThrow(IllegalStateException::new);
        ShoulderRidingModel<?> model = getModelFor(cap.getEntityType());
        if (model == null) {
            return;
        }

        poseStack.pushPose();
        poseStack.translate(0.375D, livingEntity.isCrouching() ? -0.7D : -0.89D, 0.0D);
        poseStack.scale(0.6F, 0.6F, 0.6F);
        VertexConsumer vertex = buffer.getBuffer(model.renderType(model.getTexture(ModelState.SHOULDER)));
        model.renderOnShoulder(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY,
                limbSwing, limbSwingAmount, netHeadYaw, headPitch, livingEntity.tickCount);
        poseStack.popPose();
    }
}
