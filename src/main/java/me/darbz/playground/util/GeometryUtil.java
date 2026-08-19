package me.darbz.playground.util;

import net.minecraft.world.phys.Vec3;

public class GeometryUtil {

    public static Vec3 getSphericalVector(double radius, double yaw, double pitch) {
        double yawRad = Math.toRadians(yaw);
        double pitchRad = Math.toRadians(pitch);

        double horizontal = radius * Math.cos(pitchRad);

        double x = horizontal * Math.cos(yawRad);
        double y = radius * Math.sin(pitchRad);
        double z = horizontal * Math.sin(yawRad);

        return new Vec3(x, y, z);
    }

    public static Vec3 getSphericalVector(double radius, double yaw) {
        return getSphericalVector(radius, yaw, 0.0);
    }

    // directional stuff
    public static Vec3 forwardBlocks(Vec3 location, double blocks) {
        Vec3 clone = location;
        return Vec3.ZERO; // need to complete
    }

}