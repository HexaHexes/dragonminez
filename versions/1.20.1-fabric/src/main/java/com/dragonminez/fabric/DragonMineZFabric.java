package com.dragonminez.fabric;

import com.dragonminez.Env;
import com.dragonminez.LogUtil;
import com.dragonminez.common.DMZCommon;
import com.dragonminez.common.combat.util.FabricKiTerrainDestructionEvents;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.api.ModInitializer;

/**
 * The fabric node's entrypoint: wires the shared init chain onto Fabric's lifecycle.
 * Replaces the forge node's {@code @Mod} class for this target.
 */
public class DragonMineZFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		LogUtil.info(Env.COMMON, "Initializing DragonMineZ (Fabric)...");
		FabricKiTerrainDestructionEvents.register();
		DMZCommon.init();
		LogUtil.info(Env.COMMON, "DragonMineZ initialized successfully");
	}

	/** Client-only registration: the clientbound packet receivers. */
	public static class Client implements ClientModInitializer {
		@Override
		@Environment(EnvType.CLIENT)
		public void onInitializeClient() {
			LogUtil.info(Env.CLIENT, "Initializing DragonMineZ client (Fabric)...");
			FabricTransport.setupClient();
			LogUtil.info(Env.CLIENT, "DragonMineZ client initialized");
		}
	}
}
