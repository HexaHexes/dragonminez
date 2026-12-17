package com.dragonminez.common.init.registry;

import org.jetbrains.annotations.Nullable;

import java.nio.file.Path;
import java.util.ServiceLoader;

/**
 * Loader-neutral filesystem accessors for the standard mod directories (issue
 * HexaHexes/dragonminez#111). The forge node resolves them through FML's
 * {@code FMLPaths}, the fabric node through {@code FabricLoader} - each node ships
 * one implementation via {@code META-INF/services}.
 */
public interface PlatformAccess {

	Path gameDir();

	Path configDir();

	/**
	 * Opens a modded menu server-side. Forge routes through {@code NetworkHooks}
	 * (its screen-network handshake encodes the {@code BlockPos} for the client
	 * menu); fabric uses the vanilla {@code openHandledScreen}.
	 */
	void openMenu(net.minecraft.server.level.ServerPlayer player, net.minecraft.world.MenuProvider provider, net.minecraft.core.BlockPos pos);

	/** True when running on the client distribution (forge {@code FMLEnvironment.dist}, fabric {@code FabricLoader.getEnvironmentType()}). */
	boolean isClient();

	/** Whether the optional mod with the given id is loaded (forge/neoforge {@code ModList.isLoaded}, fabric {@code FabricLoader.isModLoaded}). */
	boolean isModLoaded(String modId);

	/**
	 * The running server instance, or {@code null} when none is running in this JVM
	 * (forge {@code ServerLifecycleHooks.getCurrentServer()}; fabric: the game
	 * instance when it is a {@code MinecraftServer}).
	 */
	@Nullable
	net.minecraft.server.MinecraftServer getServer();

	static PlatformAccess get() {
		return ServiceLoader.load(PlatformAccess.class).findFirst()
				.orElseThrow(() -> new IllegalStateException(
						"No PlatformAccess on the classpath - the node's glue sources are missing"));
	}
}
