package dev.sword_sparks.faerie_realm.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.SoundType;

import dev.sword_sparks.faerie_realm.init.FaerieRealmModWoodTypes;
import dev.sword_sparks.faerie_realm.init.FaerieRealmModBlocks;

public class WhisperingWallHangingSignBlock extends WallHangingSignBlock {
	public WhisperingWallHangingSignBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.HANGING_SIGN).strength(1.4f).noCollission().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn().dropsLike(FaerieRealmModBlocks.WHISPERING_HANGING_SIGN.get()),
				FaerieRealmModWoodTypes.WHISPERING_HANGING_SIGN_WOOD_TYPE);
	}
}