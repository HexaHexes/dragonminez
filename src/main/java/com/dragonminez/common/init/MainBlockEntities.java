package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.common.dragonball.DragonBallDefinitions;
import com.dragonminez.common.dragonball.DragonBallSetDefinition;
import com.dragonminez.common.init.block.custom.DragonBallBlock;
import com.dragonminez.common.init.block.entity.*;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.block.Block;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.block.entity.BlockEntityType;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;

import java.util.ArrayList;
import java.util.List;

public final class MainBlockEntities {
	public static final ModHolder<BlockEntityType<DragonBallBlockEntity>> DRAGON_BALL_BLOCK_ENTITY =
			REGISTRAR.blockEntity("dragon_ball", () ->
					BlockEntityType.Builder.of((pos, state) -> {
						DragonBallBlock block = (DragonBallBlock) state.getBlock();
						return new DragonBallBlockEntity(pos, state, block.getBallType(), block.getBallSetId());
					}, getAllDragonBallBlocks()).build(null));

	private static Block[] getAllDragonBallBlocks() {
		List<Block> blocks = new ArrayList<>();
		for (DragonBallSetDefinition definition : DragonBallDefinitions.getBallSets()) {
			for (int star : definition.getStars()) {
				Block block = definition.getBlockForStar(star);
				if (block != null) blocks.add(block);
			}
		}
		return blocks.toArray(Block[]::new);
	}

	public static final ModHolder<BlockEntityType<KikonoStationBlockEntity>> KIKONO_STATION_BE =
			REGISTRAR.blockEntity("kikono_station", () ->
					BlockEntityType.Builder.of(KikonoStationBlockEntity::new,
							MainBlocks.KIKONO_STATION.get()
					).build(null));

	public static final ModHolder<BlockEntityType<FuelGeneratorBlockEntity>> FUEL_GENERATOR_BE =
			REGISTRAR.blockEntity("fuel_generator", () ->
					BlockEntityType.Builder.of(FuelGeneratorBlockEntity::new,
							MainBlocks.FUEL_GENERATOR.get()
					).build(null));

	public static final ModHolder<BlockEntityType<PatternStationBlockEntity>> PATTERN_STATION_BE =
			REGISTRAR.blockEntity("pattern_station", () ->
					BlockEntityType.Builder.of(PatternStationBlockEntity::new,
							MainBlocks.PATTERN_STATION.get()
					).build(null));

	public static final ModHolder<BlockEntityType<GravityDeviceBlockEntity>> GRAVITY_DEVICE_BE =
			REGISTRAR.blockEntity("gravity_device", () ->
					BlockEntityType.Builder.of(GravityDeviceBlockEntity::new,
							MainBlocks.GRAVITY_DEVICE.get()
					).build(null));

	public static final ModHolder<BlockEntityType<EnergyCableBlockEntity>> ENERGY_CABLE_BE =
			REGISTRAR.blockEntity("energy_cable", () ->
					BlockEntityType.Builder.of(EnergyCableBlockEntity::new,
							MainBlocks.ENERGY_CABLE.get()
					).build(null));

	public static final ModHolder<BlockEntityType<TimeChamberPortalBlockEntity>> TIME_CHAMBER_PORTAL =
			REGISTRAR.blockEntity("time_chamber_portal", () ->
					BlockEntityType.Builder.of(TimeChamberPortalBlockEntity::new,
							MainBlocks.TIME_CHAMBER_PORTAL.get()
					).build(null));

	public static void register() {
	}
}
