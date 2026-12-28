package com.skd.mysticwilds.client.model.armor;

import com.skd.mysticwilds.MysticWilds;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public final class ModelLayers {
    public static final ModelLayerLocation ANTLER_ARMOR = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "antler_armor"), "main");
    public static final ModelLayerLocation BEETLE_ARMOR = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "beetle_armor"), "main");

    private ModelLayers() {
    }
}
