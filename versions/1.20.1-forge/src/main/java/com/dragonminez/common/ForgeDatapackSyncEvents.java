package com.dragonminez.common;

import com.dragonminez.Reference;
import com.dragonminez.common.network.NetworkHandler;
import com.dragonminez.common.network.S2C.SyncSpacePodDestinationsS2C;
import com.dragonminez.common.network.S2C.SyncWishesS2C;
import com.dragonminez.common.spacepod.SpacePodDestinationRegistry;
import com.dragonminez.common.wish.DragonWishRegistry;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.OnDatapackSyncEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

/**
 * The forge node's datapack-sync bridge (issue HexaHexes/dragonminez#111): pushes
 * the wish + space-pod destination registries to players on join and on datapack
 * reload. The registries themselves are loader-neutral; the fabric node wires the
 * same pushes through its lifecycle events.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeDatapackSyncEvents {

	private ForgeDatapackSyncEvents() {}

	/** Pushes the current space-pod destinations to one player. */
	public static void syncToPlayer(ServerPlayer player) {
		NetworkHandler.sendToPlayer(new SyncSpacePodDestinationsS2C(SpacePodDestinationRegistry.getServerDestinations()), player);
	}

	@SubscribeEvent
	public static void onDatapackSync(OnDatapackSyncEvent event) {
		if (event.getPlayer() != null) {
			pushTo(event.getPlayer());
			return;
		}
		for (ServerPlayer player : event.getPlayerList().getPlayers()) {
			pushTo(player);
		}
	}

	private static void pushTo(ServerPlayer player) {
		NetworkHandler.sendToPlayer(new SyncWishesS2C(DragonWishRegistry.getServerWishes()), player);
		List<com.dragonminez.common.spacepod.SpacePodDestinationDefinition> destinations =
				SpacePodDestinationRegistry.getServerDestinations();
		NetworkHandler.sendToPlayer(new SyncSpacePodDestinationsS2C(destinations), player);
	}
}
