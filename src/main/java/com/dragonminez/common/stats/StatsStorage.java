package com.dragonminez.common.stats;

import net.minecraft.world.entity.Entity;

import java.util.Optional;

/**
 * The per-loader storage for {@link StatsData}, discovered through
 * {@code ServiceLoader} (issue HexaHexes/dragonminez#111).
 *
 * <p>The forge node wraps Forge's capability system ({@code entity.getCapability} →
 * {@code LazyOptional}); the fabric node uses a UUID-keyed map persisted through
 * entity NBT. Both return an {@link Optional} that is empty before the player's data
 * has been attached/loaded.
 */
public interface StatsStorage {

	/**
	 * Returns the stats data for the entity, or empty if it hasn't been attached yet.
	 * On the forge node this delegates to the capability system; on fabric to the
	 * UUID-keyed map.
	 */
	Optional<StatsData> get(Entity entity);
}
