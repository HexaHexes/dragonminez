package com.dragonminez.common.init.registry;

import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Path;

/**
 * The forge node's {@link PlatformAccess}: resolves the standard directories through
 * FML's {@code FMLPaths} (issue HexaHexes/dragonminez#111).
 */
public class ForgePlatformAccess implements PlatformAccess {

	@Override
	public Path gameDir() {
		return FMLPaths.GAMEDIR.get();
	}

	@Override
	public Path configDir() {
		return FMLPaths.CONFIGDIR.get();
	}

	@Override
	public void openMenu(net.minecraft.server.level.ServerPlayer player, net.minecraft.world.MenuProvider provider, net.minecraft.core.BlockPos pos) {
		net.minecraftforge.network.NetworkHooks.openScreen(player, provider, pos);
	}

	@Override
	public boolean isClient() {
		return net.minecraftforge.fml.loading.FMLEnvironment.dist.isClient();
	}

	@Override
	public boolean isModLoaded(String modId) {
		return net.minecraftforge.fml.ModList.get().isLoaded(modId);
	}

	@Override
	@org.jetbrains.annotations.Nullable
	public net.minecraft.server.MinecraftServer getServer() {
		return net.minecraftforge.server.ServerLifecycleHooks.getCurrentServer();
	}
}
