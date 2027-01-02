package com.dragonminez.common.init.registry;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

/** The neoforge node's {@link EntityDataAccess}: the native {@code getPersistentData} map. */
public class NeoForgeEntityDataAccess implements EntityDataAccess {

	@Override
	public CompoundTag getPersistentData(Entity entity) {
		return entity.getPersistentData();
	}
}
