package com.skd.mysticwilds.client.render;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.FennecModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.FennecEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class FennecRenderer extends MobRenderer<FennecEntity, FennecModel> {
  public FennecRenderer(@NotNull EntityRendererProvider.Context context) {
    super(context, new FennecModel(context.bakeLayer(ModelHolder.FENNEC)), 0.25F);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull FennecEntity entity) {
    return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/fennec.png");
  }
}
