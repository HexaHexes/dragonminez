package com.dragonminez.common.stats;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;

import java.util.ServiceLoader;
import java.util.UUID;
import com.dragonminez.common.init.registry.RLCompat;

/**
 * Per-node server-side services consumed by {@link StatsData} (issue
 * HexaHexes/dragonminez#111): armor-enchantment recovery math, potion multipliers,
 * the permanent health modifier, modded dimension keys, and fusion/status cleanup.
 *
 * <p>The forge node delegates to the existing server classes ({@code TickHandler},
 * {@code PotionEffectHelper}, {@code StatsEvents}, {@code FusionLogic},
 * {@code TransformStatusHandler}); the fabric node serves neutral defaults until its
 * subsystems port.
 */
public interface StatsServerBridge {

	/** Total level of the given enchantment across the entity's armor. */
	int totalArmorEnchantmentLevel(Enchantment enchantment, LivingEntity entity);

	/** Recovery multiplier for a total enchantment level. */
	double recoveryMultiplier(int totalLevel);

	/** Per-level bonus applied to meditation-scaled regeneration. */
	double meditationBonusPerLevel();

	double applyStaminaRegenMultiplier(LivingEntity entity, double baseValue);

	double applyKiRegenMultiplier(LivingEntity entity, double baseValue);

	double multiplierFromEffect(LivingEntity entity, MobEffect effect, String effectName);

	double kamiBlessMultiplier(LivingEntity entity);

	/** Applies the max-health bonus modifier for the player's stats. */
	void applyHealthBonus(Player player);

	/** The UUID forge/node glue uses for the DMZ max-health attribute modifier. */
	UUID healthModifierUuid();

	/** The time-chamber dimension key (name-matched per node). */
	ResourceKey<Level> timeChamberKey();

	/** The otherworld dimension key (name-matched per node). */
	ResourceKey<Level> otherworldKey();

	/** Ends an active fusion for the player (no-op where the subsystem is not ported). */
	void endFusion(Player player, StatsData data, boolean returnItems);

	/** Clears persistent transformation form effects (no-op where not ported). */
	void clearPersistentFormEffects(Player player);

	static StatsServerBridge get() {
		return ServiceLoader.load(StatsServerBridge.class).findFirst()
				.orElseThrow(() -> new IllegalStateException(
						"No StatsServerBridge on the classpath - the node's glue sources are missing"));
	}

	/** Loader-neutral key for a mod dimension, shared by both nodes' impls. */
	static ResourceKey<Level> dimensionKey(String path) {
		return ResourceKey.create(Registries.DIMENSION,
				RLCompat.create(com.dragonminez.Reference.MOD_ID, path));
	}
}
