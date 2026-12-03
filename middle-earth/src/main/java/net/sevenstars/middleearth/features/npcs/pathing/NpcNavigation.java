package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.PathNodeNavigator;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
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

    // Vanilla aims at the floor under the next node; a vine has no shape, so the aim fell a block short and the climb never started
    @Override
    protected double adjustTargetY(Vec3d pos) {
        BlockPos below = BlockPos.ofFloored(pos).down();
        return world.getBlockState(below).isIn(BlockTags.CLIMBABLE) && world.getBlockState(below).getCollisionShape(world, below).isEmpty() ? pos.y : super.adjustTargetY(pos);
    }

    @Override
    protected boolean isAtValidPosition() {
        return super.isAtValidPosition() || entity.isClimbing();
    }
}
