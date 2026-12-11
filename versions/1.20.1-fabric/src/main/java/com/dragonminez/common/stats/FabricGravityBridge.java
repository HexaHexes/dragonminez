package com.dragonminez.common.stats;

import net.minecraft.world.entity.player.Player;

/**
 * The fabric node's {@link GravityBridge}: neutral defaults until the fabric gravity
 * subsystem ports (server math + client-synced state, issue HexaHexes/dragonminez#111).
 * The client accessors report unavailability ({@code null}); the server math reports
 * no gravity training in progress, which matches a fresh world's baseline.
 */
public class FabricGravityBridge implements GravityBridge {

	@Override
	public Integer clientZone() {
		return null;
	}

	@Override
	public Float clientTpGravityMult() {
		return null;
	}

	@Override
	public Float clientWeightTpMult() {
		return null;
	}

	@Override
	public int trainingZone(Player player) {
		return 0;
	}

	@Override
	public double trainingBonusGravity(Player player) {
		return 0.0;
	}

	@Override
	public double penalizationGravity(Player player) {
		return 0.0;
	}

	@Override
	public double environmentalMultiplier(Player player) {
		return 1.0;
	}

	@Override
	public double statReduction(Player player) {
		return 0.0;
	}

	@Override
	public double weightTpMultiplier(Player player) {
		return 1.0;
	}

	@Override
	public int idealWeight(Player player) {
		return 0;
	}

	@Override
	public int totalWeight(Player player) {
		return 0;
	}
}
