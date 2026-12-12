package com.dragonminez.common.wish;

import com.dragonminez.Env;
import com.dragonminez.LogUtil;
import com.dragonminez.common.dragonball.DragonBallDefinitions;
import com.dragonminez.common.dragonball.DragonBallPackManager;
import com.dragonminez.common.util.gson.GsonUtils;
import com.google.gson.JsonElement;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import org.jspecify.annotations.NonNull;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Loader-neutral wish registry (issue HexaHexes/dragonminez#111). The datapack
 * reload + client sync lifecycle is wired per node: forge glue subscribes
 * {@code OnDatapackSyncEvent}, fabric glue uses the lifecycle events.
 */
public class DragonWishRegistry extends SimpleJsonResourceReloadListener {
	public static final String ROOT_DIRECTORY = "dragonminez/dragonballs";
	public static final DragonWishRegistry INSTANCE = new DragonWishRegistry();
	@Getter
	private static Map<String, List<Wish>> serverWishes = Map.of();
	private static Map<String, List<Wish>> clientWishes = Map.of();

	private DragonWishRegistry() {
		super(GsonUtils.GSON, ROOT_DIRECTORY);
	}

	@Override
	protected void apply(@NonNull Map<ResourceLocation, JsonElement> ignored, @NonNull ResourceManager resourceManager, @NonNull ProfilerFiller profiler) {
		DragonBallPackManager.LoadedDefinitions external = DragonBallPackManager.loadAll();
		Map<String, List<Wish>> loaded = new LinkedHashMap<>(external.wishes);
		for (var dragon : DragonBallDefinitions.getDragons()) loaded.putIfAbsent(dragon.getId(), List.of());
		serverWishes = Map.copyOf(loaded);
		LogUtil.info(Env.COMMON, "Loaded {} dragon wish list(s) from the dragonballs system", serverWishes.size());
	}

	public static void setServerWishes(Map<String, List<Wish>> wishes) { serverWishes = Map.copyOf(wishes); }
	/** Client-side cache, populated by {@code SyncWishesS2C} on the client. */
	public static Map<String, List<Wish>> getClientWishes() { return clientWishes; }
	/** Client-side cache setter, called by {@code SyncWishesS2C} on the client. */
	public static void setClientWishes(Map<String, List<Wish>> wishes) { clientWishes = Map.copyOf(wishes); }
}
