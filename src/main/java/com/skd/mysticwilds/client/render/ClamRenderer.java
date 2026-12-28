package com.skd.mysticwilds.client.render;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.ClamModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.entity.ClamEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class ClamRenderer extends MobRenderer<ClamEntity, ClamModel> {
  public ClamRenderer(EntityRendererProvider.Context context) {
    super(context, new ClamModel(context.bakeLayer(ModelHolder.CLAM)), 0.5F);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull ClamEntity entity) {
    return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/clam.png");
  }
}
