package me.darbz.playground.particle;

import me.darbz.playground.Playground;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, Playground.MODID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> GUNSHOT = register("gunshot");
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> EXPLOSION = register("explosion");
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BIG_EXPLOSION = register("big_explosion");

    private static DeferredHolder<ParticleType<?>, SimpleParticleType> register(String name) {
        return PARTICLE_TYPES.register(name, () -> new SimpleParticleType(false));
    }

    public static void register(IEventBus eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }
}
