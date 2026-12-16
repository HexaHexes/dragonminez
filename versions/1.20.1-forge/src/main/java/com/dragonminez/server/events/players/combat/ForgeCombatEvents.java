package com.dragonminez.server.events.players.combat;

import com.dragonminez.Reference;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityLeaveLevelEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * The forge node's combat-event wiring (issue HexaHexes/dragonminez#111):
 * the {@code @SubscribeEvent} handlers that used to live on
 * {@code CombatEvent}, delegating to its loader-neutral methods and
 * applying the returned outcomes back onto the forge events. The
 * priorities match the original annotations (the hurt pipeline runs
 * HIGH; the damage overrides run LOWEST so they observe the final
 * amount; the protection vetoes run HIGHEST).
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeCombatEvents {

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onLivingHurt(LivingHurtEvent event) {
		CombatEvent.HurtResult result = CombatEvent.onLivingHurt(event.getEntity(), event.getSource(), event.getAmount());
		if (result.canceled()) {
			event.setCanceled(true);
			return;
		}
		event.setAmount(result.amount());
	}

	@SubscribeEvent
	public static void stopParriedAnimation(TickEvent.PlayerTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		if (event.player instanceof ServerPlayer player) CombatEvent.stopParriedAnimation(player);
	}

	@SubscribeEvent
	public static void clearParriedAnimation(PlayerEvent.PlayerLoggedOutEvent event) {
		CombatEvent.clearParriedAnimation(event.getEntity());
	}

	@SubscribeEvent
	public static void stopParriedStun(LivingEvent.LivingTickEvent event) {
		CombatEvent.stopParriedStun(event.getEntity());
	}

	@SubscribeEvent
	public static void clearParriedStun(EntityLeaveLevelEvent event) {
		CombatEvent.clearParriedStun(event.getEntity(), event.getLevel());
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void blockSelfHealingDuringExplosionRecovery(LivingHealEvent event) {
		if (CombatEvent.blockSelfHealingDuringExplosionRecovery(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void protectKnockedDownPlayers(LivingAttackEvent event) {
		if (CombatEvent.protectKnockedDownPlayers(event.getEntity(), event.getSource())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onKnockoutEffectRemoved(MobEffectEvent.Remove event) {
		CombatEvent.onKnockoutEffectRemoved(event.getEntity(), event.getEffect());
	}

	@SubscribeEvent
	public static void deflectProjectilesWhileCharging(ProjectileImpactEvent event) {
		if (CombatEvent.deflectProjectilesWhileCharging(event.getRayTraceResult(), event.getProjectile())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void keepSurgeBurstNonLethal(LivingDamageEvent event) {
		event.setAmount(CombatEvent.keepSurgeBurstNonLethal(event.getEntity(), event.getAmount()));
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void captureKnockdownForNonPlayers(LivingDamageEvent event) {
		if (event.getSource().getEntity() instanceof ServerPlayer attacker) {
			event.setAmount(CombatEvent.captureKnockdownForNonPlayers(event.getEntity(), event.getAmount(), attacker));
		}
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void overrideVanillaArmorReduction(LivingDamageEvent event) {
		if (event.getEntity() instanceof ServerPlayer victim) {
			Float override = CombatEvent.overrideVanillaArmorReduction(victim, event.getSource(), event.getAmount());
			if (override != null) event.setAmount(override);
		}
	}

	@SubscribeEvent
	public static void scaleKnockbackByDamage(LivingKnockBackEvent event) {
		Float scaled = CombatEvent.scaleKnockbackByDamage(event.getEntity(), event.getStrength());
		if (scaled == null) return;
		if (scaled <= 0.0f) {
			event.setCanceled(true);
			return;
		}
		event.setStrength(scaled);
	}
}
