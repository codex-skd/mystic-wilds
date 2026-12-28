package com.skd.mysticwilds.item;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.config.ConfigManager;
import com.skd.mysticwilds.init.ModArmorMaterials;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;

import java.util.function.Consumer;

public class AntlerHatItem extends ArmorItem {
    public AntlerHatItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        ItemAttributeModifiers base = ArmorConfigHelper.applyArmorConfig(super.getDefaultAttributeModifiers(), "antler", this.getType());
        float bonus = ConfigManager.HAT_CONFIG == null ? 4.0F : ConfigManager.HAT_CONFIG.getAntlerHealthBonus();
        if (bonus != -1.0F) {
            base = base.withModifierAdded(Attributes.MAX_HEALTH,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "antler_hat_health_bonus"),
                            bonus, AttributeModifier.Operation.ADD_VALUE),
                    EquipmentSlotGroup.HEAD);
        }
        return base;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (level.isClientSide || !(entity instanceof Player player)) {
            return;
        }
        if (player.getItemBySlot(EquipmentSlot.HEAD) != stack) {
            return;
        }
        if (ConfigManager.HAT_CONFIG == null || ConfigManager.HAT_CONFIG.getAntlerFrequency() == -1) {
            return;
        }
        float thresholdConfig = ConfigManager.HAT_CONFIG.getAntlerThreshold();
        float threshold = thresholdConfig == -1 ? player.getMaxHealth() : player.getMaxHealth() - thresholdConfig;
        if (player.getHealth() < threshold && level.random.nextInt(ConfigManager.HAT_CONFIG.getAntlerFrequency()) == 0) {
            if (player.getEffect(MobEffects.REGENERATION) != null) {
                return;
            }
            player.heal(ConfigManager.HAT_CONFIG.getAntlerHealing());
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION,
                    ConfigManager.HAT_CONFIG.getAntlerRegenDuration(),
                    ConfigManager.HAT_CONFIG.getAntlerRegenAmplifier()));
            int damage = ConfigManager.HAT_CONFIG.getAntlerDamage();
            if (damage != -1) {
                stack.hurtAndBreak(damage, player, EquipmentSlot.HEAD);
            }
        }
    }

    @Override
    public ResourceLocation getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, ArmorMaterial.Layer layer, boolean innerModel) {
        return ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/models/armor/antler_hat.png");
    }

    @Override
    public void initializeClient(Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            consumer.accept(new com.skd.mysticwilds.client.model.armor.AntlerHatClientExtensions());
        }
    }
}
