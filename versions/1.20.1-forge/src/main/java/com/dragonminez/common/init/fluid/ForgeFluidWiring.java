package com.dragonminez.common.init.fluid;

import com.dragonminez.common.init.MainFluids;
import com.dragonminez.common.init.MainBlocks;
import com.dragonminez.common.init.MainItems;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;

import java.util.function.Supplier;

/**
 * The forge node's {@link FluidWiring}: registers the {@link FluidType}s into Forge's
 * fluid-type registry and builds each source/flowing pair from a
 * {@link ForgeFlowingFluid.Properties} bundle, exactly as the pre-migration
 * {@code MainFluids} did (issue HexaHexes/dragonminez#111).
 */
public class ForgeFluidWiring implements FluidWiring {

	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();

	private static final ResourceLocation FLUID_TYPES = new ResourceLocation("forge", "fluid_type");

	public static final ModHolder<FluidType> HEALING_FLUID_TYPE = REGISTRAR.register(FLUID_TYPES, "healing_fluid_type",
			() -> new SimpleFluid(0xa4c977,
					FluidType.Properties.create()
							.lightLevel(5)
							.canDrown(false)
							.canSwim(true)
							.canExtinguish(true)));

	public static final ModHolder<FluidType> NAMEK_FLUID_TYPE = REGISTRAR.register(FLUID_TYPES, "namek_water_fluid_type",
			() -> new SimpleFluid(0xaef359,
					FluidType.Properties.create()
							.lightLevel(5)
							.density(1000)
							.viscosity(1000)
							.canSwim(true)
							.canDrown(true)
							.canExtinguish(true)
			));

	private static ForgeFlowingFluid.Properties healingProperties() {
		return new ForgeFlowingFluid.Properties(HEALING_FLUID_TYPE, MainFluids.SOURCE_HEALING, MainFluids.FLOWING_HEALING)
				.block(MainBlocks.HEALING_LIQUID)
				.bucket(MainItems.HEALING_BUCKET)
				.slopeFindDistance(4)
				.levelDecreasePerBlock(1);
	}

	private static ForgeFlowingFluid.Properties namekProperties() {
		return new ForgeFlowingFluid.Properties(NAMEK_FLUID_TYPE, MainFluids.SOURCE_NAMEK, MainFluids.FLOWING_NAMEK)
				.block(MainBlocks.NAMEK_WATER_LIQUID)
				.bucket(MainItems.NAMEK_WATER_BUCKET)
				.slopeFindDistance(4)
				.levelDecreasePerBlock(1);
	}

	@Override
	public Supplier<FlowingFluid> healingSource() {
		return () -> new ForgeFlowingFluid.Source(healingProperties());
	}

	@Override
	public Supplier<FlowingFluid> healingFlowing() {
		return () -> new ForgeFlowingFluid.Flowing(healingProperties());
	}

	@Override
	public Supplier<FlowingFluid> namekSource() {
		return () -> new ForgeFlowingFluid.Source(namekProperties());
	}

	@Override
	public Supplier<FlowingFluid> namekFlowing() {
		return () -> new ForgeFlowingFluid.Flowing(namekProperties());
	}
}
