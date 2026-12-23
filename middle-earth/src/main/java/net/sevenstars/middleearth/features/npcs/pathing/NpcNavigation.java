package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.PathNodeNavigator;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class NpcNavigation extends MobNavigation {
    // A way round a house to its door or loft exceeds the default
    private static final float FOLLOW_RANGE = 64;
    // Node budget is range * 16 * multiplier
    private static final float RANGE_MULTIPLIER = 2;
    // Blocks from walker or home within which a block change may affect its way
    private static final int NEARBY = 16;

    // World time of the last such change, doors and gates aside
    private long changedNearby;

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

    public long changedNearby() {
        return changedNearby;
    }

    // Doors and gates are opened on arrival so need no replan, hatches are part of the way
    // Vanilla asks every loaded mob here, even one with no path, so a change near it can be noted
    @Override
    public boolean shouldRecalculatePath(BlockPos pos) {
        boolean replan = super.shouldRecalculatePath(pos);
        boolean nearby = pos.isWithinDistance(entity.getBlockPos(), NEARBY) || entity.hasPositionTarget() && pos.isWithinDistance(entity.getPositionTarget(), NEARBY);
        if(!replan && !nearby || Openable.of(world.getBlockState(pos)) != null)
            return false;
        if(nearby)
            changedNearby = world.getTime();
        return replan;
    }

    @Override
    protected boolean isAtValidPosition() {
        return super.isAtValidPosition() || entity.isClimbing();
    }
}
