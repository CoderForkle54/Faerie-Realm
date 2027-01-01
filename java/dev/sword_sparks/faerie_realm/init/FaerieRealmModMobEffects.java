/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import dev.sword_sparks.faerie_realm.potion.EvergreenHealMobEffect;
import dev.sword_sparks.faerie_realm.FaerieRealmMod;

public class FaerieRealmModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, FaerieRealmMod.MODID);
	public static final RegistryObject<MobEffect> EVERGREEN_HEAL = REGISTRY.register("evergreen_heal", EvergreenHealMobEffect::new);
}