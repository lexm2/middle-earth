package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.features.npcs.NpcEntity;

import java.util.EnumSet;

// Vanilla's GoToWalkTargetGoal hops to random spots toward the home point and rarely finds the way to another floor
public class GoHomeGoal extends Goal {
    private static final double SPEED = 0.6;

    private final NpcEntity npc;

    public GoHomeGoal(NpcEntity npc) {
        this.npc = npc;
        setControls(EnumSet.of(Control.MOVE));
    }

    // Not every time it is asked: a home with no way to it costs a search
    @Override
    public boolean canStart() {
        return npc.getRandom().nextInt(10) == 0 && !npc.isInPositionTargetRange();
    }

    @Override
    public boolean shouldContinue() {
        return !npc.getNavigation().isIdle() && !npc.isInPositionTargetRange();
    }

    @Override
    public void start() {
        BlockPos home = npc.getPositionTarget();
        // Vanilla moves a solid target, a station block, up to the first free cell above it, which can be the loft or the roof
        skipRetarget(true);
        npc.getNavigation().startMovingTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, SPEED);
    }

    @Override
    public void stop() {
        skipRetarget(false);
    }

    // On the mount's navigation while riding, which is what getNavigation gives
    private void skipRetarget(boolean skip) {
        if(npc.getNavigation() instanceof MobNavigation navigation)
            navigation.setSkipRetarget(skip);
    }
}
