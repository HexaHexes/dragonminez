package com.dragonminez.common.init.registry;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

import java.util.ServiceLoader;

/**
 * Loader-neutral per-entity persistent data (issue #106). Forge exposes a
 * session-scoped NBT map through {@code Entity#getPersistentData()}; vanilla
 * and the fabric nodes have no equivalent, so the fabric implementation keys a
 * session map by entity UUID and returns the live tag (the same mutations-
 * persist-in-the-map semantics as forge). The map is intentionally not saved
 * with the entity - forge's custom persistent data is session-scoped too
 * unless explicitly copied.
 */
public interface EntityDataAccess {

	CompoundTag getPersistentData(Entity entity);

	static EntityDataAccess get() {
		return ServiceLoader.load(EntityDataAccess.class).findFirst()
				.orElseThrow(() -> new IllegalStateException(
						"No EntityDataAccess on the classpath - the node's glue sources are missing"));
	}
}
