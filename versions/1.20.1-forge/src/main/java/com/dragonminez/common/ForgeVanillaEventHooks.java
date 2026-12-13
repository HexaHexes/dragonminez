package com.dragonminez.common;

import com.dragonminez.common.events.VanillaEventHooks;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.server.util.BabaReviveService;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/**
 * The forge node's {@link VanillaEventHooks} registration (issue
 * HexaHexes/dragonminez#111): replaces the equivalent {@code @SubscribeEvent}
 * handlers in BabaReviveEvents (which are removed — the shared mixins now
 * intercept the vanilla methods on both loaders, so there is no
 * double-handling).
 */
public final class ForgeVanillaEventHooks {

	private ForgeVanillaEventHooks() {}

	/** Idempotent registration from the mod constructor. */
	public static synchronized void registerAll() {
		VanillaEventHooks.registerDeathHandler(ForgeVanillaEventHooks::onDeath);
		VanillaEventHooks.registerHealHandler(ForgeVanillaEventHooks::onHeal);
		VanillaEventHooks.registerLoginHandler(ForgeVanillaEventHooks::onLogin);
		VanillaEventHooks.registerLogoutHandler(ForgeVanillaEventHooks::onLogout);
		VanillaEventHooks.registerRespawnHandler(ForgeVanillaEventHooks::onRespawn);
	}

	private static void onLogin(Player player) {
		com.dragonminez.server.events.players.TickHandler.onPlayerLogin(
				new net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent(player));
	}

	private static void onLogout(Player player) {
		com.dragonminez.server.events.players.TickHandler.onPlayerLogout(
				new net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent(player));
	}

	private static void onRespawn(Player player) {
		com.dragonminez.server.events.players.TickHandler.onPlayerRespawn(
				new net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent(player, false));
	}

	private static boolean onDeath(LivingEntity entity, net.minecraft.world.damagesource.DamageSource source) {
		if (!(entity instanceof net.minecraft.server.level.ServerPlayer player) || player.level().isClientSide) return false;
		if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return false;
		com.dragonminez.common.stats.StatsData stats = com.dragonminez.common.stats.StatsProvider.get(player).orElse(null);
		if (stats == null || !BabaReviveService.tryKnockOut(player, stats, source)) return false;
		player.setHealth(1.0F);
		return true;
	}

	private static boolean onHeal(LivingEntity entity) {
		if (!(entity instanceof Player player) || player.level().isClientSide) return false;
		return com.dragonminez.common.stats.StatsProvider.get(player)
				.map(data -> BabaReviveService.isHealingBlocked(data))
				.orElse(false);
	}
}
