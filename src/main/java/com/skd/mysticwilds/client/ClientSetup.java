package com.skd.mysticwilds.client;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.client.model.BeetleModel;
import com.skd.mysticwilds.client.model.ClamModel;
import com.skd.mysticwilds.client.model.DeerModel;
import com.skd.mysticwilds.client.model.DuckModel;
import com.skd.mysticwilds.client.model.FennecModel;
import com.skd.mysticwilds.client.model.FrogModel;
import com.skd.mysticwilds.client.model.HellSproutModel;
import com.skd.mysticwilds.client.model.LavaCatModel;
import com.skd.mysticwilds.client.model.ModelHolder;
import com.skd.mysticwilds.client.model.OwlModel;
import com.skd.mysticwilds.client.model.SilkwormModel;
import com.skd.mysticwilds.client.model.SproutModel;
import com.skd.mysticwilds.client.model.armor.AntlerHatModel;
import com.skd.mysticwilds.client.model.armor.BeetleArmorModel;
import com.skd.mysticwilds.client.model.armor.ModelLayers;
import com.skd.mysticwilds.client.network.ShoulderRideClientHandler;
import com.skd.mysticwilds.client.player.layer.ShoulderRenderLayer;
import com.skd.mysticwilds.client.render.BeetleRenderer;
import com.skd.mysticwilds.client.render.ClamRenderer;
import com.skd.mysticwilds.client.render.DeerRenderer;
import com.skd.mysticwilds.client.render.DuckRenderer;
import com.skd.mysticwilds.client.render.EnderminiRenderer;
import com.skd.mysticwilds.client.render.FennecRenderer;
import com.skd.mysticwilds.client.render.FrogRenderer;
import com.skd.mysticwilds.client.render.HellSproutRenderer;
import com.skd.mysticwilds.client.render.LavaCatRenderer;
import com.skd.mysticwilds.client.render.OwlRenderer;
import com.skd.mysticwilds.client.render.SilkwormRenderer;
import com.skd.mysticwilds.client.render.SproutRenderer;
import com.skd.mysticwilds.client.model.armor.AntlerHatClientExtensions;
import com.skd.mysticwilds.client.model.armor.BeetleArmorClientExtensions;
import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.init.ModItems;
import com.skd.mysticwilds.network.ShoulderRide;
import net.minecraft.client.model.EndermanModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

/**
 * Client-only renderer and model-layer registration. The whole class is annotated with
 * {@link Dist#CLIENT}, so Forge never loads it on a dedicated server, and the entity registry
 * objects are only resolved inside the event callbacks (never from a static initializer).
 */
@EventBusSubscriber(modid = MysticWilds.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
  private ClientSetup() {
  }

  @SubscribeEvent
  public static void onClientSetup(FMLClientSetupEvent event) {
    event.enqueueWork(() -> ShoulderRide.setClientHandler(ShoulderRideClientHandler::handle));
  }

  @SubscribeEvent
  public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
    event.registerLayerDefinition(ModelHolder.BEETLE, BeetleModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.CLAM, ClamModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.DEER, DeerModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.DUCK, DuckModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.ENDERMINI, EndermanModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.FROG, FrogModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.HELL_SPROUT, HellSproutModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.LAVA_CAT, LavaCatModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.OWL, OwlModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.SILKWORM, SilkwormModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.FENNEC, FennecModel::createBodyLayer);
    event.registerLayerDefinition(ModelHolder.SPROUT, SproutModel::createBodyLayer);
    event.registerLayerDefinition(ModelLayers.ANTLER_ARMOR, AntlerHatModel::createBodyLayer);
    event.registerLayerDefinition(ModelLayers.BEETLE_ARMOR, BeetleArmorModel::createBodyLayer);
  }

    @SubscribeEvent
    @SuppressWarnings("unchecked")
    public static void registerLayers(EntityRenderersEvent.AddLayers event) {
        ShoulderRenderLayer.beetleModel = new BeetleModel(event.getContext().bakeLayer(ModelHolder.BEETLE));
        com.skd.mysticwilds.client.model.armor.ArmorModels.bake(event.getContext().getModelSet());
        com.skd.mysticwilds.client.player.event.RenderArmEventHandler.init(event.getContext().getModelSet());
        for (PlayerSkin.Model skin : event.getSkins()) {
            EntityRenderer<? extends Player> renderer = event.getSkin(skin);
            if (renderer instanceof LivingEntityRenderer<?, ?> livingRenderer) {
                LivingEntityRenderer<Player, PlayerModel<Player>> skinRenderer =
                        (LivingEntityRenderer<Player, PlayerModel<Player>>) livingRenderer;
                skinRenderer.addLayer(new ShoulderRenderLayer<>(skinRenderer));
            }
        }
    }

  @SubscribeEvent
  public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
    event.registerItem(new AntlerHatClientExtensions(), ModItems.ANTLER_HAT.get());
    event.registerItem(new BeetleArmorClientExtensions(), ModItems.BEETLE_HELMET.get(), ModItems.BEETLE_CHESTPLATE.get(), ModItems.BEETLE_LEGGINGS.get(), ModItems.BEETLE_BOOTS.get());
  }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
    event.registerEntityRenderer(ModEntities.BEETLE.get(), BeetleRenderer::new);
    event.registerEntityRenderer(ModEntities.CLAM.get(), ClamRenderer::new);
    event.registerEntityRenderer(ModEntities.DEER.get(), DeerRenderer::new);
    event.registerEntityRenderer(ModEntities.DUCK.get(), DuckRenderer::new);
    event.registerEntityRenderer(ModEntities.ENDERMINI.get(), EnderminiRenderer::new);
    event.registerEntityRenderer(ModEntities.FROG.get(), FrogRenderer::new);
    event.registerEntityRenderer(ModEntities.HELL_SPROUT.get(), HellSproutRenderer::new);
    event.registerEntityRenderer(ModEntities.LAVA_CAT.get(), LavaCatRenderer::new);
    event.registerEntityRenderer(ModEntities.OWL.get(), OwlRenderer::new);
    event.registerEntityRenderer(ModEntities.SILKWORM.get(), SilkwormRenderer::new);
    event.registerEntityRenderer(ModEntities.FENNEC.get(), FennecRenderer::new);
    event.registerEntityRenderer(ModEntities.GREEN_SPROUT.get(), SproutRenderer::new);
    event.registerEntityRenderer(ModEntities.TAN_SPROUT.get(), SproutRenderer::new);
    event.registerEntityRenderer(ModEntities.RED_SPROUT.get(), SproutRenderer::new);
    event.registerEntityRenderer(ModEntities.PURPLE_SPROUT.get(), SproutRenderer::new);
  }
}
