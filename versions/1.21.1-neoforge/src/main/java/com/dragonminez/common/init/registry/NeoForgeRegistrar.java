package com.dragonminez.common.init.registry;

import com.dragonminez.Reference;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

/**
 * The neoforge node's {@link ModRegistrar} (issue #106, phase 2): mirrors the
 * forge node's DeferredRegister shape with the neoforge imports. The registry
 * entries are registered during the mod constructor (the neoforge window for
 * registry entries) and the DeferredRegisters ride the mod's event bus.
 *
 * <p>The bootstrap calls {@link #attach(IEventBus)} before the init chain; the
 * DeferredRegisters are created lazily per registry on the first entry.
 */
public final class NeoForgeRegistrar implements ModRegistrar {

	private static IEventBus bus;
	private static final Map<ResourceLocation, DeferredRegister<?>> REGISTERS = new HashMap<>();
	private static final Set<DeferredRegister<?>> ATTACHED = new HashSet<>();

	/** Hands the mod's event bus to the registrar; called from the mod constructor. */
	public static void attach(IEventBus eventBus) {
		bus = eventBus;
	}

	@Override
	public <T> ModHolder<T> register(ResourceLocation registryId, String name, Supplier<T> factory) {
		ResourceLocation registryKey = registryId;
		DeferredRegister<T> dr = (DeferredRegister<T>) REGISTERS.computeIfAbsent(registryKey,
				id -> DeferredRegister.create(id, Reference.MOD_ID));
		if (bus != null && ATTACHED.add(dr)) {
			dr.register(bus);
		}
		DeferredHolder<T, T> holder = dr.register(name, factory);
		return new ModHolder<>(holder.getId(), holder::get);
	}
}
