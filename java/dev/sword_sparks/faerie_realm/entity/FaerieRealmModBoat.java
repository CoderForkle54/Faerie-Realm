package dev.sword_sparks.faerie_realm.entity;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.EntityType;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.ByIdMap;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;

import java.util.function.IntFunction;

import dev.sword_sparks.faerie_realm.init.FaerieRealmModItems;
import dev.sword_sparks.faerie_realm.init.FaerieRealmModEntities;

public class FaerieRealmModBoat extends Boat {
	private static final EntityDataAccessor<Integer> DATA_ID_TYPE = SynchedEntityData.defineId(FaerieRealmModBoat.class, EntityDataSerializers.INT);

	public FaerieRealmModBoat(EntityType<? extends Boat> entityType, Level level) {
		super(entityType, level);
	}

	public FaerieRealmModBoat(Level level, double x, double y, double z) {
		this(FaerieRealmModEntities.FAERIEREALMMOD_BOAT.get(), level);
		this.setPos(x, y, z);
		this.xo = x;
		this.yo = y;
		this.zo = z;
	}

	@Override
	protected Component getTypeName() {
		return Component.translatable("entity.minecraft.boat");
	}

	@Override
	protected void defineSynchedData() {
		super.defineSynchedData();
		this.entityData.define(DATA_ID_TYPE, Type.WHISPERING_BOAT.ordinal());
	}

	@Override
	public double getPassengersRidingOffset() {
		return getModVariant().isRaft() ? 0.25D : -0.1D;
	}

	@Override
	public Item getDropItem() {
		return switch (getModVariant()) {
			case WHISPERING_BOAT -> FaerieRealmModItems.WHISPERING_BOAT.get();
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
			setVariant(Type.byName(compound.getString("Type")));
		}
	}

	public void setVariant(Type variant) {
		this.entityData.set(DATA_ID_TYPE, variant.ordinal());
	}

	public Type getModVariant() {
		return Type.byId(this.entityData.get(DATA_ID_TYPE));
	}

	public static enum Type implements StringRepresentable {
		WHISPERING_BOAT("whispering_boat", false, false), WHISPERING_CHEST_BOAT("whispering_chest_boat", true, false);

		private final String name;
		private final Block planks = Blocks.OAK_PLANKS;
		private final boolean hasChest;
		private final boolean isRaft;
		public static final StringRepresentable.EnumCodec<FaerieRealmModBoat.Type> CODEC = StringRepresentable.fromEnum(FaerieRealmModBoat.Type::values);
		private static final IntFunction<FaerieRealmModBoat.Type> BY_ID = ByIdMap.continuous(Enum::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);

		private Type(String name, boolean hasChest, boolean isRaft) {
			this.name = name;
			this.hasChest = hasChest;
			this.isRaft = isRaft;
		}

		public String getSerializedName() {
			return name;
		}

		public String getName() {
			return name;
		}

		public Block getPlanks() {
			return planks;
		}

		public boolean hasChest() {
			return hasChest;
		}

		public boolean isRaft() {
			return isRaft;
		}

		public String toString() {
			return name;
		}

		public static FaerieRealmModBoat.Type byId(int id) {
			return BY_ID.apply(id);
		}

		public static FaerieRealmModBoat.Type byName(String name) {
			return CODEC.byName(name, WHISPERING_BOAT);
		}
	}
}