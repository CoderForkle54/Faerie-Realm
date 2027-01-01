/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.enchantment.Enchantment;

import dev.sword_sparks.faerie_realm.enchantment.WingsofSpeedEnchantment;
import dev.sword_sparks.faerie_realm.FaerieRealmMod;

public class FaerieRealmModEnchantments {
	public static final DeferredRegister<Enchantment> REGISTRY = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, FaerieRealmMod.MODID);
	public static final RegistryObject<Enchantment> WINGSOF_SPEED = REGISTRY.register("wingsof_speed", WingsofSpeedEnchantment::new);
}