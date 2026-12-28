package com.skd.mysticwilds.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.EnderminiModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.EnderminiEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

public class EnderminiRenderer extends MobRenderer<EnderminiEntity, EnderminiModel<EnderminiEntity>> {
  private static final ResourceLocation ENDERMINI_TEXTURES =
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/endermini.png");
  private final Random rnd = new Random();

  public EnderminiRenderer(EntityRendererProvider.Context context) {
    super(context, new EnderminiModel<>(context.bakeLayer(ModelHolder.ENDERMINI)), 0.35F);
    this.addLayer(new EnderminiEyesLayer<>(this));
    this.addLayer(new HeldBlockLayer(this));
  }

  @NotNull
  @Override
  public Vec3 getRenderOffset(@NotNull EnderminiEntity entity, float partialTicks) {
    if (entity.isScreaming()) {
      return new Vec3(this.rnd.nextGaussian() * 0.02D, 0.0D, this.rnd.nextGaussian() * 0.02D);
    }
    return super.getRenderOffset(entity, partialTicks);
  }

  @Override
  public void render(@NotNull EnderminiEntity entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack,
                     @NotNull MultiBufferSource buffer, int packedLight) {
    BlockState blockstate = entity.getHeldBlockState();
    EnderminiModel<EnderminiEntity> endermanmodel = this.getModel();
    endermanmodel.carrying = blockstate != null;
    endermanmodel.creepy = entity.isScreaming();
    poseStack.pushPose();
    poseStack.scale(0.4F, 0.4F, 0.4F);
    super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    poseStack.popPose();
  }

  @NotNull
  @Override
  public ResourceLocation getTextureLocation(@NotNull EnderminiEntity entity) {
    return ENDERMINI_TEXTURES;
  }

  public static class HeldBlockLayer extends RenderLayer<EnderminiEntity, EnderminiModel<EnderminiEntity>> {
    public HeldBlockLayer(RenderLayerParent<EnderminiEntity, EnderminiModel<EnderminiEntity>> layerParent) {
      super(layerParent);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight,
                       @NotNull EnderminiEntity entity, float limbSwing, float limbSwingAmount, float partialTicks,
                       float ageInTicks, float netHeadYaw, float headPitch) {
      BlockState blockstate = entity.getHeldBlockState();
      if (blockstate != null) {
        poseStack.pushPose();
        poseStack.translate(0.0D, 0.6875D, -0.75D);
        poseStack.mulPose(Axis.XP.rotationDegrees(20.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(45.0F));
        poseStack.translate(0.25D, 0.1875D, 0.25D);
        poseStack.scale(-0.5F, -0.5F, 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(blockstate, poseStack, buffer, packedLight,
            OverlayTexture.NO_OVERLAY, ModelData.EMPTY, null);
        poseStack.popPose();
      }
    }
  }

  public static class EnderminiEyesLayer<T extends LivingEntity> extends EyesLayer<T, EnderminiModel<T>> {
    private static final RenderType SKIN = RenderType.eyes(
        ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/endermini_eyes.png"));

    public EnderminiEyesLayer(RenderLayerParent<T, EnderminiModel<T>> layerParent) {
      super(layerParent);
    }

    @Override
    public RenderType renderType() {
      return SKIN;
    }
  }
}
