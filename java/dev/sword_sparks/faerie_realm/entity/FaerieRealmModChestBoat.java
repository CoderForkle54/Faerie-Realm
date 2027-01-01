package dev.sword_sparks.faerie_realm.entity;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.EntityType;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;

import dev.sword_sparks.faerie_realm.init.FaerieRealmModItems;
import dev.sword_sparks.faerie_realm.init.FaerieRealmModEntities;

public class FaerieRealmModChestBoat extends ChestBoat {
	private static final EntityDataAccessor<Integer> DATA_ID_TYPE = SynchedEntityData.defineId(FaerieRealmModChestBoat.class, EntityDataSerializers.INT);

	public FaerieRealmModChestBoat(EntityType<? extends Boat> entityType, Level level) {
		super(entityType, level);
	}

	public FaerieRealmModChestBoat(Level level, double x, double y, double z) {
		this(FaerieRealmModEntities.FAERIEREALMMOD_CHEST_BOAT.get(), level);
		this.setPos(x, y, z);
		this.xo = x;
		this.yo = y;
		this.zo = z;
	}

	@Override
	protected Component getTypeName() {
		return Component.translatable("entity.minecraft.chest_boat");
	}

	@Override
	protected void defineSynchedData() {
		super.defineSynchedData();
		this.entityData.define(DATA_ID_TYPE, FaerieRealmModBoat.Type.WHISPERING_CHEST_BOAT.ordinal());
	}

	@Override
	public double getPassengersRidingOffset() {
		return getModVariant().isRaft() ? 0.25D : -0.1D;
	}

	@Override
	public Item getDropItem() {
		return switch (getModVariant()) {
			case WHISPERING_CHEST_BOAT -> FaerieRealmModItems.WHISPERING_CHEST_BOAT.get();
			default -> Items.AIR;
		};
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag compound) {
		compound.putString("Type", getModVariant().getSerializedName());
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag compound) {
		if (compound.contains("Type", 8)) {
			setVariant(FaerieRealmModBoat.Type.byName(compound.getString("Type")));
		}
	}

	public void setVariant(FaerieRealmModBoat.Type variant) {
		this.entityData.set(DATA_ID_TYPE, variant.ordinal());
	}

	public FaerieRealmModBoat.Type getModVariant() {
		return FaerieRealmModBoat.Type.byId(this.entityData.get(DATA_ID_TYPE));
	}
}