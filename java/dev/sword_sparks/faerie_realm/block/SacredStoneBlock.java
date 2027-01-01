package dev.sword_sparks.faerie_realm.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class SacredStoneBlock extends Block {
	public SacredStoneBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GRAVEL).strength(1.65f, 11.5f).requiresCorrectToolForDrops());
	}
}