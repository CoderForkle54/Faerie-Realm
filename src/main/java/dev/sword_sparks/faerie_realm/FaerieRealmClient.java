package dev.sword_sparks.faerie_realm;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Faerie_Realm.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = Faerie_Realm.MOD_ID, value = Dist.CLIENT)
public class Faerie_RealmClient {
    //public Faerie_RealmClient(ModContainer container) {
      //  container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    //}

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        Faerie_Realm.LOGGER.debug("Faerie Realm client ready");
    }
}
