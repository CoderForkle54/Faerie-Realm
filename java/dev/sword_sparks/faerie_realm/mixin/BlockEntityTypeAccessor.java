package dev.sword_sparks.faerie_realm.mixin;

import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Block;

import java.util.Set;

@Mixin(BlockEntityType.class)
public interface BlockEntityTypeAccessor {
	@Mutable
	@Accessor("validBlocks")
	void setValidBlocks(Set<Block> validBlocks);

	@Accessor("validBlocks")
	Set<Block> getValidBlocks();
}