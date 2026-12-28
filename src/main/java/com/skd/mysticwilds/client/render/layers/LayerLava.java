package com.skd.mysticwilds.client.render.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.LavaCatModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.LavaCatEntity;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class LayerLava extends RenderLayer<LavaCatEntity, LavaCatModel<LavaCatEntity>> {
  private static final ResourceLocation MAGMA_TEXTURE =
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/magma_cat_magma.png");
  private static final ResourceLocation OBSIDIAN_TEXTURE =
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/magma_cat_obsidian.png");

  private final LavaCatModel<LavaCatEntity> mainModel;

  public LayerLava(RenderLayerParent<LavaCatEntity, LavaCatModel<LavaCatEntity>> renderer, EntityModelSet modelSet) {
    super(renderer);
    this.mainModel = new LavaCatModel<>(modelSet.bakeLayer(ModelHolder.LAVA_CAT));
  }

  @Override
  public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight,
                     @NotNull LavaCatEntity entity, float limbSwing, float limbSwingAmount, float partialTicks,
                     float ageInTicks, float netHeadYaw, float headPitch) {
    if (entity.getIsLava()) {
      float f = (float) entity.tickCount + partialTicks;
      mainModel.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
      this.getParentModel().copyPropertiesTo(mainModel);
      VertexConsumer vertexConsumer = buffer.getBuffer(AdditionalRenderTypes.getFullbrightLayer(MAGMA_TEXTURE, 0, -f * 0.003F));
      mainModel.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
      mainModel.renderToBuffer(poseStack, vertexConsumer, 15728640, OverlayTexture.NO_OVERLAY, -1);
    } else {
      mainModel.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
      this.getParentModel().copyPropertiesTo(mainModel);
      VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entitySolid(OBSIDIAN_TEXTURE));
      mainModel.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
      mainModel.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 0xFF808080);
    }
  }
}
