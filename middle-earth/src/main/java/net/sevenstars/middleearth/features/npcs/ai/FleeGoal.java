package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.features.npcs.NpcEntity;

import java.util.EnumSet;
import java.util.Optional;

// A commoner runs home from its threat, or with no way home is left to stand its ground: vanilla flees the nearest of a class, not a given entity
public class FleeGoal extends Goal {
    private static final double SPEED = 1.0;
    // Blocks from its bed that count as home: its bedside
    private static final double HOME = 2;
    // Blocks from the threat at which it is clear, and the nearer distance at which it sets off again
    private static final double CLEAR = 24;
    private static final double NEAR = 20;
    // Blocks nearer home a path that stops short must end to be a way home: vanilla hands back a path to the nearest point it can reach
    private static final double GAIN = 3;
    // Ticks of running without getting home that count as nowhere to run
    private static final int LIMIT = 20 * 15;
    private static final int PATH_INTERVAL = 20;

    private final NpcEntity npc;
    // The threat it has decided to stand against, which ends a run: it does not turn and run when a way opens
    private LivingEntity stoodAgainst;
    private Path way;
    private int ticks;

    public FleeGoal(NpcEntity npc) {
        this.npc = npc;
        setControls(EnumSet.of(Control.MOVE));
    }

    private Optional<BlockPos> farBed() {
        return npc.household().bed().filter(bed -> npc.squaredDistanceTo(Vec3d.ofBottomCenter(bed)) > HOME * HOME);
    }

    // In the air it has no path to judge: knocked back by a blow, or on a hop
    private boolean footed() {
        return npc.isOnGround() || npc.isTouchingWater() || npc.isClimbing();
    }

    private boolean findsWayHome() {
        return farBed().filter(this::findsWay).isPresent();
    }

    private boolean findsWay(BlockPos bed) {
        way = npc.getNavigation().findPathTo(bed, 1);
        return way != null && way.getEnd() != null && (way.reachesTarget() || Math.sqrt(way.getEnd().getBlockPos().getSquaredDistance(bed)) + GAIN < Math.sqrt(npc.getBlockPos().getSquaredDistance(bed)));
    }

    @Override
    public boolean canStart() {
        LivingEntity threat = npc.getTarget();
        if(threat == null)
            stoodAgainst = null;
        if(threat == null || threat == stoodAgainst || npc.isFighter() || !footed() || npc.squaredDistanceTo(threat) >= NEAR * NEAR)
            return false;
        if(findsWayHome())
            return true;
        stoodAgainst = threat;
        return false;
    }

    @Override
    public boolean shouldContinue() {
        LivingEntity threat = npc.getTarget();
        return threat != null && threat.isAlive() && threat != stoodAgainst && farBed().isPresent() && npc.squaredDistanceTo(threat) < CLEAR * CLEAR;
    }

    @Override
    public void start() {
        ticks = 0;
        npc.getNavigation().startMovingAlong(way, SPEED);
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        // Out of time, or no way on from here, is nowhere to run
        if(++ticks >= LIMIT)
            stoodAgainst = npc.getTarget();
        else if((ticks % PATH_INTERVAL == 0 || npc.getNavigation().isIdle()) && footed()) {
            if(findsWayHome())
                npc.getNavigation().startMovingAlong(way, SPEED);
            else
                stoodAgainst = npc.getTarget();
        }
    }

    @Override
    public void stop() {
        npc.getNavigation().stop();
    }
}
