package com.dragonminez.common.stats;

import com.dragonminez.Reference;
import com.dragonminez.server.events.players.StatsEvents;
import com.dragonminez.server.events.players.TickHandler;
import com.dragonminez.server.events.players.statuseffect.TransformStatusHandler;
import com.dragonminez.server.util.FusionLogic;
import com.dragonminez.server.util.PotionEffectHelper;
import com.dragonminez.common.world.ModDimensions;
import com.dragonminez.server.world.dimension.HTCDimension;
import com.dragonminez.server.world.dimension.OtherworldDimension;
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
 * The forge node's {@link StatsServerBridge}: delegates to the existing server classes
 * ({@code TickHandler}, {@code PotionEffectHelper}, {@code StatsEvents},
 * {@code FusionLogic}, {@code TransformStatusHandler}) so runtime behavior is
 * identical to the pre-migration line (issue HexaHexes/dragonminez#111).
 */
public class ForgeStatsServerBridge implements StatsServerBridge {

	@Override
	public int totalArmorEnchantmentLevel(Enchantment enchantment, LivingEntity entity) {
		return TickHandler.getTotalArmorEnchantmentLevel(enchantment, entity);
	}

	@Override
	public double recoveryMultiplier(int totalLevel) {
		return TickHandler.getRecoveryMultiplier(totalLevel);
	}

	@Override
	public double meditationBonusPerLevel() {
		return TickHandler.MEDITATION_BONUS_PER_LEVEL;
	}

	@Override
	public double applyStaminaRegenMultiplier(LivingEntity entity, double baseValue) {
		return PotionEffectHelper.applyStaminaRegenMultiplier(entity, baseValue);
	}

	@Override
	public double applyKiRegenMultiplier(LivingEntity entity, double baseValue) {
		return PotionEffectHelper.applyKiRegenMultiplier(entity, baseValue);
	}

	@Override
	public double multiplierFromEffect(LivingEntity entity, MobEffect effect, String effectName) {
		return PotionEffectHelper.getMultiplierFromEffect(entity, effect, effectName);
	}

	@Override
	public double kamiBlessMultiplier(LivingEntity entity) {
		return PotionEffectHelper.getKamiBlessMultiplier(entity);
	}

	@Override
	public void applyHealthBonus(Player player) {
		if (player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
			StatsEvents.applyHealthBonus(serverPlayer);
		}
	}

	@Override
	public UUID healthModifierUuid() {
		return StatsEvents.DMZ_HEALTH_MODIFIER_UUID;
	}

	@Override
	public ResourceKey<Level> timeChamberKey() {
		return ModDimensions.HTC_KEY;
	}

	@Override
	public ResourceKey<Level> otherworldKey() {
		return ModDimensions.OTHERWORLD_KEY;
	}

	@Override
	public void endFusion(Player player, StatsData data, boolean returnItems) {
		if (player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
			FusionLogic.endFusion(serverPlayer, data, returnItems);
		}
	}

	@Override
	public void clearPersistentFormEffects(Player player) {
		if (player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
			TransformStatusHandler.clearAllPersistentFormEffects(serverPlayer);
		}
	}
}
