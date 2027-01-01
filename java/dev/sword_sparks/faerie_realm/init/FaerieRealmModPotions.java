/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;

import dev.sword_sparks.faerie_realm.FaerieRealmMod;

public class FaerieRealmModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(ForgeRegistries.POTIONS, FaerieRealmMod.MODID);
	public static final RegistryObject<Potion> EVERGREEN_HEALING_ELIXER = REGISTRY.register("evergreen_healing_elixer", () -> new Potion(new MobEffectInstance(FaerieRealmModMobEffects.EVERGREEN_HEAL.get(), 3600, 2, false, true)));
}