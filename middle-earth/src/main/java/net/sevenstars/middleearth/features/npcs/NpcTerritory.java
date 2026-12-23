package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.features.npcs.NpcEntity.Stance;
import net.sevenstars.middleearth.features.npcs.settlement.Residents;

import java.util.Optional;

// Where an NPC's home point is, and how far from it it looks and fights
public class NpcTerritory {
    // Blocks round the bed that an idle resident keeps to, first guess
    private static final int HOME_RADIUS = 32;
    // Blocks round a link, or a bed at rest, that count as being at it
    private static final int STATION_RADIUS = 2;
    // Blocks round the home point in which a fighter takes on an enemy in view, fewer at a post
    private static final int SIGHT_RADIUS = 32;
    private static final int POST_SIGHT_RADIUS = 16;
    // Blocks from the home point a fighter follows an enemy before giving up
    private static final int CHASE_RADIUS = 64;
    // Blocks within which an enemy is fought wherever the fighter stands
    private static final int DEFENCE = 4;

    public static void setHome(NpcEntity npc) {
        if(npc.getTarget() != null)
            setFightingHome(npc);
        else
            setPeacefulHome(npc);
    }

    // Centre of the chase ring: a fighter keeps the point it fought from. No anchor for a fleeing commoner, which it would corner
    private static void setFightingHome(NpcEntity npc) {
        BlockPos home = null;
        if(npc.stance() == Stance.FIGHT)
            home = !npc.isResident() ? npc.wildHome() : npc.hasPositionTarget() ? npc.getPositionTarget() : npc.household().bed().get();
        if(home == null)
            npc.clearPositionTarget();
        else
            npc.setPositionTarget(home, CHASE_RADIUS);
    }

    // Work is at a link, anything else at the bed
    private static void setPeacefulHome(NpcEntity npc) {
        Optional<Activity> activity = NpcSchedule.activity(npc);
        if(activity.isEmpty()) {
            // A wild NPC loiters where it was born or left, an egg or summon keeps the home it was given
            if(npc.isWild())
                npc.setPositionTarget(npc.wildHome(), HOME_RADIUS);
            return;
        }
        BlockPos home = npc.household().bed().get();
        int radius = HOME_RADIUS;
        Optional<BlockPos> link = NpcSchedule.link(npc);
        // A broken or replaced bed is not gone to
        if(link.isPresent()) {
            home = link.get();
            radius = STATION_RADIUS;
        } else if(npc.getIdentity().get().routine().confined() || activity.get() == Activity.REST && Residents.tagged(npc.getEntityWorld(), home))
            radius = STATION_RADIUS;
        npc.setPositionTarget(home, radius);
    }

    // True with no home point
    private static boolean inRing(NpcEntity npc, BlockPos pos, int radius) {
        return !npc.hasPositionTarget() || npc.getPositionTarget().isWithinDistance(pos, radius);
    }

    // A bed at rest has the same radius as a link
    private static boolean atLink(NpcEntity npc) {
        return npc.getPositionTargetRange() == STATION_RADIUS && npc.household().links().contains(npc.getPositionTarget());
    }

    public static boolean inSight(NpcEntity npc, LivingEntity target) {
        return inRing(npc, target.getBlockPos(), atLink(npc) ? POST_SIGHT_RADIUS : SIGHT_RADIUS);
    }

    // A commoner's threat is about itself, so only a fighter is held to the chase ring
    public static boolean withinReach(NpcEntity npc, LivingEntity target) {
        return inRing(npc, npc.getBlockPos(), CHASE_RADIUS) || !npc.isFighter() || npc.squaredDistanceTo(target) <= DEFENCE * DEFENCE;
    }
}
