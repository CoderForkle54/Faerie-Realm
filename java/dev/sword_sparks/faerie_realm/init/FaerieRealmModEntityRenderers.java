/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import dev.sword_sparks.faerie_realm.client.renderer.FaerieRealmModBoatRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class FaerieRealmModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(FaerieRealmModEntities.FAERIEREALMMOD_BOAT.get(), context -> new FaerieRealmModBoatRenderer(context, false));
		event.registerEntityRenderer(FaerieRealmModEntities.FAERIEREALMMOD_CHEST_BOAT.get(), context -> new FaerieRealmModBoatRenderer(context, true));
	}
}