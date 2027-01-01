package dev.sword_sparks.faerie_realm.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class EvergreenHealMobEffect extends MobEffect {
	public EvergreenHealMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16751104);
		this.addAttributeModifier(Attributes.MAX_HEALTH, "1fea7746-6e1e-354d-85b0-567b4ef4a3b9", 2, AttributeModifier.Operation.ADDITION);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}