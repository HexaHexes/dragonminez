package com.dragonminez.common.stats;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;

import java.util.UUID;

/**
 * The fabric node's {@link StatsServerBridge}: neutral defaults until the fabric
 * subsystems port — zero enchantment/recovery scaling, no potion multipliers, no
 * health modifier, and the dimension keys rebuilt by name so dimension checks stay
 * consistent with the datapack (issue HexaHexes/dragonminez#111).
 */
public class FabricStatsServerBridge implements StatsServerBridge {

	@Override
	public int totalArmorEnchantmentLevel(Enchantment enchantment, LivingEntity entity) {
		return 0;
	}

	@Override
	public double recoveryMultiplier(int totalLevel) {
		return 1.0;
	}

	@Override
	public double meditationBonusPerLevel() {
		return 0.05;
	}

	@Override
	public double applyStaminaRegenMultiplier(LivingEntity entity, double baseValue) {
		return baseValue;
	}

	@Override
	public double applyKiRegenMultiplier(LivingEntity entity, double baseValue) {
		return baseValue;
	}

	@Override
	public double multiplierFromEffect(LivingEntity entity, MobEffect effect, String effectName) {
		return 1.0;
	}

	@Override
	public double kamiBlessMultiplier(LivingEntity entity) {
		return 1.0;
	}

	@Override
	public void applyHealthBonus(Player player) {
	}

	@Override
	public UUID healthModifierUuid() {
		return UUID.fromString("b065b873-f4c8-4a0f-aa8c-6e778cd410e0");
	}

	@Override
	public ResourceKey<Level> timeChamberKey() {
		return StatsServerBridge.dimensionKey("time_chamber");
	}

	@Override
	public ResourceKey<Level> otherworldKey() {
		return StatsServerBridge.dimensionKey("otherworld");
	}

	@Override
	public void endFusion(Player player, StatsData data, boolean returnItems) {
	}

	@Override
	public void clearPersistentFormEffects(Player player) {
	}
}
