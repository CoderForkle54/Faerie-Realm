package dev.sword_sparks.faerie_realm;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = FaerieRealm.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class FaerieRealmClient {

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        FaerieRealm.LOGGER.debug("Faerie Realm client ready");
    }
}
