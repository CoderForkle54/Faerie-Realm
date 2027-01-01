package dev.sword_sparks.faerie_realm.registry;

import dev.sword_sparks.faerie_realm.FaerieRealm;
import dev.sword_sparks.faerie_realm.item.EvergreenTonicItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FaerieRealmModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final RegistryObject<Item> EVERGREEN_TONIC =
            ITEMS.register("evergreen_tonic", EvergreenTonic::new);
}
