package com.dragonminez.common.combat.clash;

import com.dragonminez.Reference;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * The forge node's clash-event wiring (issue HexaHexes/dragonminez#111): the
 * {@code @SubscribeEvent} handlers that used to live on {@code BeamClashManager},
 * {@code StrikeClash} and {@code SwordSlashManager}, delegating to their
 * loader-neutral methods. The clash-veto runs HIGHEST (as the original).
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID)
public final class ForgeClashEvents {

	@SubscribeEvent
	public static void onBeamClashLevelTick(TickEvent.LevelTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		if (event.level instanceof ServerLevel level) BeamClashManager.onLevelTick(level);
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void onClashingHurt(LivingAttackEvent event) {
		if (BeamClashManager.onClashingHurt(event.getEntity())) event.setCanceled(true);
	}

	@SubscribeEvent
	public static void onStrikeClashLevelTick(TickEvent.LevelTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		if (event.level instanceof ServerLevel level) StrikeClash.onLevelTick(level);
	}

	@SubscribeEvent
	public static void onStrikeClashLevelUnload(LevelEvent.Unload event) {
		StrikeClash.onLevelUnload((LevelAccessor) event.getLevel());
	}

	@SubscribeEvent
	public static void onSwordSlashLevelTick(TickEvent.LevelTickEvent event) {
		if (event.phase != TickEvent.Phase.END) return;
		if (event.level instanceof ServerLevel level) com.dragonminez.common.combat.util.SwordSlashManager.onLevelTick(level);
	}
}
