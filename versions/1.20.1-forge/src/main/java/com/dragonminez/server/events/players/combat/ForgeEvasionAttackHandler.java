package com.dragonminez.server.events.players.combat;

import com.dragonminez.Reference;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.ServerLifecycleHooks;

/**
 * The forge node's evasion-event wiring (issue HexaHexes/dragonminez#111):
 * the {@code @SubscribeEvent} handlers that used to live on
 * {@code EvasionAttackHandler}, delegating to its loader-neutral methods.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeEvasionAttackHandler {

	@SubscribeEvent
	public static void onChangeTarget(LivingChangeTargetEvent event) {
		if (EvasionAttackHandler.onChangeTarget(event.getEntity(), event.getNewTarget())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onCandyAttack(LivingAttackEvent event) {
		if (EvasionAttackHandler.shouldCancelCandyAttack(event.getEntity().level(), event.getEntity(), event.getSource())) {
			event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public static void onLevelTick(TickEvent.LevelTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		EvasionAttackHandler.onLevelTick(event.level);
	}

	@SubscribeEvent
	public static void onServerTick(TickEvent.ServerTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		var server = ServerLifecycleHooks.getCurrentServer();
		if (server != null) EvasionAttackHandler.onServerTick(server);
	}

	@SubscribeEvent
	public static void onLivingAttack(LivingAttackEvent event) {
		if (EvasionAttackHandler.shouldCancelAttack(event.getEntity(), event.getSource())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onLivingHurt(LivingHurtEvent event) {
		if (event.getEntity() instanceof ServerPlayer player) {
			EvasionAttackHandler.onPlayerHurt(player, event.getAmount());
		}
	}

	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		if (event.player instanceof ServerPlayer player) {
			EvasionAttackHandler.onPlayerTick(player);
		}
	}

	@SubscribeEvent
	public static void onAttackEntity(AttackEntityEvent event) {
		if (EvasionAttackHandler.isSleepRecovering(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (EvasionAttackHandler.isSleepRecovering(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
		if (EvasionAttackHandler.isSleepRecovering(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
		if (EvasionAttackHandler.isSleepRecovering(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
		if (EvasionAttackHandler.isSleepRecovering(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onEntityInteractSpecific(PlayerInteractEvent.EntityInteractSpecific event) {
		if (EvasionAttackHandler.isSleepRecovering(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
		EvasionAttackHandler.onPlayerLoggedOut(event.getEntity());
		EvasionAttackHandler.onPlayerLoggedOut(event.getEntity());
		}
	}
