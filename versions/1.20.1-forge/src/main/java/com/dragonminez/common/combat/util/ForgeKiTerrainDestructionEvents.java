package com.dragonminez.common.combat.util;

import com.dragonminez.Reference;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * The forge node's event bridge for {@link KiTerrainDestruction}: drives the
 * loader-neutral drain/cleanup lifecycle from Forge's bus events (issue
 * HexaHexes/dragonminez#111).
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeKiTerrainDestructionEvents {

	private ForgeKiTerrainDestructionEvents() {}

	@SubscribeEvent
	public static void onLevelTick(TickEvent.LevelTickEvent event) {
		if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level)) return;
		KiTerrainDestruction.tickLevel(level);
	}

	@SubscribeEvent
	public static void onLevelUnload(LevelEvent.Unload event) {
		if (event.getLevel() instanceof ServerLevel level) KiTerrainDestruction.unloadLevel(level);
	}

	@SubscribeEvent
	public static void onServerStopped(ServerStoppedEvent event) {
		KiTerrainDestruction.serverStopped();
	}
}
