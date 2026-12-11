package com.dragonminez.server.world.structure.placement;

import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;

import java.util.function.Supplier;

public class MainStructurePlacements {
    public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();

    public static final ModHolder<StructurePlacementType<UniqueNearSpawnPlacement>> UNIQUE_NEAR_SPAWN =
        placement("unique_near_spawn", () -> () -> UniqueNearSpawnPlacement.CODEC);

	public static final ModHolder<StructurePlacementType<FixedStructurePlacement>> FIXED_PLACEMENT =
			placement("fixed_placement", () -> () -> FixedStructurePlacement.CODEC);

	public static final ModHolder<StructurePlacementType<BiomeAwareUniquePlacement>> BIOME_AWARE_PLACEMENT =
			placement("biome_aware_placement", () -> () -> BiomeAwareUniquePlacement.CODEC);

	public static final ModHolder<StructurePlacementType<WideRandomSpreadPlacement>> WIDE_RANDOM_SPREAD =
			placement("wide_random_spread", () -> () -> WideRandomSpreadPlacement.CODEC);

    private static <T> ModHolder<T> placement(String name, Supplier<T> factory) {
        return REGISTRAR.register(Registries.STRUCTURE_PLACEMENT.location(), name, factory);
    }
	/** Class-init touch: entries must be present before the registry events fire. */
	public static void register() {
	}
}
