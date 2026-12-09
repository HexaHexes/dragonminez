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
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;

public class MainParticles {
    public static final ModHolder<SimpleParticleType> KI_FLASH =
            REGISTRAR.particle("ki_flash", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_SPLASH =
            REGISTRAR.particle("ki_splash", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_SPLASH_WAVE =
            REGISTRAR.particle("ki_splash_wave", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_TRAIL =
            REGISTRAR.particle("ki_trail", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_EXPLOSION_FLASH =
            REGISTRAR.particle("ki_explosion_flash", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_EXPLOSION_SPLASH =
            REGISTRAR.particle("ki_explosion_splash", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_EXPLOSION=
            REGISTRAR.particle("ki_explosion", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_SHEDDING =
            REGISTRAR.particle("ki_shedding", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> KI_LIGHTNING =
            REGISTRAR.particle("ki_lightning", () -> new SimpleParticleType(true));

    public static final ModHolder<SimpleParticleType> KINTON =
            REGISTRAR.particle("kinton", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> DUST =
            REGISTRAR.particle("dust_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> ROCK =
            REGISTRAR.particle("rock_particle", () -> new SimpleParticleType(true));

    public static final ModHolder<SimpleParticleType> PUNCH_PARTICLE =
            REGISTRAR.particle("punch_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> BLOCK_PARTICLE =
            REGISTRAR.particle("block_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> GUARD_BLOCK =
            REGISTRAR.particle("guard_block_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> SPARKS =
            REGISTRAR.particle("sparks_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> AURA =
            REGISTRAR.particle("aura_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> DIVINE =
            REGISTRAR.particle("divine_particle", () -> new SimpleParticleType(true));
    public static final ModHolder<SimpleParticleType> STARDUST =
            REGISTRAR.particle("stardust", () -> new SimpleParticleType(true));
    @SuppressWarnings("deprecation")
    public static final ModHolder<ParticleType<VehicleSmokeOptions>> VEHICLE_SMOKE =
            REGISTRAR.particle("vehicle_smoke", () -> new ParticleType<VehicleSmokeOptions>(false, VehicleSmokeOptions.DESERIALIZER) {
                @Override
                public Codec<VehicleSmokeOptions> codec() {
                    return VehicleSmokeOptions.CODEC;
                }
            });
    public static final ModHolder<SimpleParticleType> SLEEP_Z =
            REGISTRAR.particle("sleep_z", () -> new SimpleParticleType(true));
    @SuppressWarnings("deprecation")
    public static final ModHolder<ParticleType<BlockParticleOption>> FLYING_BLOCK =
            REGISTRAR.particle("flying_block", () -> new ParticleType<BlockParticleOption>(false, BlockParticleOption.DESERIALIZER) {
                @Override
                public Codec<BlockParticleOption> codec() {
                    return BlockParticleOption.codec(this);
                }
            });


    public static void register() {
    }
}
