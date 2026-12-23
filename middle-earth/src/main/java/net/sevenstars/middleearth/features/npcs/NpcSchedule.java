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
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;
import net.sevenstars.middleearth.features.npcs.settlement.BedTag.Watch;

import java.util.List;
import java.util.Optional;

// NPC day as tracks of vanilla's timeline, times in timeline/npc_schedule.json
// Read through the tracks' own evaluators so that each bed can read its own time
public class NpcSchedule {
    // Ticks at one link before the next
    private static final int WORK_SPELL = 600;

    public static final EnvironmentAttribute<Activity> DAY = track("npc_day");
    public static final EnvironmentAttribute<Activity> WATCH = track("npc_watch");
    // Ticks over which a village goes to bed and gets up, each bed keeping its own place in the spread
    private static final int SPREAD = 1500;
    private static final RegistryKey<Timeline> SCHEDULE = RegistryKey.of(RegistryKeys.TIMELINE, MiddleEarth.id("npc_schedule"));

    // Built by checkTimeline at server start
    private static TrackEvaluator<Activity> day, watch;
    // Half the schedule's period, the second watch's lag
    private static int half;

    private static EnvironmentAttribute<Activity> track(String name) {
        return Registry.register(Registries.ENVIRONMENTAL_ATTRIBUTE, MiddleEarth.id("gameplay/" + name),
                EnvironmentAttribute.builder(EnvironmentAttributeTypes.ACTIVITY).defaultValue(Activity.IDLE).build());
    }

    // Fails at load on bad data, not in a resident's tick
    public static void checkTimeline(Registry<Timeline> timelines) {
        Timeline timeline = timelines.getValueOrThrow(SCHEDULE);
        TrackEvaluator<Activity> newDay = evaluator(timeline, DAY);
        TrackEvaluator<Activity> newWatch = evaluator(timeline, WATCH);
        half = period(timeline) / 2;
        day = newDay;
        watch = newWatch;
    }

    private static int period(Timeline timeline) {
        return timeline.getPeriod().orElseThrow(() -> new IllegalStateException("Timeline " + SCHEDULE.getValue() + " has no period_ticks"));
    }

    @SuppressWarnings("unchecked")
    private static TrackEvaluator<Activity> evaluator(Timeline timeline, EnvironmentAttribute<Activity> attribute) {
        TimelineEntry<Activity, Activity> entry = (TimelineEntry<Activity, Activity>) timeline.tracks.get(attribute);
        if(entry == null)
            throw new IllegalStateException("Timeline " + SCHEDULE.getValue() + " has no track for " + attribute);
        // Interpolator as vanilla's own read passes it
        return entry.argumentTrack().createEvaluator(timeline.getPeriod(), entry.modifier().argumentKeyframeLerp(attribute));
    }

    // Same every night and after a reload
    private static int offset(BlockPos head) {
        return Math.floorMod(MathHelper.hashCode(head), SPREAD);
    }

    // Empty without a bed, idle with no period (outlaws)
    // A day resident runs late by its bed's offset
    // Sun shunners take the day track half a period late, whatever their period
    public static Optional<Activity> activity(NpcEntity npc) {
        Optional<BlockPos> bed = npc.household().bed();
        if(bed.isEmpty() || npc.getIdentity().isEmpty())
            return Optional.empty();
        NpcIdentity identity = npc.getIdentity().get();
        Period period = identity.routine().period();
        boolean night = identity.npcClass().value().shunsSun();
        if(period == Period.ALWAYS && !night)
            return Optional.of(Activity.IDLE);
        BlockPos head = bed.get();
        World world = npc.getEntityWorld();
        long time = world.getTimeOfDay();
        if(night)
            return Optional.of(day.get(time + half - offset(head)));
        if(period == Period.DAY)
            return Optional.of(day.get(time - offset(head)));
        // On duty on the hour and off late by the bed's offset, so one watch is always on
        long shifted = time + (npc.household().watch().orElse(Watch.FIRST) == Watch.SECOND ? half : 0);
        return Optional.of(watch.get(shifted) == Activity.WORK || watch.get(shifted - offset(head)) == Activity.WORK ? Activity.WORK : Activity.REST);
    }

    public static boolean isDoing(NpcEntity npc, Activity activity) {
        return activity(npc).equals(Optional.of(activity));
    }

    // Empty unless at work and not fighting. Beds take turns at their own offset
    public static Optional<BlockPos> link(NpcEntity npc) {
        List<BlockPos> links = npc.household().links();
        if(links.isEmpty() || npc.getTarget() != null || !isDoing(npc, Activity.WORK))
            return Optional.empty();
        long turn = Math.floorMod(npc.getEntityWorld().getTime() + offset(npc.household().bed().get()), (long) WORK_SPELL * links.size());
        return Optional.of(links.get((int) (turn / WORK_SPELL)));
    }
}
