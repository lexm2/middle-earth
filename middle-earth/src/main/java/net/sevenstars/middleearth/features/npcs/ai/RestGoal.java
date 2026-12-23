package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.NpcSchedule;
import net.sevenstars.middleearth.features.npcs.settlement.Residents;

import java.util.EnumSet;

// Holds move, look and jump as vanilla's goals run on under a sleeper
public class RestGoal extends Goal {
    // Blocks from the bed's middle to lie down, beside it or on its other half
    private static final double REACH = 2.5;

    private final NpcEntity npc;

    public RestGoal(NpcEntity npc) {
        this.npc = npc;
        setControls(EnumSet.of(Control.MOVE, Control.LOOK, Control.JUMP));
    }

    private boolean resting() {
        return npc.getTarget() == null && NpcSchedule.isDoing(npc, Activity.REST);
    }

    private boolean near(BlockPos bed) {
        return npc.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(bed)) < REACH * REACH;
    }

    // Untaken and tagged, not a player's bed put in its place
    private boolean free(BlockPos bed) {
        BlockState state = npc.getEntityWorld().getBlockState(bed);
        return state.getBlock() instanceof BedBlock && !state.get(BedBlock.OCCUPIED) && Residents.tagged(npc.getEntityWorld(), bed);
    }

    // A sleeper loaded from disk is still asleep with no goal running, so take it over
    @Override
    public boolean canStart() {
        if(npc.isSleeping())
            return true;
        if(!resting())
            return false;
        BlockPos bed = npc.household().bed().orElseThrow();
        // Not for 40 ticks after a blow
        return npc.getRecentDamageSource() == null && near(bed) && free(bed);
    }

    @Override
    public boolean shouldContinue() {
        return npc.isSleeping();
    }

    @Override
    public void start() {
        if(!npc.isSleeping()) {
            npc.getNavigation().stop();
            npc.sleep(npc.household().bed().orElseThrow());
        }
    }

    @Override
    public void tick() {
        if(!resting())
            npc.wakeUp();
    }

    // A fight can push this aside before it woke the sleeper
    @Override
    public void stop() {
        if(npc.isSleeping())
            npc.wakeUp();
    }
}
