package com.dragonminez;

import com.dragonminez.common.init.registry.NeoForgeRegistrar;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import software.bernie.geckolib.GeckoLib;

/**
 * The neoforge node's entrypoint (issue #106, phase 2).
 *
 * <p><strong>Interim state</strong>: the shared {@code DMZCommon} init chain
 * references subsystems that are excluded from this node's compile, so the
 * bootstrap runs each init step reflectively and skips the ones whose classes
 * are absent - the same resilient pattern the fabric entrypoint uses. The
 * steps light up as the port converges the node's exclusion gate; when the
 * full chain compiles, the loop is replaced by a direct
 * {@code DMZCommon.init()} call.
 */
@Mod(Reference.MOD_ID)
public class NeoForgeDragonMineZ {

	/** The shared init chain in {@code DMZCommon.init()} order: {@code [name, className, methodName]}. */
	private static final String[][] INIT_STEPS = {
			{"ConfigManager", "com.dragonminez.common.config.ConfigManager", "initialize"},
			{"QuestRegistry", "com.dragonminez.common.quest.QuestRegistry", "init"},
			{"WishManager", "com.dragonminez.common.wish.WishManager", "init"},
			{"MainAttributes", "com.dragonminez.common.init.MainAttributes", "init"},
			{"EntityAttributes", "com.dragonminez.common.init.EntityAttributes", "init"},
			{"MainBlocks", "com.dragonminez.common.init.MainBlocks", "register"},
			{"MainBlockEntities", "com.dragonminez.common.init.MainBlockEntities", "register"},
			{"MainItems", "com.dragonminez.common.init.MainItems", "register"},
			{"MainFluids", "com.dragonminez.common.init.MainFluids", "register"},
			{"MainSounds", "com.dragonminez.common.init.MainSounds", "register"},
			{"MainTabs", "com.dragonminez.common.init.MainTabs", "register"},
			{"MainEntities", "com.dragonminez.common.init.MainEntities", "register"},
			{"MainVillagers", "com.dragonminez.common.init.MainVillagers", "register"},
			{"MainParticles", "com.dragonminez.common.init.MainParticles", "register"},
			{"MainRecipes", "com.dragonminez.common.init.MainRecipes", "register"},
			{"MainMenus", "com.dragonminez.common.init.MainMenus", "register"},
			{"MainEffects", "com.dragonminez.common.init.MainEffects", "register"},
			{"MainPotions", "com.dragonminez.common.init.MainPotions", "register"},
			{"MainEnchants", "com.dragonminez.common.init.MainEnchants", "register"},
			{"MainLootModifiers", "com.dragonminez.common.init.MainLootModifiers", "register"},
			{"MainGameRules", "com.dragonminez.common.init.MainGameRules", "register"},
			{"MainDamageTypes", "com.dragonminez.common.init.MainDamageTypes", "register"},
	};

	public NeoForgeDragonMineZ(ModContainer container) {
		IEventBus modBus = container.getEventBus();
		NeoForgeRegistrar.attach(modBus);
		com.dragonminez.common.network.NeoForgeTransport.attach(modBus);

		com.dragonminez.LogUtil.info(Env.COMMON, "Initializing DragonMineZ (NeoForge)...");
		for (String[] step : INIT_STEPS) {
			initStep(step[0], step[1], step[2]);
		}
		// GeckoLib 4.7.4's neoforge build self-initializes through its own
		// mod entrypoint - no bootstrap call needed here.
		com.dragonminez.LogUtil.info(Env.COMMON, "DragonMineZ initialized");
	}

	/**
	 * Runs one init step reflectively, skipping it when its class is not
	 * compiled into this node ({@link ClassNotFoundException} /
	 * {@link LinkageError}). Other failures are logged, not fatal: the forge
	 * 1.20.1 node is the correctness reference for the full chain.
	 */
	private static void initStep(String name, String className, String methodName) {
		try {
			Class.forName(className).getMethod(methodName).invoke(null);
		} catch (Throwable t) {
			Throwable root = t;
			while (root.getCause() != null) root = root.getCause();
			com.dragonminez.LogUtil.warn(Env.COMMON, "Init step {} unavailable on this loader: {} (root cause: {})",
					name, t.toString(), root.toString());
		}
	}
}
