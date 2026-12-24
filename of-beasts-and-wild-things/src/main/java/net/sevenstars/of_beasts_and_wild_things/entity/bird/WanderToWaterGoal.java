package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.ai.goal.WanderAroundGoal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.sevenstars.api.entity.ai.brain.task.StrollInWaterTask;
import org.jetbrains.annotations.Nullable;

// Vanilla wandering never picks water: this heads for a random spot on the surface
public class WanderToWaterGoal extends WanderAroundGoal {
    private static final int RANGE = 12, HEIGHT = 2, TRIES = 64;

    public WanderToWaterGoal(PathAwareEntity mob, double speed, int chance) {
        super(mob, speed, chance);
    }

    @Nullable
    @Override
    protected Vec3d getWanderTarget() {
        BlockPos from = this.mob.getBlockPos();
        for (BlockPos pos : BlockPos.iterateRandomly(this.mob.getRandom(), TRIES,
                from.getX() - RANGE, from.getY() - HEIGHT, from.getZ() - RANGE,
                from.getX() + RANGE, from.getY() + HEIGHT, from.getZ() + RANGE)) {
            if (this.isSurface(pos)) return Vec3d.ofBottomCenter(pos);
        }
        return null;
    }

    // a bird that can't float needs ground to stand on
    private boolean isSurface(BlockPos pos) {
        World world = this.mob.getEntityWorld();
        return StrollInWaterTask.isWaterSurface(world, pos)
                && (this.mob.canWalkOnFluid(world.getFluidState(pos)) || world.getBlockState(pos.down()).hasSolidTopSurface(world, pos.down(), this.mob));
    }
}
