package com.dragonminez.common.init.registry;

import java.util.ServiceLoader;


/**
 * Discovery for the per-node platform services. Each node's source tree ships exactly
 * one implementation per service interface, declared in its
 * {@code META-INF/services} - the shared sources never import loader classes (issue
 * HexaHexes/dragonminez#111).
 */
public final class ModPlatforms {

	private static ModRegistrar registrar;

	private ModPlatforms() {}

	public static synchronized ModRegistrar registrar() {
		if (registrar == null) {
			registrar = ServiceLoader.load(ModRegistrar.class).findFirst()
					.orElseThrow(() -> new IllegalStateException(
							"No ModRegistrar on the classpath - the node's glue sources are missing"));
		}
		return registrar;
	}

	/** The game directory ({@code FMLPaths.GAMEDIR} / {@code FabricLoader.getGameDir()}). */
	public static java.nio.file.Path gameDir() {
		return PlatformAccess.get().gameDir();
	}

	/** The config directory ({@code FMLPaths.CONFIGDIR} / {@code FabricLoader.getConfigDir()}). */
	public static java.nio.file.Path configDir() {
		return PlatformAccess.get().configDir();
	}

	/**
	 * Opens a modded menu server-side (forge: {@code NetworkHooks.openScreen} with the
	 * pos-encoded screen data; fabric: vanilla {@code openMenu}).
	 */
	public static void openMenu(net.minecraft.server.level.ServerPlayer player, net.minecraft.world.MenuProvider provider, net.minecraft.core.BlockPos pos) {
		PlatformAccess.get().openMenu(player, provider, pos);
	}

	/** True when running on the client distribution. */
	public static boolean isClient() {
		return PlatformAccess.get().isClient();
	}

	/** The running server instance, or {@code null} when none is running in this JVM. */
	@org.jetbrains.annotations.Nullable
	public static net.minecraft.server.MinecraftServer getServer() {
		return PlatformAccess.get().getServer();
	}
}
