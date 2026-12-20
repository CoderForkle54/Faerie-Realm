package dev.sword_sparks.faerie_realm.registry;

import dev.sword_sparks.faerie_realm.FaerieRealm;
import dev.sword_sparks.faerie_realm.effect.EvergreenHealEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FaerieRealmModEffects {

    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, FaerieRealm.MOD_ID);

    public static final RegistryObject<MobEffect> EVERGREEN_HEAL =
            EFFECTS.register("evergreen_heal", EvergreenHealEffect::new);
}