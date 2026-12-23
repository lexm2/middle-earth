package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.pathing.NpcNavigation;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

// Vanilla's GoToWalkTargetGoal rarely finds the way to another floor
public class GoHomeGoal extends Goal {
    // Ticks before retrying a way that falls short, doubling up to the cap
    private static final int RETRY = 40;
    private static final int MAX_RETRY = 400;
    // Ticks after a failure before a nearby block change retries
    private static final int CHANGE_GAP = 60;

    private final NpcEntity npc;
    // Home of the current walk, and whether its path reaches
    private @Nullable BlockPos walkingTo;
    private boolean reaching;
    // Last home it failed to reach, when, and the wait
    private @Nullable BlockPos failedFor;
    private long failedAt;
    private int wait;

    public GoHomeGoal(NpcEntity npc) {
        this.npc = npc;
        setControls(EnumSet.of(Control.MOVE));
    }

    // Throttled, an unreachable home costs a search
    @Override
    public boolean canStart() {
        return npc.getRandom().nextInt(10) == 0 && !npc.isInPositionTargetRange() && mayTry(npc.getPositionTarget());
    }

    // A home that moved past its radius counts as new
    private boolean mayTry(BlockPos home) {
        if(failedFor == null || moved(failedFor, home))
            return true;
        long since = npc.getEntityWorld().getTime() - failedAt;
        return since >= wait || since >= CHANGE_GAP && npc.getNavigation() instanceof NpcNavigation navigation && navigation.changedNearby() > failedAt;
    }

    private boolean moved(BlockPos from, BlockPos to) {
        double radius = npc.getPositionTargetRange();
        return from.getSquaredDistance(to) > radius * radius;
    }

    @Override
    public boolean shouldContinue() {
        return !npc.getNavigation().isIdle() && !npc.isInPositionTargetRange();
    }

    @Override
    public void start() {
        BlockPos home = npc.getPositionTarget();
        // Or vanilla retargets a station block to the loft or roof
        skipRetarget(true);
        Path path = npc.getNavigation().findPathTo(home, 1);
        // Null path means in the air, not unreachable
        if(path != null) {
            walkingTo = home;
            reaching = path.reachesTarget();
        }
        npc.getNavigation().startMovingAlong(path, NpcEntity.WALK_SPEED);
    }

    // Failed only if idle and still out of range, with the same home
    // Dropped by the stuck check (crowd, slow climb): fails without growing the wait
    @Override
    public void stop() {
        skipRetarget(false);
        if(walkingTo == null)
            return;
        BlockPos home = walkingTo;
        walkingTo = null;
        if(npc.isInPositionTargetRange())
            failedFor = null;
        else if(npc.getNavigation().isIdle() && !moved(home, npc.getPositionTarget())) {
            boolean heldUp = reaching && npc.getNavigation().getCurrentPath() == null;
            wait = !heldUp && failedFor != null && !moved(failedFor, home) ? Math.min(wait * 2, MAX_RETRY) : RETRY;
            failedFor = home;
            failedAt = npc.getEntityWorld().getTime();
        }
    }

    // The mount's navigation while riding
    private void skipRetarget(boolean skip) {
        if(npc.getNavigation() instanceof MobNavigation navigation)
            navigation.setSkipRetarget(skip);
    }
}
