package com.skd.mysticwilds.client.render.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.LavaCatModel;
import com.skd.mysticwilds.entity.LavaCatEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class LayerEyes<T extends LavaCatEntity> extends EyesLayer<T, LavaCatModel<T>> {
  private static final RenderType LAVA_EYES = AdditionalRenderTypes.getFullbrightEyes(
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/magma_cat_eyes.png"));
  private static final RenderType OBSIDIAN_EYES = AdditionalRenderTypes.getFullbrightEyes(
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/magma_cat_obsidian_eyes.png"));

  public LayerEyes(RenderLayerParent<T, LavaCatModel<T>> renderLayerParent) {
    super(renderLayerParent);
  }

  @Override
  public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight,
                     @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTicks,
                     float ageInTicks, float netHeadYaw, float headPitch) {
    VertexConsumer vertexConsumer = buffer.getBuffer(entity.getIsLava() ? LAVA_EYES : OBSIDIAN_EYES);
    this.getParentModel().renderToBuffer(poseStack, vertexConsumer, 15728640, OverlayTexture.NO_OVERLAY, -1);
  }

  @Override
  public RenderType renderType() {
    return LAVA_EYES;
  }
}
