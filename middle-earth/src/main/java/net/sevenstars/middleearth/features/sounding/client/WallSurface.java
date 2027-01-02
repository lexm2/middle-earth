package net.sevenstars.middleearth.features.sounding.client;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class WallSurface {
    // False over a gap and inside a bump
    public static boolean isAgainst(ClientWorld world, Vec3d point, Direction side) {
        return world.getBlockState(posBehind(point, side)).isOpaqueFullCube() && !world.getBlockState(BlockPos.ofFloored(point)).isOpaqueFullCube();
    }

    public static BlockPos posBehind(Vec3d point, Direction side) {
        return BlockPos.ofFloored(point.offset(side, -0.1));
    }

    // Lays a sprite flat on the wall, turned by the angle
    public static Quaternionf rotation(Direction side, float angle) {
        return new Quaternionf().rotationTo(new Vector3f(0, 0, 1), side.getUnitVector()).rotateZ(angle);
    }

    // Where the top of a sprite with this rotation points
    public static Vec3d heading(Quaternionf rotation) {
        return new Vec3d(rotation.transform(new Vector3f(0, 1, 0)));
    }
}
