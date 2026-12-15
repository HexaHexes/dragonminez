package com.dragonminez.server.events;

import com.dragonminez.Reference;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * The forge node's entity-event wiring (issue HexaHexes/dragonminez#111): the
 * {@code @SubscribeEvent} handlers that used to live on
 * {@code EntitiesEvents}, delegating to its loader-neutral methods.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeEntitiesEvents {

	@SubscribeEvent
	public static void onEntityJoinWorld(EntityJoinLevelEvent event) {
		EntitiesEvents.onEntityJoinWorld(event.getLevel(), event.getEntity());
	}

	@SubscribeEvent
	public static void onMooshroomSpawnVariant(EntityJoinLevelEvent event) {
		EntitiesEvents.onMooshroomSpawnVariant(event.getLevel(), event.getEntity());
	}

	@SubscribeEvent
	public static void onStunnedEntityAttack(LivingAttackEvent event) {
		if (EntitiesEvents.shouldCancelAttack(event.getEntity().level(), event.getSource())) {
			event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public static void onStunApplied(MobEffectEvent.Added event) {
		EntitiesEvents.onStunApplied(event.getEntity(), event.getEffectInstance());
	}

	@SubscribeEvent
	public static void onStunnedEntityTick(LivingEvent.LivingTickEvent event) {
		EntitiesEvents.onStunnedEntityTick(event.getEntity());
	}

	@SubscribeEvent
	public static void onKiHitSlow(LivingHurtEvent event) {
		EntitiesEvents.onKiHitSlow(event.getEntity(), event.getSource(), event.getAmount());
	}

	@SubscribeEvent
	public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
			EntitiesEvents.onPlayerLoggedOut(player);
		}
	}

	@SubscribeEvent
	public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
			EntitiesEvents.onPlayerChangedDimension(player, event.getFrom());
		}
	}

	@SubscribeEvent
	public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
			EntitiesEvents.onPlayerRespawn(player);
		}
	}

	@SubscribeEvent
	public static void onEntityTick(LivingEvent.LivingTickEvent event) {
		EntitiesEvents.onEntityTick(event.getEntity());
	}

	@SubscribeEvent
	public static void onQuestCombatTick(LivingEvent.LivingTickEvent event) {
		EntitiesEvents.onQuestCombatTick(event.getEntity());
	}

	@SubscribeEvent
	public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
		EntitiesEvents.onEntityInteract(event.getEntity(), event.getTarget(), event.getLevel());
	}
}
