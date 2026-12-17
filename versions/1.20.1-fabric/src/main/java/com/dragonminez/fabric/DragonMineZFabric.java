package com.dragonminez.fabric;

import com.dragonminez.Env;
import com.dragonminez.LogUtil;
import net.fabricmc.api.ModInitializer;
import software.bernie.geckolib.GeckoLib;

/**
 * The fabric node's entrypoint: wires the shared init chain onto Fabric's lifecycle.
 * Replaces the forge node's {@code @Mod} class for this target.
 *
 * <p><strong>Interim state</strong> (issue HexaHexes/dragonminez#111): the shared
 * {@code DMZCommon} init chain references subsystems that are still excluded from
 * the fabric compile (the server tree and its SCC chain). Until those land, this
 * entrypoint runs each init step reflectively and skips the ones whose classes are
 * not compiled into this node, so the mod boots with everything that is available.
 * Each skipped step is logged; the steps light up automatically as the port
 * un-excludes them. When the full chain compiles on fabric, this loop is replaced
 * by a direct {@code DMZCommon.init()} call (the forge node's verified path).
 */
public class DragonMineZFabric implements ModInitializer {

	/**
	 * The shared init chain, in {@code DMZCommon.init()} order, as
	 * {@code [name, className, methodName]} triples. Loader-neutral data: no
	 * compile-time references to the (partially excluded) init classes.
	 */
	private static final String[][] INIT_STEPS = {
			{"ConfigManager", "com.dragonminez.common.config.ConfigManager", "initialize"},
			{"QuestRegistry", "com.dragonminez.common.quest.QuestRegistry", "init"},
			{"WishManager", "com.dragonminez.common.wish.WishManager", "init"},
			{"NetworkHandler", "com.dragonminez.common.network.NetworkHandler", "register"},
			{"MainAttributes", "com.dragonminez.common.init.MainAttributes", "init"},
			{"EntityAttributes", "com.dragonminez.common.init.EntityAttributes", "init"},
			{"GenericAttributes", "com.dragonminez.common.stats.GenericAttributes", "raiseAttributeMaxima"},
			{"MainBlocks", "com.dragonminez.common.init.MainBlocks", "register"},
			{"MainBlockEntities", "com.dragonminez.common.init.MainBlockEntities", "register"},
			{"MainItems", "com.dragonminez.common.init.MainItems", "register"},
			{"MainFluids", "com.dragonminez.common.init.MainFluids", "register"},
			{"MainSounds", "com.dragonminez.common.init.MainSounds", "register"},
			{"MainTabs", "com.dragonminez.common.init.MainTabs", "register"},
			{"MainEntities", "com.dragonminez.common.init.MainEntities", "register"},
			{"MainEntitiesSpawnPlacements", "com.dragonminez.common.init.MainEntities", "registerSpawnPlacements"},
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

	@Override
	public void onInitialize() {
		LogUtil.info(Env.COMMON, "Initializing DragonMineZ (Fabric)...");
		initStep("KiTerrainDestructionEvents", "com.dragonminez.common.combat.util.FabricKiTerrainDestructionEvents", "register");
		registerRacialAbilities();
		for (String[] step : INIT_STEPS) {
			initStep(step[0], step[1], step[2]);
		}
		GeckoLib.initialize();
		LogUtil.info(Env.COMMON, "DragonMineZ initialized");
	}

	/**
	 * Runs one init step reflectively, skipping it when its class is not compiled
	 * into this node ({@link ClassNotFoundException} / {@link LinkageError}) so the
	 * boot survives the interim exclusions. Other failures are logged, not fatal:
	 * the forge node is the correctness reference for the full chain. The cause
	 * chain is unwrapped to the root so initializer errors report the real reason.
	 */
	private static void initStep(String name, String className, String methodName) {
		try {
			Class.forName(className).getMethod(methodName).invoke(null);
		} catch (Throwable t) {
			Throwable root = t;
			while (root.getCause() != null) root = root.getCause();
			LogUtil.warn(Env.COMMON, "Init step {} unavailable on this loader: {} (root cause: {})",
					name, t.toString(), root.toString());
		}
	}

	/**
	 * Registers the racial abilities reflectively (the registry and impls are
	 * excluded from the interim fabric compile; the step no-ops until they land).
	 */
	private static void registerRacialAbilities() {
		try {
			Class<?> registry = Class.forName("com.dragonminez.common.racial.RacialRegistry");
			java.lang.reflect.Method register = registry.getMethod("register",
					Class.forName("com.dragonminez.common.racial.RacialAbility"));
			for (String impl : new String[]{
					"SaiyanZenkai", "NamekAssimilation", "MajinAbsorption", "HumanAdaptation",
					"FrostDemonReserve", "BioAndroidEvolution", "GlindDivinity"}) {
				Object ability = Class.forName("com.dragonminez.common.racial.impl." + impl)
						.getDeclaredConstructor().newInstance();
				register.invoke(null, ability);
			}
		} catch (Throwable t) {
			LogUtil.warn(Env.COMMON, "Racial abilities unavailable on this loader: {}", t.toString());
		}
	}

}
