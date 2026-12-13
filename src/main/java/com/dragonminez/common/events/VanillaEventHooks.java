package com.dragonminez.common.events;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Loader-neutral hooks for the vanilla entity lifecycle events that fabric lacks
 * cancelable equivalents for (issue HexaHexes/dragonminez#111).
 *
 * <p>The shared mixins inject into the vanilla methods on BOTH loaders and call
 * these hooks. On forge, the hooks replace the equivalent {@code @SubscribeEvent}
 * handlers (no double-handling — the forge handlers are removed when the hooks
 * are registered). On fabric, the hooks are registered by the fabric glue as its
 * server subsystems port.
 *
 * <p>Until a hook is registered, the default behavior is "don't cancel" —
 * matching vanilla.
 */
public final class VanillaEventHooks {

	private VanillaEventHooks() {}

	/**
	 * Called at {@code LivingEntity#die(DamageSource)} HEAD. Return true to prevent
	 * the death (the entity survives with the damage already applied).
	 */
	private static BiPredicate<LivingEntity, DamageSource> deathHandler = (entity, source) -> false;

	/**
	 * Called at {@code LivingEntity#heal(float)} HEAD. Return true to prevent
	 * the heal.
	 */
	private static Predicate<LivingEntity> healHandler = entity -> false;

	/** Called when a player joins the server (after entity placement). */
	private static Consumer<Player> loginHandler = player -> {};

	/** Called when a player disconnects from the server. */
	private static Consumer<Player> logoutHandler = player -> {};

	/** Called when a player respawns (after the new entity is placed). */
	private static Consumer<Player> respawnHandler = player -> {};

	public static void registerDeathHandler(BiPredicate<LivingEntity, DamageSource> handler) {
		deathHandler = handler;
	}

	public static void registerHealHandler(Predicate<LivingEntity> handler) {
		healHandler = handler;
	}

	public static void registerLoginHandler(Consumer<Player> handler) {
		loginHandler = handler;
	}

	public static void registerLogoutHandler(Consumer<Player> handler) {
		logoutHandler = handler;
	}

	public static void registerRespawnHandler(Consumer<Player> handler) {
		respawnHandler = handler;
	}

	/**
	 * Fires the death hook. Returns true if a registered handler canceled the death.
	 */
	public static boolean fireDeath(LivingEntity entity, DamageSource source) {
		return deathHandler.test(entity, source);
	}

	/**
	 * Fires the heal hook. Returns true if a registered handler canceled the heal.
	 */
	public static boolean fireHeal(LivingEntity entity) {
		return healHandler.test(entity);
	}

	/** Fires the login hook. */
	public static void fireLogin(Player player) {
		loginHandler.accept(player);
	}

	/** Fires the logout hook. */
	public static void fireLogout(Player player) {
		logoutHandler.accept(player);
	}

	/** Fires the respawn hook. */
	public static void fireRespawn(Player player) {
		respawnHandler.accept(player);
	}
}
