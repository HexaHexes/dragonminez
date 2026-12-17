package com.dragonminez.common.init;

import com.dragonminez.Reference;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

/**
 * The forge node's spawn-placement wiring (issue HexaHexes/dragonminez#111):
 * the {@code @SubscribeEvent} handler that used to live on {@code MainEntities},
 * registering its loader-neutral placement entries through the event with
 * REPLACE. Calling the vanilla {@code SpawnPlacements.register} from inside
 * this handler double-registers (the boot test caught that), so the event's
 * own API is used here.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ForgeMainEntities {

	@SubscribeEvent
	public static void onSpawnPlacementRegister(SpawnPlacementRegisterEvent event) {
		for (MainEntities.Placement p : MainEntities.spawnPlacements()) {
			register(event, p);
		}
	}

	/** The event's register needs a unified T; the Placement pairs the type and its predicate. */
	@SuppressWarnings("unchecked")
	private static <T extends Mob> void register(SpawnPlacementRegisterEvent event, MainEntities.Placement p) {
		event.register((EntityType<T>) p.type(), p.placement(), p.heightmap(),
				(SpawnPlacements.SpawnPredicate<T>) p.predicate(), SpawnPlacementRegisterEvent.Operation.REPLACE);
	}
}
