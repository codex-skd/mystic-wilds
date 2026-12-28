package com.skd.mysticwilds.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.LavaCatModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.client.render.layers.LayerEyes;
import com.skd.mysticwilds.client.render.layers.LayerLava;
import com.skd.mysticwilds.entity.LavaCatEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class LavaCatRenderer extends MobRenderer<LavaCatEntity, LavaCatModel<LavaCatEntity>> {
  private static final ResourceLocation OBSIDIAN_KITTY =
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/magma_cat_eyes.png");

  public LavaCatRenderer(@NotNull EntityRendererProvider.Context context) {
    super(context, new LavaCatModel<>(context.bakeLayer(ModelHolder.LAVA_CAT)), 0.5F);
    this.addLayer(new LayerLava(this, context.getModelSet()));
    this.addLayer(new LayerEyes<>(this));
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull LavaCatEntity entity) {
    return OBSIDIAN_KITTY;
  }

  @Override
  protected void scale(@NotNull LavaCatEntity cat, PoseStack matrix, float tick) {
    super.scale(cat, matrix, tick);
    matrix.scale(0.9F, 0.9F, 0.9F);
  }
}
