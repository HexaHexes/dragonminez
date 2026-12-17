package com.dragonminez.common.init.registry;

import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.nio.file.Path;

/**
 * The neoforge node's {@link PlatformAccess} (issue #106, phase 2): the
 * FML/neoforge equivalents of the loader-neutral accessors. Registered via
 * {@code META-INF/services}.
 */
public final class NeoForgePlatformAccess implements PlatformAccess {

	@Override
	public Path gameDir() {
		return FMLPaths.GAMEDIR.get();
	}

	@Override
	public Path configDir() {
		return FMLPaths.CONFIGDIR.get();
	}

	@Override
	public void openMenu(ServerPlayer player, MenuProvider provider, BlockPos pos) {
		// The neoforge ServerPlayer patch carries the menu's BlockPos handshake
		// directly - the forge NetworkHooks hop is folded into openMenu here.
		player.openMenu(provider, pos);
	}

	@Override
	public boolean isClient() {
		return FMLEnvironment.dist.isClient();
	}

	@Override
	public boolean isModLoaded(String modId) {
		return net.neoforged.fml.ModList.get().isLoaded(modId);
	}

	@Override
	public MinecraftServer getServer() {
		return ServerLifecycleHooks.getCurrentServer();
	}
}
