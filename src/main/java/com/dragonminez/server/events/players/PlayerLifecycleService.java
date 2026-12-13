package com.dragonminez.server.events.players;

import com.dragonminez.common.network.NetworkHandler;
import com.dragonminez.common.network.S2C.TriggerAnimationS2C;
import com.dragonminez.common.stats.StatsProvider;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The loader-neutral player lifecycle service (issue HexaHexes/dragonminez#111):
 * the login/logout/respawn logic extracted from TickHandler's event handlers.
 *
 * <p>Both nodes call these methods from their connection/respawn wiring:
 * forge via the {@code PlayerEvent} handlers, fabric via the lifecycle events.
 */
public final class PlayerLifecycleService {

	private static final Map<UUID, Boolean> CHARGING_CACHE = new ConcurrentHashMap<>();
	private static final Map<UUID, Integer> OTHERWORLD_TP_GRACE = new ConcurrentHashMap<>();
	private static final int OTHERWORLD_TP_GRACE_TICKS = 100;

	private PlayerLifecycleService() {}

	/** The login logic: resets the per-player charging/action state. */
	public static void playerLogin(ServerPlayer serverPlayer) {
		serverPlayer.getPersistentData().putBoolean("dmz_was_executing_ki", false);
		CHARGING_CACHE.remove(serverPlayer.getUUID());
		OTHERWORLD_TP_GRACE.remove(serverPlayer.getUUID());

		StatsProvider.get(serverPlayer).ifPresent(data -> {
			data.getStatus().setChargingKi(false);
			data.getStatus().setActionCharging(false);
			data.getResources().setActionCharge(0);
			data.getTechniques().clearTechniqueCharge();
			data.getTechniques().setTechniqueChargePercent(0.0f);
		});
	}

	/** The respawn logic: resets the per-player tick counters and grants grace periods. */
	public static void playerRespawn(Player player) {
		UUID playerId = player.getUUID();
		OTHERWORLD_TP_GRACE.put(playerId, OTHERWORLD_TP_GRACE_TICKS - 1);
	}

	/** The logout logic: clears all per-player caches. */
	public static void playerLogout(Player player) {
		UUID playerId = player.getUUID();
		OTHERWORLD_TP_GRACE.remove(playerId);
	}

	/** Whether the otherworld teleport grace period is active for the player. */
	public static boolean isOtherworldTpGraceActive(UUID playerId) {
		return OTHERWORLD_TP_GRACE.getOrDefault(playerId, 0) > 0;
	}

	/** Ticks down the otherworld teleport grace period. */
	public static void tickOtherworldTpGrace(UUID playerId) {
		int grace = OTHERWORLD_TP_GRACE.getOrDefault(playerId, 0);
		if (grace > 0) OTHERWORLD_TP_GRACE.put(playerId, grace - 1);
	}
}
