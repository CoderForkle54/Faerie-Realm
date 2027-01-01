/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.ForgeSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.BlockItem;

import dev.sword_sparks.faerie_realm.item.FaerieRealmModBoatItem;
import dev.sword_sparks.faerie_realm.item.FaerieRealmItem;
import dev.sword_sparks.faerie_realm.item.FaerieDustItem;
import dev.sword_sparks.faerie_realm.entity.FaerieRealmModBoat;
import dev.sword_sparks.faerie_realm.FaerieRealmMod;

public class FaerieRealmModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, FaerieRealmMod.MODID);
	public static final RegistryObject<Item> FAERIE_REALM;
	public static final RegistryObject<Item> SACRED_STONE;
	public static final RegistryObject<Item> FAERIE_DUST;
	public static final RegistryObject<Item> SACRED_COBBLESTONE;
	public static final RegistryObject<Item> WHISPERING_LOG;
	public static final RegistryObject<Item> WHISPERING_WOOD;
	public static final RegistryObject<Item> STRIPPED_WHISPERING_LOG;
	public static final RegistryObject<Item> STRIPPED_WHISPERING_WOOD;
	public static final RegistryObject<Item> WHISPERING_PLANKS;
	public static final RegistryObject<Item> WHISPERING_LEAVES;
	public static final RegistryObject<Item> WHISPERING_STAIRS;
	public static final RegistryObject<Item> WHISPERING_SLAB;
	public static final RegistryObject<Item> WHISPERING_FENCE;
	public static final RegistryObject<Item> WHISPERING_FENCE_GATE;
	public static final RegistryObject<Item> WHISPERING_DOOR;
	public static final RegistryObject<Item> WHISPERING_TRAPDOOR;
	public static final RegistryObject<Item> WHISPERING_PRESSURE_PLATE;
	public static final RegistryObject<Item> WHISPERING_BUTTON;
	public static final RegistryObject<Item> WHISPERING_SIGN;
	public static final RegistryObject<Item> WHISPERING_HANGING_SIGN;
	public static final RegistryObject<Item> WHISPERING_BOAT;
	public static final RegistryObject<Item> WHISPERING_CHEST_BOAT;
	public static final RegistryObject<Item> UNDEAD_CELTIC_WARRIOR_SPAWN_EGG;
	public static final RegistryObject<Item> EMERALDTIDE_STONE;
	public static final RegistryObject<Item> EMERALDTIDE_STONE_STAIRS;
	public static final RegistryObject<Item> EMERALDTIDE_STONE_WALL;
	static {
		FAERIE_REALM = REGISTRY.register("faerie_realm", FaerieRealmItem::new);
		SACRED_STONE = block(FaerieRealmModBlocks.SACRED_STONE);
		FAERIE_DUST = REGISTRY.register("faerie_dust", FaerieDustItem::new);
		SACRED_COBBLESTONE = block(FaerieRealmModBlocks.SACRED_COBBLESTONE);
		WHISPERING_LOG = block(FaerieRealmModBlocks.WHISPERING_LOG);
		WHISPERING_WOOD = block(FaerieRealmModBlocks.WHISPERING_WOOD);
		STRIPPED_WHISPERING_LOG = block(FaerieRealmModBlocks.STRIPPED_WHISPERING_LOG);
		STRIPPED_WHISPERING_WOOD = block(FaerieRealmModBlocks.STRIPPED_WHISPERING_WOOD);
		WHISPERING_PLANKS = block(FaerieRealmModBlocks.WHISPERING_PLANKS);
		WHISPERING_LEAVES = block(FaerieRealmModBlocks.WHISPERING_LEAVES);
		WHISPERING_STAIRS = block(FaerieRealmModBlocks.WHISPERING_STAIRS);
		WHISPERING_SLAB = block(FaerieRealmModBlocks.WHISPERING_SLAB);
		WHISPERING_FENCE = block(FaerieRealmModBlocks.WHISPERING_FENCE);
		WHISPERING_FENCE_GATE = block(FaerieRealmModBlocks.WHISPERING_FENCE_GATE);
		WHISPERING_DOOR = doubleBlock(FaerieRealmModBlocks.WHISPERING_DOOR);
		WHISPERING_TRAPDOOR = block(FaerieRealmModBlocks.WHISPERING_TRAPDOOR);
		WHISPERING_PRESSURE_PLATE = block(FaerieRealmModBlocks.WHISPERING_PRESSURE_PLATE);
		WHISPERING_BUTTON = block(FaerieRealmModBlocks.WHISPERING_BUTTON);
		WHISPERING_SIGN = signBlock(FaerieRealmModBlocks.WHISPERING_SIGN, FaerieRealmModBlocks.WHISPERING_WALL_SIGN, new Item.Properties().stacksTo(16));
		WHISPERING_HANGING_SIGN = hangingSignBlock(FaerieRealmModBlocks.WHISPERING_HANGING_SIGN, FaerieRealmModBlocks.WHISPERING_WALL_HANGING_SIGN, new Item.Properties().stacksTo(16));
		WHISPERING_BOAT = REGISTRY.register("whispering_boat", () -> new FaerieRealmModBoatItem(FaerieRealmModBoat.Type.WHISPERING_BOAT));
		WHISPERING_CHEST_BOAT = REGISTRY.register("whispering_chest_boat", () -> new FaerieRealmModBoatItem(FaerieRealmModBoat.Type.WHISPERING_CHEST_BOAT));
		UNDEAD_CELTIC_WARRIOR_SPAWN_EGG = REGISTRY.register("undead_celtic_warrior_spawn_egg", () -> new ForgeSpawnEggItem(FaerieRealmModEntities.UNDEAD_CELTIC_WARRIOR, -39322, -3355648, new Item.Properties()));
		EMERALDTIDE_STONE = block(FaerieRealmModBlocks.EMERALDTIDE_STONE);
		EMERALDTIDE_STONE_STAIRS = block(FaerieRealmModBlocks.EMERALDTIDE_STONE_STAIRS);
		EMERALDTIDE_STONE_WALL = block(FaerieRealmModBlocks.EMERALDTIDE_STONE_WALL);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return block(block, new Item.Properties());
	}

	private static RegistryObject<Item> block(RegistryObject<Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}

	private static RegistryObject<Item> doubleBlock(RegistryObject<Block> block) {
		return doubleBlock(block, new Item.Properties());
	}

	private static RegistryObject<Item> doubleBlock(RegistryObject<Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new DoubleHighBlockItem(block.get(), properties));
	}

	private static RegistryObject<Item> signBlock(RegistryObject<Block> block, RegistryObject<Block> wallBlock) {
		return signBlock(block, wallBlock, new Item.Properties());
	}

	private static RegistryObject<Item> signBlock(RegistryObject<Block> block, RegistryObject<Block> wallBlock, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new SignItem(properties, block.get(), wallBlock.get()));
	}

	private static RegistryObject<Item> hangingSignBlock(RegistryObject<Block> block, RegistryObject<Block> wallBlock) {
		return hangingSignBlock(block, wallBlock, new Item.Properties());
	}

	private static RegistryObject<Item> hangingSignBlock(RegistryObject<Block> block, RegistryObject<Block> wallBlock, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new HangingSignItem(block.get(), wallBlock.get(), properties));
	}
}