package com.dragonminez.common.stats;

import net.minecraft.server.level.ServerPlayer;

/**
 * The dynamic-growth awarding seam (issue HexaHexes/dragonminez#111).
 *
 * <p>The stats character classes report spent stamina/energy so the dynamic
 * growth system can award practice XP. The awarding logic lives in the server
 * tree ({@code DynamicGrowthService}), which the interim fabric compile
 * excludes - so the shared side fires through this hook and the server tree
 * registers the real implementation from its bootstrap. With nothing
 * registered (the interim fabric node) the awards no-op.
 */
public final class DynamicGrowthHooks {

	/** The awarding callbacks; the server tree's implementation delegates to {@code DynamicGrowthService}. */
	public interface Bridge {
		void awardStaminaSpent(ServerPlayer player, StatsData data, double spent);

		void awardEnergySpent(ServerPlayer player, StatsData data, double spent);
	}

	private static volatile Bridge bridge;

	private DynamicGrowthHooks() {
	}

	/** Registers the server tree's implementation; called from the node's bootstrap. */
	public static void register(Bridge impl) {
		bridge = impl;
	}

	public static void awardStaminaSpent(ServerPlayer player, StatsData data, double spent) {
		Bridge b = bridge;
		if (b != null) b.awardStaminaSpent(player, data, spent);
	}

	public static void awardEnergySpent(ServerPlayer player, StatsData data, double spent) {
		Bridge b = bridge;
		if (b != null) b.awardEnergySpent(player, data, spent);
	}
}
