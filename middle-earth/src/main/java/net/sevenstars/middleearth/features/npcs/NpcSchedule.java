package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeTypes;
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.MiddleEarth;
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

    // Work is at a link, the links in turn; anything else is at the bed
    public static void setHome(NpcEntity npc) {
        // The fight comes before the day, and vanilla's pickers keep to the home point
        if(npc.getTarget() != null) {
            npc.clearPositionTarget();
            return;
        }
        Optional<Activity> activity = activity(npc);
        if(activity.isEmpty()) {
            // One that was a resident would be walked back to where it left
            if(npc.isWild())
                npc.clearPositionTarget();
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
}
