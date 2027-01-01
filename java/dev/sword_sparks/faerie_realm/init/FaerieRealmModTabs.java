/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import dev.sword_sparks.faerie_realm.FaerieRealmMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class FaerieRealmModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FaerieRealmMod.MODID);
	public static final RegistryObject<CreativeModeTab> FAERIE_REALM_ITEMS = REGISTRY.register("faerie_realm_items",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.faerie_realm.faerie_realm_items")).icon(() -> new ItemStack(FaerieRealmModItems.FAERIE_REALM.get())).displayItems((parameters, tabData) -> {
				tabData.accept(FaerieRealmModItems.FAERIE_REALM.get());
				tabData.accept(FaerieRealmModItems.FAERIE_DUST.get());
				tabData.accept(FaerieRealmModItems.WHISPERING_BOAT.get());
				tabData.accept(FaerieRealmModItems.WHISPERING_CHEST_BOAT.get());
				tabData.accept(FaerieRealmModItems.UNDEAD_CELTIC_WARRIOR_SPAWN_EGG.get());
			}).build());
	public static final RegistryObject<CreativeModeTab> FAERIE_REALM_BLOCKS = REGISTRY.register("faerie_realm_blocks",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.faerie_realm.faerie_realm_blocks")).icon(() -> new ItemStack(FaerieRealmModBlocks.SACRED_STONE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(FaerieRealmModBlocks.SACRED_STONE.get().asItem());
				tabData.accept(FaerieRealmModBlocks.SACRED_COBBLESTONE.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_LOG.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_WOOD.get().asItem());
				tabData.accept(FaerieRealmModBlocks.STRIPPED_WHISPERING_LOG.get().asItem());
				tabData.accept(FaerieRealmModBlocks.STRIPPED_WHISPERING_WOOD.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_PLANKS.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_LEAVES.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_STAIRS.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_SLAB.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_FENCE.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_FENCE_GATE.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_DOOR.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_TRAPDOOR.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_PRESSURE_PLATE.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_BUTTON.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_SIGN.get().asItem());
				tabData.accept(FaerieRealmModBlocks.WHISPERING_HANGING_SIGN.get().asItem());
				tabData.accept(FaerieRealmModBlocks.EMERALDTIDE_STONE.get().asItem());
				tabData.accept(FaerieRealmModBlocks.EMERALDTIDE_STONE_STAIRS.get().asItem());
				tabData.accept(FaerieRealmModBlocks.EMERALDTIDE_STONE_WALL.get().asItem());
			}).withTabsBefore(FAERIE_REALM_ITEMS.getId()).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(FaerieRealmModItems.FAERIE_REALM.get());
			tabData.accept(FaerieRealmModItems.WHISPERING_BOAT.get());
			tabData.accept(FaerieRealmModItems.WHISPERING_CHEST_BOAT.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(FaerieRealmModBlocks.SACRED_STONE.get().asItem());
			tabData.accept(FaerieRealmModBlocks.SACRED_COBBLESTONE.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_LOG.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_WOOD.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_LEAVES.get().asItem());
			tabData.accept(FaerieRealmModBlocks.EMERALDTIDE_STONE.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(FaerieRealmModItems.FAERIE_DUST.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(FaerieRealmModBlocks.WHISPERING_LOG.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_WOOD.get().asItem());
			tabData.accept(FaerieRealmModBlocks.STRIPPED_WHISPERING_LOG.get().asItem());
			tabData.accept(FaerieRealmModBlocks.STRIPPED_WHISPERING_WOOD.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_PLANKS.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_STAIRS.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_SLAB.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_FENCE.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_FENCE_GATE.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_DOOR.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_TRAPDOOR.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_PRESSURE_PLATE.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_BUTTON.get().asItem());
			tabData.accept(FaerieRealmModBlocks.EMERALDTIDE_STONE_STAIRS.get().asItem());
			tabData.accept(FaerieRealmModBlocks.EMERALDTIDE_STONE_WALL.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(FaerieRealmModBlocks.WHISPERING_SIGN.get().asItem());
			tabData.accept(FaerieRealmModBlocks.WHISPERING_HANGING_SIGN.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(FaerieRealmModItems.UNDEAD_CELTIC_WARRIOR_SPAWN_EGG.get());
		}
	}
}