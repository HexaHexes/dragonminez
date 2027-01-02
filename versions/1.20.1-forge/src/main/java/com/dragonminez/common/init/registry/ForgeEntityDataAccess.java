package com.dragonminez.common.init.registry;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

/** The forge node's {@link EntityDataAccess}: the native {@code getPersistentData} map. */
public class ForgeEntityDataAccess implements EntityDataAccess {

	@Override
	public CompoundTag getPersistentData(Entity entity) {
		return entity.getPersistentData();
	}
}
