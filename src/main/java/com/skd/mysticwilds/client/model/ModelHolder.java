package com.skd.mysticwilds.client.model;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public final class ModelHolder {
  public static final ModelLayerLocation BEETLE =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "beetle"), "main");
  public static final ModelLayerLocation CLAM =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "clam"), "main");
  public static final ModelLayerLocation DEER =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "deer"), "main");
  public static final ModelLayerLocation DUCK =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "duck"), "main");
  public static final ModelLayerLocation ENDERMINI =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "endermini"), "main");
  public static final ModelLayerLocation FROG =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "frog"), "main");
  public static final ModelLayerLocation HELL_SPROUT =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "hell_sprout"), "main");
  public static final ModelLayerLocation LAVA_CAT =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "lava_cat"), "main");
  public static final ModelLayerLocation OWL =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "owl"), "main");
  public static final ModelLayerLocation SILKWORM =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "silkworm"), "main");
  public static final ModelLayerLocation FENNEC =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "fennec"), "main");
  public static final ModelLayerLocation SPROUT =
      new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "sprout"), "main");

  private ModelHolder() {
  }

  public static void init() {
  }
}
