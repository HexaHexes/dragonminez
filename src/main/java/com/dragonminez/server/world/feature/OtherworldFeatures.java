package com.dragonminez.server.world.feature;

import com.dragonminez.Reference;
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

public class OtherworldFeatures {
	public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, Reference.MOD_ID);

	public static final ModHolder<Feature<NoneFeatureConfiguration>> CANDY_ORB = FEATURES.register("candy_orb",
			() -> new CandyOrbFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> CRYSTAL_SPIKE = FEATURES.register("crystal_spike",
			() -> new CrystalSpikeFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> BONE_SPINE = FEATURES.register("bone_spine",
			() -> new BoneSpineFeature(NoneFeatureConfiguration.CODEC));

	public static final ModHolder<Feature<NoneFeatureConfiguration>> THORN_BALL = FEATURES.register("thorn_ball",
			() -> new ThornBallFeature(NoneFeatureConfiguration.CODEC));

	public static void register(IEventBus eventBus) {
		FEATURES.register(eventBus);
	}
}
