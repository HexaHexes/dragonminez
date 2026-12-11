package com.dragonminez.common.init;

import com.dragonminez.common.init.fluid.FluidWiring;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import net.minecraft.world.level.material.FlowingFluid;

/**
 * The loader-neutral fluid registry surface. Consumers (blocks, buckets, biome
 * features, gameplay checks) read the four {@link FlowingFluid} holders; how each
 * source/flowing pair is constructed is the node's business, behind
 * {@link FluidWiring} (issue HexaHexes/dragonminez#111).
 */
public final class MainFluids {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();

	public static final ModHolder<FlowingFluid> SOURCE_HEALING = REGISTRAR.fluid("healing_fluid",
			FluidWiring.get().healingSource());

	public static final ModHolder<FlowingFluid> FLOWING_HEALING = REGISTRAR.fluid("flowing_healing_fluid",
			FluidWiring.get().healingFlowing());

	public static final ModHolder<FlowingFluid> SOURCE_NAMEK = REGISTRAR.fluid("namek_water_fluid",
			FluidWiring.get().namekSource());

	public static final ModHolder<FlowingFluid> FLOWING_NAMEK = REGISTRAR.fluid("flowing_namek_water_fluid",
			FluidWiring.get().namekFlowing());

	public static void register() {
	}

	private MainFluids() {
	}
}
