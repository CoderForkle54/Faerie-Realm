package dev.sword_sparks.faerie_realm.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.Holder;

import dev.sword_sparks.faerie_realm.init.FaerieRealmModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements FaerieRealmModBiomes.FaerieRealmModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> faerie_realm_dimensionTypeReference;

	@WrapMethod(method = "surfaceRule")
	public SurfaceRules.RuleSource surfaceRule(Operation<SurfaceRules.RuleSource> original) {
		SurfaceRules.RuleSource retval = original.call();
		if (this.faerie_realm_dimensionTypeReference != null) {
			retval = FaerieRealmModBiomes.adaptSurfaceRule(retval, this.faerie_realm_dimensionTypeReference);
		}
		return retval;
	}

	@Override
	public void setfaerie_realmDimensionTypeReference(Holder<DimensionType> dimensionType) {
		this.faerie_realm_dimensionTypeReference = dimensionType;
	}
}