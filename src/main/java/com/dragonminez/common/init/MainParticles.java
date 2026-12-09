package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.common.init.particles.VehicleSmokeOptions;
import com.mojang.serialization.Codec;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.core.particles.BlockParticleOption;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.core.particles.ParticleType;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.core.particles.SimpleParticleType;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.IEventBus;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.DeferredRegister;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.ForgeRegistries;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.RegistryObject;

public class MainParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, Reference.MOD_ID);

    public static final ModHolder<SimpleParticleType> KI_FLASH =
            PARTICLE_TYPES.register("ki_flash", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_SPLASH =
            PARTICLE_TYPES.register("ki_splash", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_SPLASH_WAVE =
            PARTICLE_TYPES.register("ki_splash_wave", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_TRAIL =
            PARTICLE_TYPES.register("ki_trail", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_EXPLOSION_FLASH =
            PARTICLE_TYPES.register("ki_explosion_flash", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_EXPLOSION_SPLASH =
            PARTICLE_TYPES.register("ki_explosion_splash", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_EXPLOSION=
            PARTICLE_TYPES.register("ki_explosion", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_SHEDDING =
            PARTICLE_TYPES.register("ki_shedding", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_LIGHTNING =
            PARTICLE_TYPES.register("ki_lightning", () -> new SimpleParticleType(true));

    public static final ModHolder<SimpleParticleType> KINTON =
            PARTICLE_TYPES.register("kinton", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> DUST =
            PARTICLE_TYPES.register("dust_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> ROCK =
            PARTICLE_TYPES.register("rock_particle", () -> new SimpleParticleType(true));

    public static final ModHolder<SimpleParticleType> PUNCH_PARTICLE =
            PARTICLE_TYPES.register("punch_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> BLOCK_PARTICLE =
            PARTICLE_TYPES.register("block_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> GUARD_BLOCK =
            PARTICLE_TYPES.register("guard_block_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> SPARKS =
            PARTICLE_TYPES.register("sparks_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> AURA =
            PARTICLE_TYPES.register("aura_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> DIVINE =
            PARTICLE_TYPES.register("divine_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> STARDUST =
            PARTICLE_TYPES.register("stardust", () -> new SimpleParticleType(true));
    @SuppressWarnings("deprecation")
    public static final ModHolder<ParticleType<VehicleSmokeOptions>> VEHICLE_SMOKE =
            PARTICLE_TYPES.register("vehicle_smoke", () -> new ParticleType<VehicleSmokeOptions>(false, VehicleSmokeOptions.DESERIALIZER) {
                @Override
                public Codec<VehicleSmokeOptions> codec() {
                    return VehicleSmokeOptions.CODEC;
                }
            });
    public static final ModHolder<SimpleParticleType> SLEEP_Z =
            PARTICLE_TYPES.register("sleep_z", () -> new SimpleParticleType(true));
    @SuppressWarnings("deprecation")
    public static final ModHolder<ParticleType<BlockParticleOption>> FLYING_BLOCK =
            PARTICLE_TYPES.register("flying_block", () -> new ParticleType<BlockParticleOption>(false, BlockParticleOption.DESERIALIZER) {
                @Override
                public Codec<BlockParticleOption> codec() {
                    return BlockParticleOption.codec(this);
                }
            });


    public static void register(IEventBus eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }

}
