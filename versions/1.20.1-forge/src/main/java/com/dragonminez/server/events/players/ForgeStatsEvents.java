package com.dragonminez.server.events.players;

import com.dragonminez.Reference;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * The forge node's stats-event wiring (issue HexaHexes/dragonminez#111): the
 * {@code @SubscribeEvent} handlers that used to live on
 * {@code StatsEvents}, delegating to its loader-neutral methods.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeStatsEvents {

	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		if (event.player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
			StatsEvents.onPlayerTick(serverPlayer);
		}
	}

	@SubscribeEvent
	public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
			StatsEvents.onPlayerLoggedOut(player);
		}
	}

	@SubscribeEvent
	public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
			StatsEvents.onPlayerRespawn(player);
		}
	}

	@SubscribeEvent
	public static void cookDropsOnKiKill(LivingDeathEvent event) {
		StatsEvents.cookDropsOnKiKill(event.getEntity(), event.getSource());
	}

	@SubscribeEvent
	public static void onEntityDeath(LivingDeathEvent event) {
		StatsEvents.onEntityDeath(event.getEntity(), event.getSource());
	}

	@SubscribeEvent(priority = EventPriority.LOW)
	public static void onEntityHit(LivingHurtEvent event) {
		StatsEvents.onEntityHit(event.getEntity(), event.getSource(), event.getAmount());
	}

	@SubscribeEvent
	public static void onLivingTick(TickEvent.PlayerTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		if (event.player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
			StatsEvents.onLivingTick(serverPlayer);
		}
	}

	@SubscribeEvent
	public static void onItemRightClick(PlayerInteractEvent.RightClickItem event) {
		event.setCancellationResult(StatsEvents.onItemRightClick(
				(net.minecraft.server.level.ServerPlayer) event.getEntity(), event.getItemStack(),
				event.getLevel(), event.getHand()));
	}

	@SubscribeEvent
	public static void onItemUseFinish(LivingEntityUseItemEvent.Finish event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
			StatsEvents.onItemUseFinish(player, event.getItem());
		}
	}

	@SubscribeEvent
	public static void onItemUseStart(LivingEntityUseItemEvent.Start event) {
		if (!(event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player)) return;
		StatsEvents.UseStartDecision decision = StatsEvents.useStartDecision(player, event.getItem());
		if (decision.blocked()) event.setCanceled(true);
		else if (decision.forceShortUse()) event.setDuration(1);
	}

	@SubscribeEvent
	public static void onPlayerAttack(AttackEntityEvent event) {
		if (StatsEvents.isStunnedOrDowned(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onLivingAttack(LivingAttackEvent event) {
		if (event.getSource().getEntity() instanceof LivingEntity attacker
				&& StatsEvents.isStunnedOrDowned(attacker)) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onPlayerInteract(PlayerInteractEvent event) {
		if (StatsEvents.isStunnedOrDowned(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onLivingJump(LivingEvent.LivingJumpEvent event) {
		if (StatsEvents.isStunnedOrDowned(event.getEntity()))
			event.getEntity().setDeltaMovement(event.getEntity().getDeltaMovement().multiply(1, 0, 1));
	}

	@SubscribeEvent
	public static void onLivingUpdate(LivingEvent.LivingTickEvent event) {
		StatsEvents.onLivingUpdate(event.getEntity());
	}

	@SubscribeEvent
	public static void onFall(LivingFallEvent event) {
		if (!(event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player)) return;
		StatsEvents.FallResult result = StatsEvents.onFall(player, event.getDistance(), event.getDamageMultiplier());
		if (result.canceled()) event.setCanceled(true);
		else {
			event.setDistance(result.distance());
			event.setDamageMultiplier(result.damageMultiplier());
		}
	}

	@SubscribeEvent
	public static void onEntitySize(EntityEvent.Size event) {
		if (!(event.getEntity() instanceof Player player)) return;
		float[] dims = StatsEvents.onEntitySize(player, event.getPose());
		event.setNewSize(net.minecraft.world.entity.EntityDimensions.fixed(dims[0], dims[1]));
		event.setNewEyeHeight(dims[2]);
	}
}