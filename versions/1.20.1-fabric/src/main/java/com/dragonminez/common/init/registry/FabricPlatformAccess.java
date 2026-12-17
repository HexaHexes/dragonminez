package com.dragonminez.common.init.registry;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

/**
 * The fabric node's {@link PlatformAccess}: resolves the standard directories through
 * Fabric Loader (issue HexaHexes/dragonminez#111).
 */
public class FabricPlatformAccess implements PlatformAccess {

	@Override
	public Path gameDir() {
		return FabricLoader.getInstance().getGameDir();
	}

	@Override
	public Path configDir() {
		return FabricLoader.getInstance().getConfigDir();
	}

	@Override
	public void openMenu(net.minecraft.server.level.ServerPlayer player, net.minecraft.world.MenuProvider provider, net.minecraft.core.BlockPos pos) {
		player.openMenu(provider);
	}

	@Override
	public boolean isClient() {
		return net.fabricmc.loader.api.FabricLoader.getInstance().getEnvironmentType() == net.fabricmc.api.EnvType.CLIENT;
	}

	@Override
	public boolean isModLoaded(String modId) {
		return net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded(modId);
	}

	@Override
	@org.jetbrains.annotations.Nullable
	public net.minecraft.server.MinecraftServer getServer() {
		// on a dedicated server the game instance IS the server; on the client it is
		// the client instance, which is not a MinecraftServer
		return net.fabricmc.loader.api.FabricLoader.getInstance().getGameInstance() instanceof net.minecraft.server.MinecraftServer server
				? server
				: null;
	}
}
