package com.dragonminez.server.events.players.combat;

import com.dragonminez.Reference;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * The forge node's strike-event wiring (issue HexaHexes/dragonminez#111):
 * the {@code @SubscribeEvent} handlers that used to live on
 * {@code StrikeAttackHandler}, delegating to its loader-neutral methods.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeStrikeAttackHandler {

	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		if (event.player instanceof ServerPlayer player) StrikeAttackHandler.onPlayerTick(player);
	}

	@SubscribeEvent
	public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
		StrikeAttackHandler.onPlayerLoggedOut(event.getEntity());
	}

	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		StrikeAttackHandler.onPlayerLoggedIn(event.getEntity());
	}
}
