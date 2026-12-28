package com.skd.mysticwilds.client.render;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.client.model.SproutModel;
import com.skd.mysticwilds.entity.SproutEntity;
import com.skd.mysticwilds.init.ModEntities;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SproutRenderer extends MobRenderer<SproutEntity, SproutModel> {
  public SproutRenderer(EntityRendererProvider.Context context) {
    super(context, new SproutModel(context.bakeLayer(ModelHolder.SPROUT)), 0.15F);
  }

  @Override
  @NotNull
  public ResourceLocation getTextureLocation(@NotNull SproutEntity entity) {
    if (entity.getType() == ModEntities.GREEN_SPROUT.get()) {
      return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/sprout_green.png");
    } else if (entity.getType() == ModEntities.TAN_SPROUT.get()) {
      return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/sprout_tan.png");
    } else if (entity.getType() == ModEntities.PURPLE_SPROUT.get()) {
      return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/sprout_purple.png");
    }
    return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/entity/sprout_red.png");
  }
}
