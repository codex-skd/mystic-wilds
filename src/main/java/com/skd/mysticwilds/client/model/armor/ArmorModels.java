package com.skd.mysticwilds.client.model.armor;

import com.skd.mysticwilds.item.AntlerHatItem;
import com.skd.mysticwilds.item.BeetleArmorItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;
import java.util.EnumMap;

public final class ArmorModels {
    private static AntlerHatModel antlerModel;
    private static EnumMap<EquipmentSlot, BeetleArmorModel> beetleModels;

    private ArmorModels() {
    }

    public static void bake(EntityModelSet models) {
        antlerModel = new AntlerHatModel(models.bakeLayer(ModelLayers.ANTLER_ARMOR));
        beetleModels = new EnumMap<>(EquipmentSlot.class);
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            beetleModels.put(slot, new BeetleArmorModel(models.bakeLayer(ModelLayers.BEETLE_ARMOR), slot));
        }
    }

    @Nullable
    public static HumanoidModel<LivingEntity> getModel(ItemStack stack) {
        if (stack.getItem() instanceof AntlerHatItem) {
            return antlerModel;
        } else if (stack.getItem() instanceof BeetleArmorItem armor) {
            return beetleModels == null ? null : beetleModels.get(armor.getEquipmentSlot());
        }
        return null;
    }
}
