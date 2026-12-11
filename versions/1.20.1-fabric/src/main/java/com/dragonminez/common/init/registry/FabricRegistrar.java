package com.dragonminez.common.init.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

/**
 * The fabric node's {@link ModRegistrar}: registers immediately into the vanilla
 * registries (fabric has no deferred phase at this layer), so the {@link ModHolder}
 * resolves to the registered instance from declaration time on.
 */
public class FabricRegistrar implements ModRegistrar {

	@Override
	public <T> ModHolder<T> register(ResourceLocation registryId, String name, Supplier<T> factory) {
		ResourceLocation id = new ResourceLocation(com.dragonminez.Reference.MOD_ID, name);
		@SuppressWarnings("unchecked")
		Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.get(registryId);
		T instance = factory.get();
		Registry.register(registry, id, instance);
		return new ModHolder<>(id, () -> instance);
	}
}
