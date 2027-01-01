package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.api.distmarker.Dist;

import dev.sword_sparks.faerie_realm.entity.UndeadCelticWarriorEntity;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class EntityAnimationFactory {
	@SubscribeEvent
	public static void onEntityTick(LivingEvent.LivingTickEvent event) {
		if (event != null && event.getEntity() != null) {
			if (event.getEntity() instanceof UndeadCelticWarriorEntity syncable) {
				String animation = syncable.getSyncedAnimation();
				if (!animation.equals("undefined")) {
					syncable.getEntityData().set(UndeadCelticWarriorEntity.ANIMATION, "undefined");
					syncable.animationprocedure = animation;
				}
			}
		}
	}
}