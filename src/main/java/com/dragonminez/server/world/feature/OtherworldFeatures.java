package com.dragonminez.server.world.feature;

import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.function.Supplier;

public class OtherworldFeatures {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();

	public static final ModHolder<Feature<NoneFeatureConfiguration>> CANDY_ORB = feature("candy_orb",
			() -> new CandyOrbFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> CRYSTAL_SPIKE = feature("crystal_spike",
			() -> new CrystalSpikeFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> BONE_SPINE = feature("bone_spine",
			() -> new BoneSpineFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> THORN_BALL = feature("thorn_ball",
			() -> new ThornBallFeature(NoneFeatureConfiguration.CODEC));

	private static <T> ModHolder<T> feature(String name, Supplier<T> factory) {
		return REGISTRAR.register(Registries.FEATURE.location(), name, factory);
	}
	/** Class-init touch: entries must be present before the registry events fire. */
	public static void register() {
	}
}
