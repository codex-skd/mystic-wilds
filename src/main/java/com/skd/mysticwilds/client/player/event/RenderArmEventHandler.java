package com.skd.mysticwilds.client.player.event;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.armor.BeetleArmorModel;
import com.skd.mysticwilds.client.model.armor.ModelLayers;
import com.skd.mysticwilds.init.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderArmEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MysticWilds.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class RenderArmEventHandler {
    private static final ResourceLocation BEETLE_TEXTURE = ResourceLocation.fromNamespaceAndPath(MysticWilds.MODID, "textures/models/armor/beetle_armor.png");
    private static BeetleArmorModel chestModel;

    private RenderArmEventHandler() {
    }

    public static void init(EntityModelSet models) {
        chestModel = new BeetleArmorModel(models.bakeLayer(ModelLayers.BEETLE_ARMOR), EquipmentSlot.CHEST);
    }

    @SubscribeEvent
    public static void renderArm(RenderArmEvent event) {
        Player player = event.getPlayer();
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (chest.isEmpty() || !chest.is(ModItems.BEETLE_CHESTPLATE.get())) {
            return;
        }
        if (chestModel == null) {
            init(Minecraft.getInstance().getEntityModels());
        }
        if (chestModel == null) {
            return;
        }
        event.setCanceled(true);
        HumanoidArm arm = event.getArm();
        chestModel.attackTime = 0.0F;
        chestModel.crouching = false;
        chestModel.swimAmount = 0.0F;
        chestModel.setupAnim(player, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        var buffer = event.getMultiBufferSource().getBuffer(RenderType.entityCutoutNoCull(BEETLE_TEXTURE));
        if (arm == HumanoidArm.RIGHT) {
            chestModel.rightArm.xRot = 0.0F;
            chestModel.rightArm.render(event.getPoseStack(), buffer, event.getPackedLight(), OverlayTexture.NO_OVERLAY);
        } else {
            chestModel.leftArm.xRot = 0.0F;
            chestModel.leftArm.render(event.getPoseStack(), buffer, event.getPackedLight(), OverlayTexture.NO_OVERLAY);
        }
    }
}
