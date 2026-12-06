package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.PathNodeNavigator;
import net.minecraft.entity.mob.MobEntity;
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

    @Override
    protected boolean isAtValidPosition() {
        return super.isAtValidPosition() || entity.isClimbing();
    }
}
