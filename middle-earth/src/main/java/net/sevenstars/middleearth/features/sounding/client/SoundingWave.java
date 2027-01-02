package net.sevenstars.middleearth.features.sounding.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.features.sounding.Echo;
import org.jetbrains.annotations.Nullable;

// Rings running over the wall from the tap like a vibration. They only come back when ore answers, the first one with the echo
public class SoundingWave extends NoRenderParticle {
    private static final int RINGS = 6;
    private static final int RING_PIECES = 24;
    // How long the rings run back, the first one brings the answer
    private static final int SHORTEST_BACK_TICKS = 4;
    private static final int BACK_TICKS_PER_LAYER = 2;
    private static final int CHIPS = 6;
    private static final int HOLLOW_DUST = 24;
    private static final double HOLLOW_DUST_RADIUS = 1.5;

    private final Vec3d center;
    private final Direction side;
    @Nullable
    private final Echo echo;
    private final int backTicks;
    private final int lastAge;

    public SoundingWave(ClientWorld world, Vec3d hit, Direction side, @Nullable Echo echo) {
        super(world, hit.x, hit.y, hit.z);
        this.center = hit.offset(side, 0.05);
        this.side = side;
        this.echo = echo;
        if (echo == null) {
            this.backTicks = 0;
            this.lastAge = RINGS - 1;
        } else {
            int runBack = SHORTEST_BACK_TICKS + echo.layer() * BACK_TICKS_PER_LAYER;
            this.lastAge = SoundingRingParticle.RETURN_TICKS + runBack;
            this.backTicks = echo.isHollow() ? 0 : runBack;
        }

        BlockPos wall = WallSurface.posBehind(hit, side);
        for (int i = 0; i < CHIPS; i++) {
            world.spawnBlockBreakingParticle(wall, side);
        }
    }

    @Override
    public void tick() {
        if (age < RINGS)
            spawnRing(age);
        if (age++ < lastAge)
            return;
        if (echo != null)
            playEcho(echo);
        markDead();
    }

    private void playEcho(Echo echo) {
        world.playSoundAtBlockCenterClient(echo.source(), echo.sound(), SoundCategory.BLOCKS, Echo.VOLUME, 1.0f, false);
        if (echo.isHollow())
            shakeDust();
    }

    private void spawnRing(int ring) {
        // Every other ring is turned half a step, or the pieces line up as spokes
        float turn = ring % 2 * 0.5f;
        for (int i = 0; i < RING_PIECES; i++) {
            float angle = MathHelper.TAU * (i + turn) / RING_PIECES;
            MinecraftClient.getInstance().particleManager.addParticle(new SoundingRingParticle(world, center, side, angle, backTicks));
        }
    }

    private void shakeDust() {
        for (int i = 0; i < HOLLOW_DUST; i++) {
            Vec3d outward = WallSurface.heading(WallSurface.rotation(side, random.nextFloat() * MathHelper.TAU));
            Vec3d point = center.add(outward.multiply(random.nextDouble() * HOLLOW_DUST_RADIUS));
            if (WallSurface.isAgainst(world, point, side))
                world.addParticleClient(new BlockStateParticleEffect(ParticleTypes.BLOCK, world.getBlockState(WallSurface.posBehind(point, side))), point.x, point.y, point.z, 0, 0, 0);
        }
    }
}
