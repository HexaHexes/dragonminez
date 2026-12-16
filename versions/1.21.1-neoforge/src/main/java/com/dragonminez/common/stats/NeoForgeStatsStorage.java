package com.dragonminez.common.stats;

import net.minecraft.world.entity.Entity;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The neoforge node's {@link StatsStorage}: a UUID-keyed map, matching the fabric
 * node's shape. NeoForge 1.21.1 has data attachments, but the attachment route
 * needs a {@code Codec} for persistence and a registration ceremony — the honest
 * first bridge is the same in-memory map the fabric node uses, persisting through
 * entity NBT read/write hooks when the data-persistence subsystem lands
 * (issue HexaHexes/dragonminez#111, issue #106 phase 4).
 */
public class NeoForgeStatsStorage implements StatsStorage {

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
