package com.dragonminez.common.init.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * The forge node's {@link ModRegistrar}: one {@link DeferredRegister} per registry key,
 * registered on the mod event bus on first use, with entries resolving at the registry
 * event exactly as the pre-migration line did.
 *
 * <p>The bus comes from {@code FMLJavaModLoadingContext} - valid for the whole mod
 * construction window, which is when the init classes load. Forge's
 * {@code DeferredRegister.register(bus)} reads its entries at registry-event time, so
 * entries added after the bus registration are still included.
 */
public class ForgeRegistrar implements ModRegistrar {

	private final Map<ResourceKey<?>, DeferredRegister<?>> deferred = new HashMap<>();
	private final Map<ResourceKey<?>, Boolean> wired = new HashMap<>();

	@Override
	public <T> ModHolder<T> register(ResourceKey<Registry<T>> registryKey, String name, Supplier<T> factory) {
		@SuppressWarnings("unchecked")
		DeferredRegister<T> dr = (DeferredRegister<T>) deferred.computeIfAbsent(registryKey,
				key -> DeferredRegister.create(key.location(), com.dragonminez.Reference.MOD_ID));
		if (!wired.getOrDefault(registryKey, false)) {
			dr.register(FMLJavaModLoadingContext.get().getModEventBus());
			wired.put(registryKey, true);
		}
		RegistryObject<T> ro = dr.register(name, factory);
		ResourceLocation id = new ResourceLocation(com.dragonminez.Reference.MOD_ID, name);
		return new ModHolder<>(id, ro::get);
	}
}
