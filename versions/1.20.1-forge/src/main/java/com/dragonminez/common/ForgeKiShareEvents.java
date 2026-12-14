package com.dragonminez.common;

import com.dragonminez.Reference;
import com.dragonminez.common.events.DamagePipelineHooks;
import com.dragonminez.server.events.players.KiShareService;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.ServerLifecycleHooks;

/**
 * The forge node's ki-share wiring (issue HexaHexes/dragonminez#111): the
 * {@code @SubscribeEvent} handlers that used to live on
 * {@code KiShareService}, delegating to its loader-neutral logic. The
 * interaction-lock cluster cancels the forge interaction events when the
 * player's ki share is locked; the damage observer rides the
 * {@code LivingDamageEvent} tail; the lifecycle handlers go through the
 * {@code VanillaEventHooks} callbacks.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeKiShareEvents {

	/** Registers the damage-applied observer; called from the mod constructor. */
	public static void register() {
		DamagePipelineHooks.registerDamageApplied(KiShareService::onDamageApplied);
	}

	@SubscribeEvent
	public static void onServerTick(TickEvent.ServerTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
		if (server != null) KiShareService.onServerTick(server);
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onDamage(LivingDamageEvent event) {
		if (event.isCanceled()) return;
		KiShareService.onDamageApplied(event.getEntity(), event.getAmount());
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onAttackEntity(AttackEntityEvent event) {
		if (KiShareService.isLocked(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onLivingAttack(LivingAttackEvent event) {
		if (event.getEntity().level().isClientSide) return;
		if (event.getSource().getEntity() instanceof Player attacker && KiShareService.isLocked(attacker)) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
		if (KiShareService.isLocked(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (KiShareService.isLocked(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
		if (KiShareService.isLocked(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onEntityInteractSpecific(PlayerInteractEvent.EntityInteractSpecific event) {
		if (KiShareService.isLocked(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
		if (KiShareService.isLocked(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onUseItemStart(LivingEntityUseItemEvent.Start event) {
		if (event.getEntity() instanceof Player player && KiShareService.isLocked(player)) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
		com.dragonminez.common.events.VanillaEventHooks.fireDimensionChange(event.getEntity());
	}

	@SubscribeEvent
	public static void onServerStopped(ServerStoppedEvent event) {
		KiShareService.onServerStopped(event.getServer());
	}
}
