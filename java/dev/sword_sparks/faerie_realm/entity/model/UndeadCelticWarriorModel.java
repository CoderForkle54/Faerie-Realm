package dev.sword_sparks.faerie_realm.entity.model;

import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.cache.GeckoLibCache;

import net.minecraft.resources.ResourceLocation;

import dev.sword_sparks.faerie_realm.entity.UndeadCelticWarriorEntity;

public class UndeadCelticWarriorModel extends GeoModel<UndeadCelticWarriorEntity> {
	private static final ResourceLocation MODEL_ENTITY = ResourceLocation.fromNamespaceAndPath("faerie_realm", "geo/entity/undead_warrior.geo.json");
	private static final ResourceLocation ANIM_ENTITY = ResourceLocation.fromNamespaceAndPath("faerie_realm", "animations/entity/undead_warrior.animation.json");
	private static final ResourceLocation MODEL_FLAT = ResourceLocation.fromNamespaceAndPath("faerie_realm", "geo/undead_warrior.geo.json");
	private static final ResourceLocation ANIM_FLAT = ResourceLocation.fromNamespaceAndPath("faerie_realm", "animations/undead_warrior.animation.json");

	@Override
	public ResourceLocation getModelResource(UndeadCelticWarriorEntity animatable) {
		if (GeckoLibCache.getBakedModels().containsKey(MODEL_ENTITY))
			return MODEL_ENTITY;
		return MODEL_FLAT;
	}

	@Override
	public ResourceLocation getTextureResource(UndeadCelticWarriorEntity animatable) {
		return ResourceLocation.fromNamespaceAndPath("faerie_realm", "textures/entities/" + animatable.getTexture() + ".png");
	}

	@Override
	public ResourceLocation getAnimationResource(UndeadCelticWarriorEntity animatable) {
		if (GeckoLibCache.getBakedAnimations().containsKey(ANIM_ENTITY))
			return ANIM_ENTITY;
		return ANIM_FLAT;
	}
}