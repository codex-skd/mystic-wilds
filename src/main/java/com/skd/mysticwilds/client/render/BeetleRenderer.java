package com.skd.mysticwilds.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.BeetleModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.BeetleEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

/**
 * The original also initialised the armor model here. That part still depends on the deferred beetle
 * armor items and its model ({@code TODO(F3 armor)}); the shoulder layer now bakes its own model in
 * {@code ClientSetup}.
 */
public class BeetleRenderer extends MobRenderer<BeetleEntity, BeetleModel> {
  public BeetleRenderer(@NotNull EntityRendererProvider.Context context) {
    super(context, new BeetleModel(context.bakeLayer(ModelHolder.BEETLE)), 0.05F);
  }

  @Override
  protected void scale(BeetleEntity entity, PoseStack matrix, float partialTickTime) {
    matrix.scale(0.45F, 0.45F, 0.45F);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull BeetleEntity entity) {
    return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/beetle_blue.png");
  }
}
