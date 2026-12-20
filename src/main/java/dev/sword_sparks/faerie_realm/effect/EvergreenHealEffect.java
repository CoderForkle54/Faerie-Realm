package dev.sword_sparks.faerie_realm.effect;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class EvergreenHealEffect extends MobEffect {

    public EvergreenHealEffect() {
        // NEUTRAL category, evergreen-tinted swirl particles (ARGB)
        super(MobEffectCategory.NEUTRAL, 0x3FE04F);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.getHealth() < entity.getMaxHealth()) {
            float healAmount = 0.5F * (amplifier + 1);

            // Evergreen bonus: doubled healing while standing on nature blocks
            if (isOnNatureBlock(entity)) {
                healAmount *= 2.0F;
                // break-block particle event using moss as the flavor
                entity.level().levelEvent(2001, entity.blockPosition(),
                        Block.getId(Blocks.MOSS_BLOCK.defaultBlockState()));
            }

            entity.heal(healAmount);
        }
    }

    private boolean isOnNatureBlock(LivingEntity entity) {
        BlockPos below = entity.blockPosition().below();
        BlockState state = entity.level().getBlockState(below);
        return state.is(Blocks.GRASS_BLOCK)
                || state.is(Blocks.MOSS_BLOCK)
                || state.is(Blocks.MOSS_CARPET)
                || state.is(Blocks.PODZOL)
                || state.is(Blocks.DIRT);
    }

    // Lv I heals every 30 ticks, each level halves the interval (clamped at 1 tick)
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        int interval = Math.max(1, 30 >> amplifier);
        return duration % interval == 0;
    }
}