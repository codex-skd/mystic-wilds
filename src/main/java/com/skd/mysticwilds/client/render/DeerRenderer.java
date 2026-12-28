package com.skd.mysticwilds.client.render;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.DeerModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.DeerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class DeerRenderer extends MobRenderer<DeerEntity, DeerModel> {
  public DeerRenderer(@NotNull EntityRendererProvider.Context context) {
    super(context, new DeerModel(context.bakeLayer(ModelHolder.DEER)), 0.35F);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull DeerEntity entity) {
    if (entity.getId() % 20 == 0) {
      return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/rudolph.png");
    }
    return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/deer.png");
  }
}
