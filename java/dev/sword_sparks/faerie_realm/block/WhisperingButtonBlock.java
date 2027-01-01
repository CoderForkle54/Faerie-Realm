package dev.sword_sparks.faerie_realm.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.ButtonBlock;

public class WhisperingButtonBlock extends ButtonBlock {
	public WhisperingButtonBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(0.7f).noCollission().pushReaction(PushReaction.DESTROY), BlockSetType.OAK, 30, true);
	}
}