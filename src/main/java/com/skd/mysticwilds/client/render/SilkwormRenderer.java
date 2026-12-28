package com.skd.mysticwilds.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.client.model.SilkwormModel;
import com.skd.mysticwilds.entity.SilkwormEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SilkwormRenderer extends MobRenderer<SilkwormEntity, SilkwormModel> {
  private static final ResourceLocation SILKWORM_TEXTURE =
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/silkworm.png");

  public SilkwormRenderer(EntityRendererProvider.Context context) {
    super(context, new SilkwormModel(context.bakeLayer(ModelHolder.SILKWORM)), 0.15F);
  }

  @Override
  protected void scale(SilkwormEntity entity, PoseStack matrix, float partialTickTime) {
    float scale = entity.getSize() / 120.0F;
    if (entity.isBaby()) {
      scale = -0.2F;
    }
    matrix.scale(0.4F + scale, 0.6F + scale, 1F + scale);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull SilkwormEntity entity) {
    return SILKWORM_TEXTURE;
  }
}
