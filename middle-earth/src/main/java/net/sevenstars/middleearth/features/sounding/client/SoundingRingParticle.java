package net.sevenstars.middleearth.features.sounding.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.particle.BillboardParticleSubmittable;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Easing;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.MiddleEarth;
import org.joml.Quaternionf;
import org.joml.Vector3f;

// Lies flat on the wall and glows, its top pointing the way it moves. Only drawn where the wall is even
public class SoundingRingParticle extends BillboardParticle {
    private static final Identifier TEXTURE = MiddleEarth.id("sounding_ring");
    private static final int OUT_TICKS = 14;
    private static final int FADE_TICKS = 10;
    // When it starts back, after the wait at the far end
    static final int RETURN_TICKS = OUT_TICKS + 60;
    private static final float DISTANCE = 50;
    private static final float SIZE = 0.09f;
    // Or the far side of the ring is too small to see
    private static final float GROWTH_PER_BLOCK = 0.012f;
    // Keeps the pieces of a small ring from piling up into a blob
    private static final float MAX_SIZE_PER_RADIUS = 0.11f;
    private static final float NEAR_ALPHA = 0.9f;
    private static final float FAR_ALPHA = 0.3f;
    // Paler than the stone, or it does not show on it
    private static final float WHITENESS = 0.7f;

    private final Vec3d center;
    private final Direction side;
    private final Vec3d outward;
    private final Quaternionf rotation;
    private final Quaternionf returnRotation;
    private final int returnAge;
    private final int backTicks;

    // The angle is its way out from the tap in radians, 0 back ticks for no return
    public SoundingRingParticle(ClientWorld world, Vec3d center, Direction side, float angle, int backTicks) {
        super(world, center.x, center.y, center.z, MinecraftClient.getInstance().getAtlasManager().getAtlasTexture(Atlases.PARTICLES).getSprite(TEXTURE));
        this.center = center;
        this.side = side;
        this.backTicks = backTicks;
        this.returnAge = backTicks > 0 ? RETURN_TICKS : OUT_TICKS + FADE_TICKS;
        this.maxAge = returnAge + backTicks;
        this.rotation = WallSurface.rotation(side, angle);
        this.outward = WallSurface.heading(rotation);
        this.returnRotation = new Quaternionf(rotation).rotateZ(MathHelper.PI);
        tint(center);
    }

    @Override
    public void tick() {
        lastX = x;
        lastY = y;
        lastZ = z;
        if (++age >= maxAge) {
            markDead();
            return;
        }
        Vec3d pos = center.add(outward.multiply(radiusAt(age)));
        setPos(pos.x, pos.y, pos.z);
        if (WallSurface.isAgainst(world, pos, side))
            tint(pos);
    }

    // Slow near the tap and fast far out, or 50 blocks would pass in a flash
    private double radiusAt(float age) {
        float progress = 1;
        if (age < OUT_TICKS)
            progress = age / OUT_TICKS;
        else if (age > returnAge)
            progress = (maxAge - age) / backTicks;
        return DISTANCE * Easing.inCubic(progress);
    }

    // Gone while it waits at the far end
    private float fadeAt(float age) {
        if (age <= OUT_TICKS)
            return 1;
        if (age <= returnAge)
            return Math.max(0, 1 - (age - OUT_TICKS) / FADE_TICKS);
        return Math.min(1, 2 * (age - returnAge) / backTicks);
    }

    private void tint(Vec3d pos) {
        BlockPos wall = WallSurface.posBehind(pos, side);
        Vector3f color = ColorHelper.toRgbVector(world.getBlockState(wall).getMapColor(world, wall).color).lerp(new Vector3f(1), WHITENESS);
        setColor(color.x, color.y, color.z);
    }

    @Override
    public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) {
        // The position drawn is one tick behind the age
        float drawnAge = age - 1 + tickProgress;
        float fade = fadeAt(drawnAge);
        if (fade <= 0)
            return;
        Vec3d drawn = new Vec3d(MathHelper.lerp(tickProgress, lastX, x), MathHelper.lerp(tickProgress, lastY, y), MathHelper.lerp(tickProgress, lastZ, z));
        if (!WallSurface.isAgainst(world, drawn, side))
            return;
        float radius = (float) drawn.distanceTo(center);
        scale = Math.min(SIZE + radius * GROWTH_PER_BLOCK, radius * MAX_SIZE_PER_RADIUS);
        setAlpha(fade * MathHelper.clampedLerp(radius / DISTANCE, NEAR_ALPHA, FAR_ALPHA));
        render(submittable, camera, drawnAge <= returnAge ? rotation : returnRotation, tickProgress);
    }

    @Override
    protected int getBrightness(float tint) {
        return LightmapTextureManager.MAX_LIGHT_COORDINATE;
    }

    @Override
    protected RenderType getRenderType() {
        return RenderType.PARTICLE_ATLAS_TRANSLUCENT;
    }
}
