package com.skd.mysticwilds.client.render;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.HellSproutModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.HellSproutEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class HellSproutRenderer extends MobRenderer<HellSproutEntity, HellSproutModel> {
  public static final ResourceLocation TEXTURE =
      ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/sprout_hell.png");

  public HellSproutRenderer(EntityRendererProvider.Context context) {
    super(context, new HellSproutModel(context.bakeLayer(ModelHolder.HELL_SPROUT)), 0.15F);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull HellSproutEntity entity) {
    return TEXTURE;
  }
}
