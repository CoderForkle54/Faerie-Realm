package dev.sword_sparks.faerie_realm.client.renderer;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.RaftModel;
import net.minecraft.client.model.ListModel;
import net.minecraft.client.model.ChestRaftModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.BoatModel;

import java.util.stream.Stream;
import java.util.Map;

import dev.sword_sparks.faerie_realm.entity.FaerieRealmModChestBoat;
import dev.sword_sparks.faerie_realm.entity.FaerieRealmModBoat;

import com.mojang.datafixers.util.Pair;

import com.google.common.collect.ImmutableMap;

@OnlyIn(Dist.CLIENT)
public class FaerieRealmModBoatRenderer extends BoatRenderer {
	private final Map<FaerieRealmModBoat.Type, Pair<ResourceLocation, ListModel<Boat>>> boatResources;

	public FaerieRealmModBoatRenderer(EntityRendererProvider.Context context, boolean hasChest) {
		super(context, hasChest);
		this.boatResources = Stream.of(FaerieRealmModBoat.Type.values()).filter(type -> type.hasChest() == hasChest)
				.collect(ImmutableMap.toImmutableMap(type -> type, type -> Pair.of(new ResourceLocation("faerie_realm", getTextureLocation(type, hasChest)), createBoatModel(context, type, hasChest))));
	}

	private ListModel<Boat> createBoatModel(EntityRendererProvider.Context context, FaerieRealmModBoat.Type type, boolean hasChest) {
		ModelLayerLocation modellayerlocation = hasChest ? createChestBoatModelName(type) : createBoatModelName(type);
		ModelPart modelpart = context.bakeLayer(modellayerlocation);
		return type.isRaft() ? (hasChest ? new ChestRaftModel(modelpart) : new RaftModel(modelpart)) : (hasChest ? new ChestBoatModel(modelpart) : new BoatModel(modelpart));
	}

	private static String getTextureLocation(FaerieRealmModBoat.Type type, boolean hasChest) {
		return hasChest ? "textures/entity/chest_boat/" + type.getName() + ".png" : "textures/entity/boat/" + type.getName() + ".png";
	}

	private static ModelLayerLocation createBoatModelName(FaerieRealmModBoat.Type type) {
		return createLocation("boat/" + type.getName(), "main");
	}

	private static ModelLayerLocation createChestBoatModelName(FaerieRealmModBoat.Type type) {
		return createLocation("chest_boat/" + type.getName(), "main");
	}

	private static ModelLayerLocation createLocation(String path, String model) {
		return new ModelLayerLocation(new ResourceLocation("faerie_realm", path), model);
	}

	@Override
	public Pair<ResourceLocation, ListModel<Boat>> getModelWithLocation(Boat boat) {
		return boat instanceof FaerieRealmModBoat modBoat ? this.boatResources.get(modBoat.getModVariant()) : (boat instanceof FaerieRealmModChestBoat modChestBoat ? this.boatResources.get(modChestBoat.getModVariant()) : null);
	}
}