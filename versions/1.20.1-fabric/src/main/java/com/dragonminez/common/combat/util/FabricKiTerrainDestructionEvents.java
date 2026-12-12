package com.dragonminez.common.combat.util;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.minecraft.server.level.ServerLevel;

/**
 * The fabric node's event bridge for {@link KiTerrainDestruction}: drives the
 * loader-neutral drain/cleanup lifecycle from Fabric's lifecycle events (issue
 * HexaHexes/dragonminez#111). Registered from the fabric entrypoint.
 */
public final class FabricKiTerrainDestructionEvents {

	private static boolean registered;

	private FabricKiTerrainDestructionEvents() {}

	/** Idempotent registration from the fabric entrypoint's init chain. */
	public static synchronized void register() {
		if (registered) return;
		registered = true;
		ServerTickEvents.END_WORLD_TICK.register(world -> KiTerrainDestruction.tickLevel((ServerLevel) world));
		ServerWorldEvents.UNLOAD.register((server, world) -> KiTerrainDestruction.unloadLevel((ServerLevel) world));
		ServerLifecycleEvents.SERVER_STOPPED.register(server -> KiTerrainDestruction.serverStopped());
	}
}
