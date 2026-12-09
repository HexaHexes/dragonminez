package com.dragonminez.server.world.structure.processor;

import com.dragonminez.Reference;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.core.registries.Registries;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.IEventBus;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.DeferredRegister;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.RegistryObject;

public class MainStructureProcessors {
	public static final DeferredRegister<StructureProcessorType<?>> PROCESSORS =
			DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, Reference.MOD_ID);

	public static final ModHolder<StructureProcessorType<FoundationProcessor>> FOUNDATION =
			PROCESSORS.register("foundation", () -> () -> FoundationProcessor.CODEC);
	public static final ModHolder<StructureProcessorType<ExteriorAirProcessor>> EXTERIOR_AIR =
			PROCESSORS.register("exterior_air", () -> () -> ExteriorAirProcessor.CODEC);

	public static void register(IEventBus eventBus) {
		PROCESSORS.register(eventBus);
	}
}
