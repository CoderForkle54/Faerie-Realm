/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.client.renderer.Sheets;

import java.util.Set;
import java.util.HashSet;
import java.util.Collections;

import dev.sword_sparks.faerie_realm.mixin.BlockEntityTypeAccessor;
import dev.sword_sparks.faerie_realm.block.*;
import dev.sword_sparks.faerie_realm.FaerieRealmMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class FaerieRealmModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, FaerieRealmMod.MODID);
	public static final RegistryObject<Block> FAERIE_REALM_PORTAL;
	public static final RegistryObject<Block> SACRED_STONE;
	public static final RegistryObject<Block> SACRED_COBBLESTONE;
	public static final RegistryObject<Block> WHISPERING_LOG;
	public static final RegistryObject<Block> WHISPERING_WOOD;
	public static final RegistryObject<Block> STRIPPED_WHISPERING_LOG;
	public static final RegistryObject<Block> STRIPPED_WHISPERING_WOOD;
	public static final RegistryObject<Block> WHISPERING_PLANKS;
	public static final RegistryObject<Block> WHISPERING_LEAVES;
	public static final RegistryObject<Block> WHISPERING_STAIRS;
	public static final RegistryObject<Block> WHISPERING_SLAB;
	public static final RegistryObject<Block> WHISPERING_FENCE;
	public static final RegistryObject<Block> WHISPERING_FENCE_GATE;
	public static final RegistryObject<Block> WHISPERING_DOOR;
	public static final RegistryObject<Block> WHISPERING_TRAPDOOR;
	public static final RegistryObject<Block> WHISPERING_PRESSURE_PLATE;
	public static final RegistryObject<Block> WHISPERING_BUTTON;
	public static final RegistryObject<Block> WHISPERING_SIGN;
	public static final RegistryObject<Block> WHISPERING_WALL_SIGN;
	public static final RegistryObject<Block> WHISPERING_HANGING_SIGN;
	public static final RegistryObject<Block> WHISPERING_WALL_HANGING_SIGN;
	public static final RegistryObject<Block> EMERALDTIDE_STONE;
	public static final RegistryObject<Block> EMERALDTIDE_STONE_STAIRS;
	public static final RegistryObject<Block> EMERALDTIDE_STONE_WALL;
	static {
		FAERIE_REALM_PORTAL = REGISTRY.register("faerie_realm_portal", FaerieRealmPortalBlock::new);
		SACRED_STONE = REGISTRY.register("sacred_stone", SacredStoneBlock::new);
		SACRED_COBBLESTONE = REGISTRY.register("sacred_cobblestone", SacredCobblestoneBlock::new);
		WHISPERING_LOG = REGISTRY.register("whispering_log", WhisperingLogBlock::new);
		WHISPERING_WOOD = REGISTRY.register("whispering_wood", WhisperingWoodBlock::new);
		STRIPPED_WHISPERING_LOG = REGISTRY.register("stripped_whispering_log", StrippedWhisperingLogBlock::new);
		STRIPPED_WHISPERING_WOOD = REGISTRY.register("stripped_whispering_wood", StrippedWhisperingWoodBlock::new);
		WHISPERING_PLANKS = REGISTRY.register("whispering_planks", WhisperingPlanksBlock::new);
		WHISPERING_LEAVES = REGISTRY.register("whispering_leaves", WhisperingLeavesBlock::new);
		WHISPERING_STAIRS = REGISTRY.register("whispering_stairs", WhisperingStairsBlock::new);
		WHISPERING_SLAB = REGISTRY.register("whispering_slab", WhisperingSlabBlock::new);
		WHISPERING_FENCE = REGISTRY.register("whispering_fence", WhisperingFenceBlock::new);
		WHISPERING_FENCE_GATE = REGISTRY.register("whispering_fence_gate", WhisperingFenceGateBlock::new);
		WHISPERING_DOOR = REGISTRY.register("whispering_door", WhisperingDoorBlock::new);
		WHISPERING_TRAPDOOR = REGISTRY.register("whispering_trapdoor", WhisperingTrapdoorBlock::new);
		WHISPERING_PRESSURE_PLATE = REGISTRY.register("whispering_pressure_plate", WhisperingPressurePlateBlock::new);
		WHISPERING_BUTTON = REGISTRY.register("whispering_button", WhisperingButtonBlock::new);
		WHISPERING_SIGN = REGISTRY.register("whispering_sign", WhisperingSignBlock::new);
		WHISPERING_WALL_SIGN = REGISTRY.register("whispering_wall_sign", WhisperingWallSignBlock::new);
		WHISPERING_HANGING_SIGN = REGISTRY.register("whispering_hanging_sign", WhisperingHangingSignBlock::new);
		WHISPERING_WALL_HANGING_SIGN = REGISTRY.register("whispering_wall_hanging_sign", WhisperingWallHangingSignBlock::new);
		EMERALDTIDE_STONE = REGISTRY.register("emeraldtide_stone", EmeraldideStoneBlock::new);
		EMERALDTIDE_STONE_STAIRS = REGISTRY.register("emeraldtide_stone_stairs", EmeraldideStoneStairsBlock::new);
		EMERALDTIDE_STONE_WALL = REGISTRY.register("emeraldtide_stone_wall", EmeraldtideStoneWallBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class BlocksClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			Sheets.addWoodType(FaerieRealmModWoodTypes.WHISPERING_SIGN_WOOD_TYPE);
			Sheets.addWoodType(FaerieRealmModWoodTypes.WHISPERING_HANGING_SIGN_WOOD_TYPE);
		}
	}

	@SubscribeEvent
	public static void registerSigns(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			modify(BlockEntityType.SIGN, WHISPERING_SIGN.get(), WHISPERING_WALL_SIGN.get());
			modify(BlockEntityType.HANGING_SIGN, WHISPERING_HANGING_SIGN.get(), WHISPERING_WALL_HANGING_SIGN.get());
		});
	}

	private static void modify(BlockEntityType<?> blockEntityType, Block... blocksToAdd) {
		Set<Block> currentValidBlocks = new HashSet<>(Collections.unmodifiableSet(((BlockEntityTypeAccessor) blockEntityType).getValidBlocks()));
		for (Block block : blocksToAdd)
			currentValidBlocks.add(block);
		((BlockEntityTypeAccessor) blockEntityType).setValidBlocks(currentValidBlocks);
	}
}