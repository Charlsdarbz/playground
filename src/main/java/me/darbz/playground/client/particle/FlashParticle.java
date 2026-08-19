package me.darbz.playground.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class FlashParticle extends SingleQuadParticle {
    protected FlashParticle(ClientLevel level, double x, double y, double z,
                            double vx, double vy, double vz,
                            float scale, TextureAtlasSprite sprite) {
        super(level, x, y, z, vx, vy, vz, sprite);

        this.lifetime = 3;
        this.quadSize = scale;
        this.setParticleSpeed(vx, vy, vz);

        this.rCol = 1f;
        this.gCol = 1f;
        this.bCol = 1f;
        this.alpha = 1f;
    }

    @Override
    protected Layer getLayer() {
        return Layer.TRANSLUCENT;
    }

    @Override
    protected int getLightColor(float partialTick) {
        return 0xF000F0;
    }

    @Override
    public void tick() {
        super.tick();
        this.alpha = 1.0f - ((float) this.age / this.lifetime);
    }

    public static class GunshotFactory extends Factory<SimpleParticleType> {
        public GunshotFactory(SpriteSet sprites) {
            super(sprites);
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double vx, double vy, double vz, RandomSource random) {
            return super.createParticle(type, level, x, y, z, vx, vy, vz, random, 0.2f);
        }
    }

    public static class ExplosionFactory extends Factory<SimpleParticleType> {
        public ExplosionFactory(SpriteSet sprites) {
            super(sprites);
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double vx, double vy, double vz, RandomSource random) {
            return super.createParticle(type, level, x, y, z, vx, vy, vz, random, 0.4f);
        }
    }

    public static class BigExplosionFactory extends Factory<SimpleParticleType> {
        public BigExplosionFactory(SpriteSet sprites) {
            super(sprites);
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double vx, double vy, double vz, RandomSource random) {
            return super.createParticle(type, level, x, y, z, vx, vy, vz, random, .8f);
        }
    }


    public static abstract class Factory<T extends ParticleOptions> implements ParticleProvider<T> {
        private final SpriteSet sprites;

        public Factory(SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(T type, ClientLevel level,
                                       double x, double y, double z,
                                       double vx, double vy, double vz,
                                       RandomSource random, float scale) {
            return new FlashParticle(level, x, y, z, vx, vy, vz, scale, this.sprites.get(random));
        }
    }
}
