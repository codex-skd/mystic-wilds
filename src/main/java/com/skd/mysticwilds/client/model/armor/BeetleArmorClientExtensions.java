package com.skd.mysticwilds.client.model.armor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class BeetleArmorClientExtensions implements IClientItemExtensions {
    @Override
    @SuppressWarnings({"rawtypes", "unchecked"})
    public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
        if (ArmorModels.getModel(itemStack) == null) {
            ArmorModels.bake(Minecraft.getInstance().getEntityModels());
        }
        HumanoidModel<?> model = ArmorModels.getModel(itemStack);
        if (model == null) {
            return original;
        }
        ((HumanoidModel) model).setupAnim(livingEntity, 0.0F, 0.0F, livingEntity.tickCount, 0.0F, 0.0F);
        return model;
    }
}
