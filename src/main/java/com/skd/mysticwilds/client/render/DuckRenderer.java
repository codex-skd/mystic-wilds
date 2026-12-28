package com.skd.mysticwilds.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.DuckModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.DuckEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class DuckRenderer extends MobRenderer<DuckEntity, DuckModel> {
  public DuckRenderer(@NotNull EntityRendererProvider.Context context) {
    super(context, new DuckModel(context.bakeLayer(ModelHolder.DUCK)), 0.05F);
  }

  @Override
  protected void scale(DuckEntity entity, PoseStack matrix, float partialTickTime) {
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull DuckEntity entity) {
    return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/duck.png");
  }

  @Override
  protected float getBob(DuckEntity entity, float partialTicks) {
    if (entity.isInWater()) {
      return 0F;
    }
    float f = Mth.lerp(partialTicks, entity.oFlap, entity.flap);
    float f1 = Mth.lerp(partialTicks, entity.oFlapSpeed, entity.flapSpeed);
    return (Mth.sin(f) + 1.0F) * f1;
  }
}
