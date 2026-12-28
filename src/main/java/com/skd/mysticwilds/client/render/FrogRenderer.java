package com.skd.mysticwilds.client.render;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.FrogModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.FrogEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class FrogRenderer extends MobRenderer<FrogEntity, FrogModel> {
  public FrogRenderer(@NotNull EntityRendererProvider.Context context) {
    super(context, new FrogModel(context.bakeLayer(ModelHolder.FROG)), 0.125F);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull FrogEntity entity) {
    return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID,
        "textures/entity/" + (entity.getId() % 2 == 0 ? "frog" : "toad") + ".png");
  }
}
