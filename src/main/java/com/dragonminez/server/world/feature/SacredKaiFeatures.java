package com.dragonminez.server.world.feature;

import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.function.Supplier;

public class SacredKaiFeatures {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();

	public static final ModHolder<Feature<NoneFeatureConfiguration>> ROCK_CLUSTER = feature("rock_cluster",
			() -> new RockClusterFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> GRASSY_PEAK = feature("grassy_peak",
			() -> new GrassyPeakFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> GRASSY_CLIFF = feature("grassy_cliff",
			() -> new GrassyCliffFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> SAND_PATCH = feature("sand_patch",
			() -> new SandPatchFeature(NoneFeatureConfiguration.CODEC));

	private static <T> ModHolder<T> feature(String name, Supplier<T> factory) {
		return REGISTRAR.register(Registries.FEATURE.location(), name, factory);
	}
	/** Class-init touch: entries must be present before the registry events fire. */
	public static void register() {
	}
}
