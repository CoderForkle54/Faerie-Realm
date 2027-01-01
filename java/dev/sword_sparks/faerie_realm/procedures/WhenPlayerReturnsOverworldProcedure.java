package dev.sword_sparks.faerie_realm.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.ChatFormatting;

import javax.annotation.Nullable;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import dev.sword_sparks.faerie_realm.init.FaerieRealmModMobEffects; // adjust import/path to your effects registry

@Mod.EventBusSubscriber
public class WhenPlayerReturnsOverworldProcedure {
	private static final int CUTSCENE_LENGTH_TICKS = 260; // ~13 seconds

	private static final ResourceKey<DamageType> SIDHE_ANGER = ResourceKey.create(
		Registries.DAMAGE_TYPE, new ResourceLocation("faerie_realm", "sidhe_anger"));

	private static final Object[][] TITLES = {
		{ 5,   "You should not have come back.",            "" },
		{ 60,  "Listen...",                                 "The dead are singing for you." },
		{ 120, "Ochón... ochón...",                         "The keen rises through the soil." },
		{ 180, "They are pulling you back.",                "Feel the roots tighten." },
		{ 232, "Slán.",                                     "Farewell." }
	};

	private static final Object[][] WHISPERS = {
		{ 20,  "Ochón, ochón... the cold earth sings for you." },
		{ 45,  "Caoine na marbh... the lament of the dead is rising." },
		{ 70,  "Mo mhallacht ort... my curse upon you, wanderer." },
		{ 95,  "You wore our evergreen like a stolen crown." },
		{ 118, "But every green thing must return to the soil." },
		{ 145, "Can you hear them? Beneath the grass. Beneath your feet." },
		{ 170, "They remember the weight of your steps." },
		{ 195, "The roots of the faerie realm are already around your ankles." },
		{ 215, "They have come through the soil to take you home..." },
		{ 228, "Slán... farewell." }
	};

	private static final int[][] ROOT_RINGS = { { 100, 1 }, { 150, 2 }, { 200, 3 } };

	private static final Map<UUID, Integer> activeCutscenes = new ConcurrentHashMap<>();

	@SubscribeEvent
	public static void onEntityTravelToDimension(EntityTravelToDimensionEvent event) {
		execute(event, event.getEntity());
	}

	@SubscribeEvent
	public static void onServerTick(TickEvent.ServerTickEvent event) {
		if (event.phase != TickEvent.Phase.END)
			return;
		MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
		if (server == null)
			return;
		for (Map.Entry<UUID, Integer> entry : activeCutscenes.entrySet()) {
			int elapsed = entry.getValue() + 1;
			entry.setValue(elapsed);

			ServerPlayer victim = server.getPlayerList().getPlayer(entry.getKey());
			if (victim == null || victim.isRemoved() || victim.isDeadOrDying()) {
				activeCutscenes.remove(entry.getKey());
				continue;
			}

			runCutsceneBeat(victim, elapsed);

			if (elapsed >= CUTSCENE_LENGTH_TICKS) {
				activeCutscenes.remove(entry.getKey());
				killVictim(victim);
			}
		}
	}

	private static void runCutsceneBeat(ServerPlayer victim, int elapsed) {
		ServerLevel level = victim.serverLevel();
		BlockPos feet = victim.blockPosition();

		for (Object[] title : TITLES) {
			if ((int) title[0] == elapsed) {
				victim.connection.send(new ClientboundSetTitlesAnimationPacket(10, 45, 15));
				victim.connection.send(new ClientboundSetTitleTextPacket(Component.literal((String) title[1]).withStyle(ChatFormatting.DARK_PURPLE)));
				victim.connection.send(new ClientboundSetSubtitleTextPacket(Component.literal((String) title[2]).withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC)));
			}
		}

		for (Object[] whisper : WHISPERS) {
			if ((int) whisper[0] == elapsed)
				victim.sendSystemMessage(Component.literal("§7§o" + whisper[1]));
		}

		// Roots snap around their legs the moment they arrive
		if (elapsed == 5) {
			growRoots(level, feet.below(), Blocks.ROOTED_DIRT.defaultBlockState());
			growRoots(level, feet, Blocks.COBWEB.defaultBlockState());
		}

		// The cage tightens ring by ring
		for (int[] ring : ROOT_RINGS) {
			if (ring[0] == elapsed)
				formRing(level, feet, ring[1]);
		}

		// Hanging roots sprout overhead as darkness falls
		if (elapsed == 180) {
			victim.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 90, 0, false, false));
			growRoots(level, feet.above(2), Blocks.HANGING_ROOTS.defaultBlockState());
			growRoots(level, feet.offset(1, 2, 0), Blocks.HANGING_ROOTS.defaultBlockState());
			growRoots(level, feet.offset(-1, 2, 0), Blocks.HANGING_ROOTS.defaultBlockState());
			growRoots(level, feet.offset(0, 2, 1), Blocks.HANGING_ROOTS.defaultBlockState());
			growRoots(level, feet.offset(0, 2, -1), Blocks.HANGING_ROOTS.defaultBlockState());
		}

		if (elapsed == 240)
			victim.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, false, false));

		// Particles: souls rise, roots rain down
		if (elapsed % 8 == 0) {
			level.sendParticles(ParticleTypes.SOUL,
				victim.getX(), victim.getY() + 0.2, victim.getZ(), 3, 0.6, 0.1, 0.6, 0.01);
		}
		if (elapsed > 60 && elapsed % 6 == 0) {
			level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.HANGING_ROOTS.defaultBlockState()),
				victim.getX(), victim.getY() + 2.2, victim.getZ(), 4, 0.9, 0.2, 0.9, 0.0);
		}
		for (Object[] title : TITLES) {
			if ((int) title[0] == elapsed) {
				level.sendParticles(ParticleTypes.WITCH,
					victim.getX(), victim.getY() + 1.0, victim.getZ(), 40, 0.8, 1.2, 0.8, 0.05);
			}
		}
	}

	/** Places a block only into air, so the ritual never destroys terrain. */
	private static void growRoots(ServerLevel level, BlockPos pos, BlockState state) {
		if (level.getBlockState(pos).isAir())
			level.setBlock(pos, state, 3);
	}

	private static void formRing(ServerLevel level, BlockPos center, int radius) {
		for (int x = -radius; x <= radius; x++) {
			for (int z = -radius; z <= radius; z++) {
				int distSq = x * x + z * z;
				if (distSq <= radius * radius && distSq >= (radius - 1) * (radius - 1))
					growRoots(level, center.offset(x, 0, z), Blocks.ROOTED_DIRT.defaultBlockState());
			}
		}
	}

	private static void killVictim(ServerPlayer victim) {
		// Strip creative/spectator so they CAN die
		if (victim.gameMode.getGameModeForPlayer() != GameType.SURVIVAL)
			victim.setGameMode(GameType.SURVIVAL);

		// Resolve the sidhe_anger damage type from the datapack registry
		Holder<DamageType> holder = victim.level().registryAccess()
			.registryOrThrow(Registries.DAMAGE_TYPE)
			.getHolderOrThrow(SIDHE_ANGER);
		DamageSource sidheAnger = new DamageSource(holder);

		boolean died = victim.hurt(sidheAnger, 10000.0F);
		if (!died) {
			victim.setHealth(0.0F);
			victim.die(sidheAnger);
		}
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (!(event instanceof EntityTravelToDimensionEvent travelEvent))
			return;
		ResourceKey<Level> destination = travelEvent.getDimension();
		if (destination != Level.OVERWORLD)
			return;
		if (entity instanceof Player _player && !_player.level().isClientSide()) {
			MobEffect evergreenHeal = FaerieRealmModMobEffects.EVERGREEN_HEAL.get();
			if (_player.hasEffect(evergreenHeal)) {
				_player.displayClientMessage(Component.literal("You.... Why you do you think you could leave so easily?"), true);

				_player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, CUTSCENE_LENGTH_TICKS + 20, 250, false, false));
				_player.addEffect(new MobEffectInstance(MobEffects.JUMP, CUTSCENE_LENGTH_TICKS + 20, 128, false, false));

				activeCutscenes.put(_player.getUUID(), 0);
			}
		}
	}
}