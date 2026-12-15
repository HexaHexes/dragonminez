package com.dragonminez.common.stats;

import net.minecraft.world.entity.Entity;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The fabric node's {@link StatsStorage}: a UUID-keyed map. Fabric 1.20.1 has no
 * capability or attachment system, so the data lives in memory and persists through
 * entity NBT read/write hooks (added when the fabric data-persistence subsystem lands,
 * issue HexaHexes/dragonminez#111).
 */
public class FabricStatsStorage implements StatsStorage {

	private static final Map<UUID, StatsData> STATS = new ConcurrentHashMap<>();

	@Override
	public Optional<StatsData> get(Entity entity) {
		return Optional.ofNullable(STATS.get(entity.getUUID()));
	}

	/** Stores or removes the stats data for the entity. */
	public static void put(UUID playerId, StatsData data) {
		if (data == null) {
			STATS.remove(playerId);
		} else {
			STATS.put(playerId, data);
		}
	}
}
