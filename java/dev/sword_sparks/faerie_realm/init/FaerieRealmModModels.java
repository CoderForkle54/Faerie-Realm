/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.BoatModel;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class FaerieRealmModModels {
	public static final ModelLayerLocation WHISPERING_BOAT_LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("faerie_realm:boat/whispering_boat"), "main");
	public static final ModelLayerLocation WHISPERING_CHEST_BOAT_LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("faerie_realm:chest_boat/whispering_chest_boat"), "main");

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(WHISPERING_BOAT_LAYER_LOCATION, BoatModel::createBodyModel);
		event.registerLayerDefinition(WHISPERING_CHEST_BOAT_LAYER_LOCATION, ChestBoatModel::createBodyModel);
	}
}