/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import dev.sword_sparks.faerie_realm.entity.UndeadCelticWarriorEntity;
import dev.sword_sparks.faerie_realm.entity.FaerieRealmModChestBoat;
import dev.sword_sparks.faerie_realm.entity.FaerieRealmModBoat;
import dev.sword_sparks.faerie_realm.FaerieRealmMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class FaerieRealmModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, FaerieRealmMod.MODID);
	public static final RegistryObject<EntityType<UndeadCelticWarriorEntity>> UNDEAD_CELTIC_WARRIOR = register("undead_celtic_warrior", EntityType.Builder.<UndeadCelticWarriorEntity>of(UndeadCelticWarriorEntity::new, MobCategory.MONSTER)
			.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(UndeadCelticWarriorEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<FaerieRealmModBoat>> FAERIEREALMMOD_BOAT = register("boat", EntityType.Builder.<FaerieRealmModBoat>of(FaerieRealmModBoat::new, MobCategory.MISC).sized(1.375f, 0.5625f).clientTrackingRange(10));
	public static final RegistryObject<EntityType<FaerieRealmModChestBoat>> FAERIEREALMMOD_CHEST_BOAT = register("chest_boat",
			EntityType.Builder.<FaerieRealmModChestBoat>of(FaerieRealmModChestBoat::new, MobCategory.MISC).sized(1.375f, 0.5625f).clientTrackingRange(10));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			UndeadCelticWarriorEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(UNDEAD_CELTIC_WARRIOR.get(), UndeadCelticWarriorEntity.createAttributes().build());
	}
}