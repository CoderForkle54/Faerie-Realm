package dev.sword_sparks.faerie_realm.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.SoundType;

import dev.sword_sparks.faerie_realm.init.FaerieRealmModWoodTypes;

public class WhisperingSignBlock extends StandingSignBlock {
	public WhisperingSignBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1.4f).noCollission().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn(), FaerieRealmModWoodTypes.WHISPERING_SIGN_WOOD_TYPE);
	}
}