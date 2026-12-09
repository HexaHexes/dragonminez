package com.dragonminez.common.init.registry;

import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

/**
 * The loader-neutral holder a registered object is exposed through - the shared
 * replacement for Forge's {@code RegistryObject} (issue HexaHexes/dragonminez#111).
 *
 * <p>Lifecycle matches {@code RegistryObject} on both loaders: the holder is created
 * during class-load, and the value resolves only once the underlying registration has
 * fired. On forge the resolution delegates to the wrapped {@code RegistryObject}; on
 * fabric the instance is registered immediately at declaration time.
 *
 * <p>Covers the API surface the codebase actually uses on holders: {@code get()},
 * {@code isPresent()}, {@code getId()} and {@code getKey()}.
 */
public final class ModHolder<T> implements Supplier<T> {

	private final ResourceLocation id;
	private final Supplier<T> value;

	ModHolder(ResourceLocation id, Supplier<T> value) {
		this.id = id;
		this.value = value;
	}

	@Override
	public T get() {
		return value.get();
	}

	public boolean isPresent() {
		return value.get() != null;
	}

	public ResourceLocation getId() {
		return id;
	}

	public ResourceLocation getKey() {
		return id;
	}
}
