package com.dragonminez.common.stats;

import com.dragonminez.server.dynamicgrowth.DynamicGrowthService;
import net.minecraft.server.level.ServerPlayer;

/**
 * The forge node's {@link DynamicGrowthHooks} implementation: delegates the
 * awarding callbacks to the server tree's {@code DynamicGrowthService}.
 * Registered from the mod constructor (issue HexaHexes/dragonminez#111).
 */
public final class ForgeDynamicGrowthHooks {

	private static final DynamicGrowthHooks.Bridge BRIDGE = new DynamicGrowthHooks.Bridge() {
		@Override
		public void awardStaminaSpent(ServerPlayer player, StatsData data, double spent) {
			DynamicGrowthService.awardStaminaSpent(player, data, spent);
		}

		@Override
		public void awardEnergySpent(ServerPlayer player, StatsData data, double spent) {
			DynamicGrowthService.awardEnergySpent(player, data, spent);
		}
	};

	private ForgeDynamicGrowthHooks() {
	}

	/** Idempotent registration from the mod constructor. */
	public static void register() {
		DynamicGrowthHooks.register(BRIDGE);
	}
}
