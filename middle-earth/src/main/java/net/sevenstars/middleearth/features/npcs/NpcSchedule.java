package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeTypes;
import net.minecraft.world.attribute.timeline.Timeline;
import net.minecraft.world.attribute.timeline.TimelineEntry;
import net.minecraft.world.attribute.timeline.TrackEvaluator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;
import net.sevenstars.middleearth.features.npcs.settlement.Residents;

import java.util.List;
import java.util.Optional;

// The NPC day as tracks of vanilla's timeline: idle, work or rest. The times are data, in timeline/npc_schedule.json.
// They are read through the tracks' own evaluators and not the world's attribute, so that each bed can read its own time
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
    public static final EnvironmentAttribute<Activity> WATCH = track("npc_watch");
    // Ticks over which a village goes to bed and gets up, each bed keeping its own place in the spread
    private static final int SPREAD = 1500;
    private static final RegistryKey<Timeline> SCHEDULE = RegistryKey.of(RegistryKeys.TIMELINE, MiddleEarth.id("npc_schedule"));

    // The timeline the evaluators were built from, which is another instance when a world or a datapack brings its own
    private static @Nullable Timeline built;
    private static TrackEvaluator<Activity> day, watch;
    // Half the schedule's period: the second watch is the first read this much later
    private static int half;

    private static EnvironmentAttribute<Activity> track(String name) {
        return Registry.register(Registries.ENVIRONMENTAL_ATTRIBUTE, MiddleEarth.id("gameplay/" + name),
                EnvironmentAttribute.builder(EnvironmentAttributeTypes.ACTIVITY).defaultValue(Activity.IDLE).build());
    }

    // Called at mod init: the tracks must exist before the server reads the timeline
    public static void register() {
    }

    // Refuses a timeline that lacks what the schedule reads, naming it, so that bad data fails at load and not in a resident's tick
    public static void checkTimeline(Registry<Timeline> timelines) {
        Timeline timeline = timelines.getValueOrThrow(SCHEDULE);
        evaluator(timeline, DAY);
        evaluator(timeline, WATCH);
        period(timeline);
    }

    private static int period(Timeline timeline) {
        return timeline.getPeriod().orElseThrow(() -> new IllegalStateException("Timeline " + SCHEDULE.getValue() + " has no period_ticks"));
    }

    @SuppressWarnings("unchecked")
    private static TrackEvaluator<Activity> evaluator(Timeline timeline, EnvironmentAttribute<Activity> attribute) {
        TimelineEntry<Activity, Activity> entry = (TimelineEntry<Activity, Activity>) timeline.tracks.get(attribute);
        if(entry == null)
            throw new IllegalStateException("Timeline " + SCHEDULE.getValue() + " has no track for " + attribute);
        // The track's interpolator as vanilla's own read passes it
        return entry.argumentTrack().createEvaluator(timeline.getPeriod(), entry.modifier().argumentKeyframeLerp(attribute));
    }

    // The evaluators of the world's timeline, built again when it is not the one they came from
    private static void load(World world) {
        Timeline timeline = world.getRegistryManager().getOrThrow(RegistryKeys.TIMELINE).getValueOrThrow(SCHEDULE);
        if(timeline == built)
            return;
        day = evaluator(timeline, DAY);
        watch = evaluator(timeline, WATCH);
        half = period(timeline) / 2;
        built = timeline;
    }

    // How far into the spread this bed sits, the same every night and after a reload
    private static int offset(BlockPos head) {
        return Math.floorMod(MathHelper.hashCode(head), SPREAD);
    }

    // What the npc's track says at its bed, empty when it has none. With no period (an outlaw) it is idle there.
    // A day resident is late by its bed's offset all day: it rises, works and sleeps in its own place in the village's spread
    public static Optional<Activity> activity(NpcEntity npc) {
        Optional<BlockPos> bed = npc.household().bed();
        if(bed.isEmpty() || npc.getIdentity().isEmpty())
            return Optional.empty();
        Period period = npc.getIdentity().get().routine().period();
        if(period == Period.ALWAYS)
            return Optional.of(Activity.IDLE);
        BlockPos head = bed.get();
        World world = npc.getEntityWorld();
        load(world);
        long time = world.getTimeOfDay();
        if(period == Period.DAY)
            return Optional.of(day.get(time - offset(head)));
        // The parity of the bed head picks the watch, and the second is the first read half a period later
        return Optional.of(watch.get((head.getX() + head.getY() + head.getZ() & 1) == 0 ? time : time + half));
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
