package dev.sword_sparks.faerie_realm.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class SacredCobblestoneBlock extends Block {
	public SacredCobblestoneBlock() {
		super(BlockBehaviour.Properties.of().strength(1.25f, 11f));
	}
}