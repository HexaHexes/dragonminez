package com.dragonminez.common.init.fluid;

import net.minecraft.world.level.material.FlowingFluid;

import java.util.function.Supplier;

/**
 * Per-node fluid construction for the mod's fluids (issue HexaHexes/dragonminez#111).
 *
 * <p>The fluid <em>registry surface</em> is loader-neutral ({@code MainFluids} exposes
 * the four {@link FlowingFluid} holders every consumer reads), but how a source/flowing
 * pair is built is loader-specific: the forge node wires Forge's {@code FluidType} +
 * {@code ForgeFlowingFluid.Properties}, the fabric node builds vanilla
 * {@code FlowingFluid} subclasses. Each node ships one implementation through
 * {@code META-INF/services}.
 */
public interface FluidWiring {

	Supplier<FlowingFluid> healingSource();

	Supplier<FlowingFluid> healingFlowing();

	Supplier<FlowingFluid> namekSource();

	Supplier<FlowingFluid> namekFlowing();

	static FluidWiring get() {
		return java.util.ServiceLoader.load(FluidWiring.class).findFirst()
				.orElseThrow(() -> new IllegalStateException(
						"No FluidWiring on the classpath - the node's glue sources are missing"));
	}
}
