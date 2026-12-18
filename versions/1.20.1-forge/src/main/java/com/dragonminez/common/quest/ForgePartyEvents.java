package com.dragonminez.common.quest;

import com.dragonminez.Reference;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * The forge node's party-lifecycle wiring (issue HexaHexes/dragonminez#111):
 * the {@code @SubscribeEvent} handlers that used to live on
 * {@code PartyManager}, delegating to its loader-neutral methods.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID)
public final class ForgePartyEvents {

	@SubscribeEvent
	public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
		PartyManager.onPlayerLogout(event.getEntity());
	}

	@SubscribeEvent
	public static void onServerStarted(ServerStartedEvent event) {
		PartyManager.onServerStarted(event.getServer());
	}

	@SubscribeEvent
	public static void onServerStopped(ServerStoppedEvent event) {
		PartyManager.onServerStopped();
	}
}
