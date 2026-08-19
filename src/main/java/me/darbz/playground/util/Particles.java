package me.darbz.playground.util;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;

public class Particles {
    public static void spawnAsteroid(
            ServerLevel level,
            Vec3 loc,
            ParticleOptions particle,
            int amount,
            double speed,
            double radius,
            double step,
            boolean expanding,
            boolean reversed,
            boolean vertical,
            double oppositeAngle,
            Vec3 offset,
            double rotation
    ) {
        double angle = 0.0;

        while (angle < 360.0) {
            Vec3 v;

            if (vertical) {
                v = asteroidVector(radius, 0.0, angle);
            } else {
                v = asteroidVector(radius, angle);
            }

            Vec3 spawnLoc = null;

            if (reversed) {
                spawnLoc = loc.add(v);
                v = v.scale(-1);
            }

            Vec3 base = spawnLoc != null ? spawnLoc : loc;

            if (expanding) {
                Vec3 at = base.add(offset);

                level.sendParticles(
                        particle,
                        at.x, at.y, at.z,
                        amount,
                        v.x, v.y, v.z,
                        speed
                );
            } else {
                Vec3 at = base.add(v);

                level.sendParticles(
                        particle,
                        at.x, at.y, at.z,
                        amount,
                        offset.x, offset.y, offset.z,
                        speed
                );
            }

            angle += step;
        }
    }




    public static Vec3 asteroidVector(double size, double yaw, double pitch) {
        double cosT = Math.cos(Math.toRadians(yaw));
        double sinT = Math.sin(Math.toRadians(yaw));

        double x = size * cosT * cosT * cosT;
        double y = 0.0;
        double z = size * sinT * sinT * sinT;

        Vec3 vec = new Vec3(0.0, 0.0, 0.0);

        if (pitch != 0.0) {
            Vec3 rotated = new Vec3(x, y, z).xRot((float) Math.toRadians(pitch));
            x -= size;
            vec = rotated;
        }

        return new Vec3(x, y, z).add(vec);
    }

    public static Vec3 asteroidVector(double size, double yaw) {
        return asteroidVector(size, yaw, 0.0);
    }


}