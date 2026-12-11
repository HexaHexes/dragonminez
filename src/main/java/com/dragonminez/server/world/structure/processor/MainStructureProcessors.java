package com.dragonminez.server.world.structure.processor;

import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

import java.util.function.Supplier;

public class MainStructureProcessors {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();

	public static final ModHolder<StructureProcessorType<FoundationProcessor>> FOUNDATION =
			processor("foundation", () -> () -> FoundationProcessor.CODEC);
	public static final ModHolder<StructureProcessorType<ExteriorAirProcessor>> EXTERIOR_AIR =
			processor("exterior_air", () -> () -> ExteriorAirProcessor.CODEC);

	private static <T> ModHolder<T> processor(String name, Supplier<T> factory) {
		return REGISTRAR.register(Registries.STRUCTURE_PROCESSOR.location(), name, factory);
	}
	/** Class-init touch: entries must be present before the registry events fire. */
	public static void register() {
	}
}
