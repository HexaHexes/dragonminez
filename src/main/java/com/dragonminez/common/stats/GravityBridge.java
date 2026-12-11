package com.dragonminez.common.stats;

import net.minecraft.world.entity.player.Player;

import java.util.ServiceLoader;

/**
 * Per-node gravity computations for {@link StatsData} (issue HexaHexes/dragonminez#111).
 *
 * <p>The forge node delegates the server-side math to {@code GravityLogic} and reads the
 * client-synced values from {@code ClientGravityState}; the fabric node serves neutral
 * defaults until its gravity subsystem ports. The client accessors return {@code null}
 * when the value is unavailable (off-client or not yet synced) — call sites fall back
 * exactly as the pre-migration {@code DistExecutor} dance did.
 */
public interface GravityBridge {

	/** Client-synced training zone, or {@code null} when unavailable. */
	Integer clientZone();

	/** Client-synced TP gravity multiplier, or {@code null} when unavailable. */
	Float clientTpGravityMult();

	/** Client-synced weight TP multiplier, or {@code null} when unavailable. */
	Float clientWeightTpMult();

	int trainingZone(Player player);

	double trainingBonusGravity(Player player);

	double penalizationGravity(Player player);

	double environmentalMultiplier(Player player);

	double statReduction(Player player);

	double weightTpMultiplier(Player player);

	int idealWeight(Player player);

	int totalWeight(Player player);

	static GravityBridge get() {
		return ServiceLoader.load(GravityBridge.class).findFirst()
				.orElseThrow(() -> new IllegalStateException(
						"No GravityBridge on the classpath - the node's glue sources are missing"));
	}
}
