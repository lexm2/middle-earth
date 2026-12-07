package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.PathNodeNavigator;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class NpcNavigation extends MobNavigation {
    // Round a house to its door or loft is longer than the default follow range
    private static final float FOLLOW_RANGE = 64;
    // Node budget is range * 16 * multiplier, 1024 * 2
    private static final float RANGE_MULTIPLIER = 2;

    public NpcNavigation(MobEntity mob, World world) {
        super(mob, world);
        setMaxFollowRange(FOLLOW_RANGE);
        setRangeMultiplier(RANGE_MULTIPLIER);
        setCanOpenDoors(true);
    }

    @Override
    protected PathNodeNavigator createPathNodeNavigator(int range) {
        nodeMaker = new NpcPathNodeMaker();
        return new PathNodeNavigator(nodeMaker, range);
    }

    // A walker opens a door or gate that is shut when it gets there, so one changing on its way does not make it plan again. A hatch does: its open leaf and the step onto the ladder under it are part of the way
    @Override
    public boolean shouldRecalculatePath(BlockPos pos) {
        return super.shouldRecalculatePath(pos) && Openable.of(world.getBlockState(pos)) == null;
    }

    @Override
    protected boolean isAtValidPosition() {
        return super.isAtValidPosition() || entity.isClimbing();
    }
}
