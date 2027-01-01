package dev.sword_sparks.faerie_realm.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.CeilingHangingSignBlock;

import dev.sword_sparks.faerie_realm.init.FaerieRealmModWoodTypes;

public class WhisperingHangingSignBlock extends CeilingHangingSignBlock {
	public WhisperingHangingSignBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.HANGING_SIGN).strength(1.4f).noCollission().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn(), FaerieRealmModWoodTypes.WHISPERING_HANGING_SIGN_WOOD_TYPE);
	}
}