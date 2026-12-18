package com.dragonminez.server.events;

import com.dragonminez.Reference;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * The forge node's quest-event wiring (issue HexaHexes/dragonminez#111): the
 * {@code @SubscribeEvent} handlers that used to live on {@code QuestEvents},
 * delegating to its loader-neutral methods. The priorities match the original
 * annotations (the spar-death veto runs HIGHEST, the login LOWEST).
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID)
public final class ForgeQuestEvents {

	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) return;
		if (event.player instanceof ServerPlayer player) QuestEvents.onPlayerTick(player);
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
		if (event.getEntity() instanceof ServerPlayer player) QuestEvents.onPlayerLogin(player);
	}

	@SubscribeEvent
	public static void onSparHurt(LivingHurtEvent event) {
		if (QuestEvents.onSparHurt(event.getEntity(), event.getSource(), event.getAmount())) event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void onSparDeath(LivingDeathEvent event) {
		if (event.getEntity() instanceof ServerPlayer player
				&& QuestEvents.onSparDeath(player, event.getSource())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
		QuestEvents.onPlayerLogout(event.getEntity());
	}

	@SubscribeEvent
	public static void onEntityKill(LivingDeathEvent event) {
		QuestEvents.onEntityKill(event.getEntity(), event.getSource());
	}

	@SubscribeEvent
	public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
		if (event.getEntity() instanceof ServerPlayer interactor) {
			QuestEvents.onEntityInteract(interactor, event.getTarget(), event.getHand());
		}
	}
}
