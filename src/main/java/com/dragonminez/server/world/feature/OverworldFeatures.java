package com.dragonminez.server.world.feature;

import com.dragonminez.Reference;
import com.dragonminez.server.world.structure.BossStructures.TreeOfMightCanopyFeature;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.core.registries.Registries;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.levelgen.feature.Feature;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.IEventBus;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.DeferredRegister;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.RegistryObject;

public class OverworldFeatures {
	public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, Reference.MOD_ID);

	public static final ModHolder<Feature<NoneFeatureConfiguration>> STONE_SPIKE = FEATURES.register("stone_spike",
			() -> new StoneSpikeFeature(NoneFeatureConfiguration.CODEC));

    public static final ModHolder<Feature<NoneFeatureConfiguration>> ROCKY_PEAK = FEATURES.register("rocky_peak",
            () -> new RockyPeakFeature(NoneFeatureConfiguration.CODEC));

    public static final ModHolder<Feature<NoneFeatureConfiguration>> KARST_PILLAR = FEATURES.register("karst_pillar",
            () -> new KarstPillarFeature(NoneFeatureConfiguration.CODEC));

    public static final ModHolder<Feature<NoneFeatureConfiguration>> ROCKY_CLIFF = FEATURES.register("rocky_cliff",
            () -> new RockyCliffFeature(NoneFeatureConfiguration.CODEC));

    public static final ModHolder<Feature<NoneFeatureConfiguration>> TREE_OF_MIGHT_CANOPY = FEATURES.register("tree_of_might_canopy",
            () -> new TreeOfMightCanopyFeature(NoneFeatureConfiguration.CODEC));

    public static void register(IEventBus eventBus) {
		FEATURES.register(eventBus);
	}
}