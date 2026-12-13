package com.dragonminez.fabric;

import com.dragonminez.Env;
import com.dragonminez.LogUtil;
import com.dragonminez.common.network.FabricTransport;
import net.fabricmc.api.ClientModInitializer;

/**
 * The fabric node's client entrypoint: registers the clientbound packet
 * receivers. A top-level class (not an inner class of
 * {@link DragonMineZFabric}) because the {@code $} of an inner-class name is
 * expanded as a Groovy template property by the {@code fabric.mod.json}
 * template pipeline.
 */
public class DragonMineZFabricClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		LogUtil.info(Env.CLIENT, "Initializing DragonMineZ client (Fabric)...");
		FabricTransport.setupClient();
		LogUtil.info(Env.CLIENT, "DragonMineZ client initialized");
	}
}
