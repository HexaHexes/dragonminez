package com.dragonminez.common.init.registry;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The fabric node's {@link EntityDataAccess}: a session map keyed by entity
 * UUID, returning the live tag (the mutations persist in the map - the same
 * semantics as forge's custom persistent data). Session-scoped by design:
 * forge's custom persistent data does not survive restarts either unless
 * explicitly copied.
 */
public class FabricEntityDataAccess implements EntityDataAccess {

	private static final Map<UUID, CompoundTag> DATA = new ConcurrentHashMap<>();

	@Override
	public CompoundTag getPersistentData(Entity entity) {
		return DATA.computeIfAbsent(entity.getUUID(), id -> new CompoundTag());
	}
}
