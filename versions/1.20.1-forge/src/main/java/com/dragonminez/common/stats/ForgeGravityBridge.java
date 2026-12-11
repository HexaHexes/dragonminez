package com.dragonminez.common.stats;

import com.dragonminez.client.render.shader.ClientGravityState;
import com.dragonminez.server.util.GravityLogic;
import net.minecraft.world.entity.player.Player;

/**
 * The forge node's {@link GravityBridge}: server math delegates to
 * {@code GravityLogic}; the client accessors read {@code ClientGravityState}. The
 * client methods only execute client-side ({@code StatsData} guards with
 * {@code isClientPlayer()}), matching the pre-migration {@code DistExecutor} safety
 * profile (issue HexaHexes/dragonminez#111).
 */
public class ForgeGravityBridge implements GravityBridge {

	@Override
	public Integer clientZone() {
		return ClientGravityState.getZone();
	}

	@Override
	public Float clientTpGravityMult() {
		return ClientGravityState.getTpGravityMult();
	}

	@Override
	public Float clientWeightTpMult() {
		return ClientGravityState.getWeightTpMult();
	}

	@Override
	public int trainingZone(Player player) {
		return GravityLogic.getTrainingZone(player);
	}

	@Override
	public double trainingBonusGravity(Player player) {
		return GravityLogic.getTrainingBonusGravity(player);
	}

	@Override
	public double penalizationGravity(Player player) {
		return GravityLogic.getPenalizationGravity(player);
	}

	@Override
	public double environmentalMultiplier(Player player) {
		return GravityLogic.getGravityMultiplier(player);
	}

	@Override
	public double statReduction(Player player) {
		return GravityLogic.getStatReduction(player);
	}

	@Override
	public double weightTpMultiplier(Player player) {
		return GravityLogic.getWeightTpMultiplier(player);
	}

	@Override
	public int idealWeight(Player player) {
		return GravityLogic.getIdealWeight(player);
	}

	@Override
	public int totalWeight(Player player) {
		return GravityLogic.getTotalWeight(player);
	}
}
