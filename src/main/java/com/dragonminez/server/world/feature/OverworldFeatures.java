package com.dragonminez.server.world.feature;

import com.dragonminez.server.world.structure.BossStructures.TreeOfMightCanopyFeature;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.function.Supplier;

public class OverworldFeatures {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();

	public static final ModHolder<Feature<NoneFeatureConfiguration>> STONE_SPIKE = feature("stone_spike",
			() -> new StoneSpikeFeature(NoneFeatureConfiguration.CODEC));

    public static final ModHolder<Feature<NoneFeatureConfiguration>> ROCKY_PEAK = feature("rocky_peak",
            () -> new RockyPeakFeature(NoneFeatureConfiguration.CODEC));

    public static final ModHolder<Feature<NoneFeatureConfiguration>> KARST_PILLAR = feature("karst_pillar",
            () -> new KarstPillarFeature(NoneFeatureConfiguration.CODEC));

    public static final ModHolder<Feature<NoneFeatureConfiguration>> ROCKY_CLIFF = feature("rocky_cliff",
            () -> new RockyCliffFeature(NoneFeatureConfiguration.CODEC));

    public static final ModHolder<Feature<NoneFeatureConfiguration>> TREE_OF_MIGHT_CANOPY = feature("tree_of_might_canopy",
            () -> new TreeOfMightCanopyFeature(NoneFeatureConfiguration.CODEC));

    private static <T> ModHolder<T> feature(String name, Supplier<T> factory) {
		return REGISTRAR.register(Registries.FEATURE.location(), name, factory);
	}
	/** Class-init touch: entries must be present before the registry events fire. */
	public static void register() {
	}
}