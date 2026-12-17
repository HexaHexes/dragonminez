package com.dragonminez;

import com.dragonminez.client.DMZClient;
import com.dragonminez.common.DMZCommon;
import com.dragonminez.server.DMZServer;
import com.dragonminez.common.ForgeDMZBusListeners;
import com.dragonminez.common.ForgeVanillaEventHooks;
import com.dragonminez.server.world.feature.DemonRealmFeatures;
import com.dragonminez.server.world.feature.OtherworldFeatures;
import com.dragonminez.server.world.feature.OverworldFeatures;
import com.dragonminez.server.world.feature.SacredKaiFeatures;
import com.dragonminez.server.world.structure.helper.MainStructureTypes;
import com.dragonminez.server.world.structure.placement.MainStructurePlacements;
import com.dragonminez.server.world.structure.processor.MainStructureProcessors;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModFileInfo;

@Mod(Reference.MOD_ID)
public class DragonMineZ {

	public DragonMineZ() {
		checkIncompatibility("legendarytooltips", "Legendary Tooltips");
		checkIncompatibility("epicfight", "Epic Fight");
		checkIncompatibility("bettercombat", "Better Combat");

		LogUtil.info(Env.COMMON, "Initializing DragonMineZ...");

		DMZCommon.init();

		ForgeDMZBusListeners.registerAll();
		ForgeVanillaEventHooks.registerAll();
		com.dragonminez.common.stats.ForgeDynamicGrowthHooks.register();
		com.dragonminez.common.init.registry.ForgeMultipartAccess.register();
		com.dragonminez.common.ForgeDMZPermissions.register();
		com.dragonminez.common.ForgeKiShareEvents.register();

		// Worldgen registrar classes are not part of the common init chain; their entries
		// must be present before the registry events fire, and datagen/biome bootstrap
		// touches them lazily on worker threads where the mod event bus is already gone.
		DemonRealmFeatures.register();
		OverworldFeatures.register();
		SacredKaiFeatures.register();
		OtherworldFeatures.register();
		MainStructureTypes.register();
		MainStructurePlacements.register();
		MainStructureProcessors.register();

		DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> DMZClient::init);
		DistExecutor.unsafeRunWhenOn(Dist.DEDICATED_SERVER, () -> DMZServer::init);

		LogUtil.info(Env.COMMON, "DragonMineZ initialized successfully");
	}

	private void checkIncompatibility(String modId, String modName) {
		if (ModList.get().isLoaded(modId)) {
			String jarName = modId + ".jar";
			IModFileInfo fileInfo = ModList.get().getModFileById(modId);
			if (fileInfo != null && fileInfo.getFile() != null) jarName = fileInfo.getFile().getFileName();
			throw new IllegalStateException("§cIncompatibility Error: §eDragonMineZ §ccannot be loaded alongside §e" + modName + "§c. Please remove the §6" + jarName + " §cfile from your mods folder to continue.");
		}
	}
}