package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.common.init.fluid.SimpleFluid;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.material.FlowingFluid;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.material.Fluid;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.IEventBus;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.fluids.FluidType;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.DeferredRegister;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.ForgeRegistries;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.RegistryObject;

public final class MainFluids {

    public static final DeferredRegister<FluidType> FLUID_TYPE_REGISTER =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, Reference.MOD_ID);

    public static final DeferredRegister<Fluid> FLUIDS_REGISTER =
            DeferredRegister.create(ForgeRegistries.FLUIDS, Reference.MOD_ID);

    public static final ModHolder<FluidType> HEALING_FLUID_TYPE = FLUID_TYPE_REGISTER.register("healing_fluid_type",
            () -> new SimpleFluid(0xa4c977,
                    FluidType.Properties.create()
                            .lightLevel(5)
                            .canDrown(false)
                            .canSwim(true)
                            .canExtinguish(true)));

    public static final ModHolder<FlowingFluid> SOURCE_HEALING = FLUIDS_REGISTER.register("healing_fluid",
            () -> new ForgeFlowingFluid.Source(MainFluids.HEALING_FLUID_PROPERTIES));

    public static final ModHolder<FlowingFluid> FLOWING_HEALING = FLUIDS_REGISTER.register("flowing_healing_fluid",
            () -> new ForgeFlowingFluid.Flowing(MainFluids.HEALING_FLUID_PROPERTIES));

    public static final ForgeFlowingFluid.Properties HEALING_FLUID_PROPERTIES
            = new ForgeFlowingFluid.Properties(MainFluids.HEALING_FLUID_TYPE, SOURCE_HEALING, FLOWING_HEALING)
            .block(MainBlocks.HEALING_LIQUID)
            .bucket(MainItems.HEALING_BUCKET)
            .slopeFindDistance(4)
            .levelDecreasePerBlock(1);

    public static final ModHolder<FluidType> NAMEK_FLUID_TYPE = FLUID_TYPE_REGISTER.register("namek_water_fluid_type",
            () -> new SimpleFluid(0xaef359,
                    FluidType.Properties.create()
                            .lightLevel(5)
                            .density(1000)
                            .viscosity(1000)
                            .canSwim(true)
                            .canDrown(true)
                            .canExtinguish(true)
            ));

    public static final ModHolder<FlowingFluid> SOURCE_NAMEK = FLUIDS_REGISTER.register("namek_water_fluid",
            () -> new ForgeFlowingFluid.Source(MainFluids.NAMEK_FLUID_PROPERTIES));

    public static final ModHolder<FlowingFluid> FLOWING_NAMEK = FLUIDS_REGISTER.register("flowing_namek_water_fluid",
            () -> new ForgeFlowingFluid.Flowing(MainFluids.NAMEK_FLUID_PROPERTIES));

    public static final ForgeFlowingFluid.Properties NAMEK_FLUID_PROPERTIES
            = new ForgeFlowingFluid.Properties(MainFluids.NAMEK_FLUID_TYPE, SOURCE_NAMEK, FLOWING_NAMEK)
            .block(MainBlocks.NAMEK_WATER_LIQUID)
            .bucket(MainItems.NAMEK_WATER_BUCKET)
            .slopeFindDistance(4)
            .levelDecreasePerBlock(1);

    public static void register(IEventBus bus) {
        FLUID_TYPE_REGISTER.register(bus);
        FLUIDS_REGISTER.register(bus);
    }
}