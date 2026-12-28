package com.skd.mysticwilds.client.render;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.client.model.OwlModel;
import com.skd.mysticwilds.entity.OwlEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class OwlRenderer extends MobRenderer<OwlEntity, OwlModel> {
  public OwlRenderer(@NotNull EntityRendererProvider.Context context) {
    super(context, new OwlModel(context.bakeLayer(ModelHolder.OWL)), 0.25F);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull OwlEntity entity) {
    return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/owl.png");
  }
}
