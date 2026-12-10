package com.dragonminez.common.stats;

import net.minecraft.world.entity.Entity;

import java.util.Optional;
import java.util.ServiceLoader;

/**
 * The loader-neutral access point for {@link StatsData} (issue
 * HexaHexes/dragonminez#111).
 *
 * <p>The 2,894 call sites read {@code StatsProvider.get(entity).ifPresent(data -> ...)} —
 * the same shape they've always used, minus the Forge {@code Capability} token parameter.
 * The storage mechanism is behind {@link StatsStorage}, discovered per node:
 * the forge node delegates to the capability system, the fabric node to a UUID-keyed map.
 */
public class StatsProvider {

	private static StatsStorage storage;

	/**
	 * Returns the stats data for the entity, or empty if it hasn't been attached/loaded.
	 */
	public static Optional<StatsData> get(Entity entity) {
		return storage().get(entity);
	}

	private static synchronized StatsStorage storage() {
		if (storage == null) {
			storage = ServiceLoader.load(StatsStorage.class).findFirst()
					.orElseThrow(() -> new IllegalStateException(
							"No StatsStorage on the classpath - the node's glue sources are missing"));
		}
		return storage;
	}
}
