package dev.sword_sparks.faerie_realm.client;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import dev.sword_sparks.faerie_realm.init.FaerieRealmModEntities;
import dev.sword_sparks.faerie_realm.client.renderer.UndeadCelticWarriorRenderer;
import dev.sword_sparks.faerie_realm.FaerieRealmMod;

@Mod.EventBusSubscriber(modid = FaerieRealmMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class AnimatedEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(FaerieRealmModEntities.UNDEAD_CELTIC_WARRIOR.get(), UndeadCelticWarriorRenderer::new);
	}
}