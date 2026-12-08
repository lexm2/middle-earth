package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeTypes;
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.npcs.NpcEntity.Stance;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;
import net.sevenstars.middleearth.features.npcs.settlement.Residents;

import java.util.List;
import java.util.Optional;

// The NPC day as tracks of vanilla's timeline: idle, work or rest. The times are data, in timeline/npc_schedule.json
public class NpcSchedule {
    // Blocks round the bed that its resident keeps to when idle. First guess
    public static final int HOME_RADIUS = 32;
    // Blocks round a link that count as being at it
    private static final int STATION_RADIUS = 3;
    // Blocks round the bed that count as being at it when resting
    private static final int BED_RADIUS = 2;
    // Ticks at one link before the next
    private static final int WORK_SPELL = 600;
    // Blocks round its home point in which a fighter takes on an enemy in view. At a post, where it stands in its own range, a smaller ring
    private static final int SIGHT_RADIUS = 32;
    private static final int POST_SIGHT_RADIUS = 16;
    // Blocks from its home point that a fighter follows an enemy to, then gives up and walks home
    private static final int CHASE_RADIUS = 64;
    // Blocks from a fighter within which an enemy is fought wherever the fighter stands
    private static final int DEFENCE = 4;

    public static final EnvironmentAttribute<Activity> DAY = track("npc_day");
    public static final EnvironmentAttribute<Activity> FIRST_WATCH = track("npc_first_watch");
    public static final EnvironmentAttribute<Activity> SECOND_WATCH = track("npc_second_watch");

    private static EnvironmentAttribute<Activity> track(String name) {
        return Registry.register(Registries.ENVIRONMENTAL_ATTRIBUTE, MiddleEarth.id("gameplay/" + name),
                EnvironmentAttribute.builder(EnvironmentAttributeTypes.ACTIVITY).defaultValue(Activity.IDLE).build());
    }

    // Called at mod init: the tracks must exist before the server reads the timeline
    public static void register() {
    }

    // What the npc's track says at its bed, empty when it has none. With no period (an outlaw) it is idle there
    public static Optional<Activity> activity(NpcEntity npc) {
        Optional<BlockPos> bed = npc.household().bed();
        if(bed.isEmpty() || npc.getIdentity().isEmpty())
            return Optional.empty();
        Period period = npc.getIdentity().get().routine().period();
        if(period == Period.ALWAYS)
            return Optional.of(Activity.IDLE);
        BlockPos head = bed.get();
        // The parity of the bed head picks the watch
        EnvironmentAttribute<Activity> track = period == Period.DAY ? DAY : (head.getX() + head.getY() + head.getZ() & 1) == 0 ? FIRST_WATCH : SECOND_WATCH;
        return Optional.of(npc.getEntityWorld().getEnvironmentAttributes().getAttributeValue(track, head));
    }

    // Work is at a link, the links in turn; anything else is at the bed. In a fight the point it fought from stays, the centre of the ring its chase is held to
    public static void setHome(NpcEntity npc) {
        if(npc.getTarget() != null) {
            // A commoner that flees hops to spots round itself, which an anchor would corner. A fighter keeps the point it fought from; one with no home has the point it was born or left at, or none
            BlockPos home = null;
            if(npc.stance() == Stance.FIGHT)
                home = !npc.isResident() ? npc.wildHome() : npc.hasPositionTarget() ? npc.getPositionTarget() : npc.household().bed().get();
            if(home == null)
                npc.clearPositionTarget();
            else
                npc.setPositionTarget(home, CHASE_RADIUS);
            return;
        }
        Optional<Activity> activity = activity(npc);
        if(activity.isEmpty()) {
            // Not a resident: a wild NPC loiters round where it was born or left. An egg or a summon keeps the home it was given
            if(npc.isWild())
                npc.setPositionTarget(npc.wildHome(), HOME_RADIUS);
            return;
        }
        List<BlockPos> links = npc.household().links();
        BlockPos home = npc.household().bed().get();
        int radius = HOME_RADIUS;
        // A bed that is broken or replaced is not gone to: at rest it wanders round where it was, as it does when idle
        if(activity.get() == Activity.WORK && !links.isEmpty()) {
            home = links.get((int) (npc.getEntityWorld().getTime() / WORK_SPELL % links.size()));
            radius = STATION_RADIUS;
        } else if(npc.getIdentity().get().routine().confined() || activity.get() == Activity.REST && Residents.tagged(npc.getEntityWorld(), home))
            radius = BED_RADIUS;
        npc.setPositionTarget(home, radius);
    }

    // Inside the ring round its home point, or with none
    private static boolean inRing(NpcEntity npc, BlockPos pos, int radius) {
        return !npc.hasPositionTarget() || npc.getPositionTarget().isWithinDistance(pos, radius);
    }

    // An enemy a fighter may take on sight: in view inside the ring round its home point
    public static boolean inSight(NpcEntity npc, LivingEntity target) {
        return inRing(npc, target.getBlockPos(), npc.getPositionTargetRange() == STATION_RADIUS ? POST_SIGHT_RADIUS : SIGHT_RADIUS);
    }

    // An enemy it may take or keep: a commoner's threat is about itself, and a fighter fights on while it is inside its chase ring, or the enemy is at its heels
    public static boolean withinReach(NpcEntity npc, LivingEntity target) {
        return inRing(npc, npc.getBlockPos(), CHASE_RADIUS) || !npc.isFighter() || npc.squaredDistanceTo(target) <= DEFENCE * DEFENCE;
    }
}
