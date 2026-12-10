package com.dragonminez.common.stats;

import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.util.LazyOptional;

import java.util.Optional;

/**
 * The forge node's {@link StatsStorage}: delegates to the capability system. The
 * {@code Capability<StatsData>} token and the {@code LazyOptional} wrapper live here,
 * not in the shared sources (issue HexaHexes/dragonminez#111).
 */
public class ForgeStatsStorage implements StatsStorage {

	@Override
	public Optional<StatsData> get(Entity entity) {
		return entity.getCapability(StatsCapability.INSTANCE).resolve();
	}
}
