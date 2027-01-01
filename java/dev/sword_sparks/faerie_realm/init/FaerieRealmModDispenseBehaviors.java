/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package dev.sword_sparks.faerie_realm.init;

import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockSource;
import net.minecraft.core.BlockPos;

import dev.sword_sparks.faerie_realm.entity.FaerieRealmModChestBoat;
import dev.sword_sparks.faerie_realm.entity.FaerieRealmModBoat;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class FaerieRealmModDispenseBehaviors {
	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			DispenserBlock.registerBehavior(FaerieRealmModItems.WHISPERING_BOAT.get(), new FaerieRealmModBoatDispenseItemBehavior(FaerieRealmModBoat.Type.WHISPERING_BOAT));
			DispenserBlock.registerBehavior(FaerieRealmModItems.WHISPERING_CHEST_BOAT.get(), new FaerieRealmModBoatDispenseItemBehavior(FaerieRealmModBoat.Type.WHISPERING_CHEST_BOAT));
		});
	}

	public static class FaerieRealmModBoatDispenseItemBehavior extends DefaultDispenseItemBehavior {
		private final DefaultDispenseItemBehavior defaultDispenseItemBehavior = new DefaultDispenseItemBehavior();
		private final FaerieRealmModBoat.Type type;
		private final boolean isChestBoat;

		public FaerieRealmModBoatDispenseItemBehavior(FaerieRealmModBoat.Type type) {
			this.type = type;
			this.isChestBoat = type.hasChest();
		}

		@Override
		public ItemStack execute(BlockSource p_123375_, ItemStack p_123376_) {
			Direction direction = p_123375_.getBlockState().getValue(DispenserBlock.FACING);
			Level level = p_123375_.getLevel();
			double d0 = 0.5625D + (double) EntityType.BOAT.getWidth() / 2.0D;
			double d1 = p_123375_.x() + (double) direction.getStepX() * d0;
			double d2 = p_123375_.y() + (double) ((float) direction.getStepY() * 1.125F);
			double d3 = p_123375_.z() + (double) direction.getStepZ() * d0;
			BlockPos blockpos = p_123375_.getPos().relative(direction);
			Boat boat = (Boat) (this.isChestBoat ? new FaerieRealmModChestBoat(level, d0, d1, d2) : new FaerieRealmModBoat(level, d0, d1, d2));
			if (boat instanceof FaerieRealmModChestBoat chestBoat) {
				chestBoat.setVariant(this.type);
			} else if (boat instanceof FaerieRealmModBoat boatt) {
				boatt.setVariant(this.type);
			}
			boat.setYRot(direction.toYRot());
			double d4;
			if (boat.canBoatInFluid(level.getFluidState(blockpos))) {
				d4 = 1.0D;
			} else {
				if (!level.getBlockState(blockpos).isAir() || !boat.canBoatInFluid(level.getFluidState(blockpos.below()))) {
					return this.defaultDispenseItemBehavior.dispense(p_123375_, p_123376_);
				}
				d4 = 0.0D;
			}
			boat.setPos(d1, d2 + d4, d3);
			level.addFreshEntity(boat);
			p_123376_.shrink(1);
			return p_123376_;
		}

		@Override
		protected void playSound(BlockSource p_123373_) {
			p_123373_.getLevel().levelEvent(1000, p_123373_.getPos(), 0);
		}
	}
}