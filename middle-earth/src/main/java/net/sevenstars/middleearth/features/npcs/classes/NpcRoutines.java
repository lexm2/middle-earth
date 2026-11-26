package net.sevenstars.middleearth.features.npcs.classes;

import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Activity;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;
import net.sevenstars.middleearth.features.npcs.classes.data.StationKind;

// Orcs and goblins stay out of the sun: their pools, or their classes in a mixed pool, are marked shunningSun()
public class NpcRoutines {
    // The rank and file patrol and go out with those who work beyond the walls
    public final static RoutineData WATCH = RoutineData.builder(Period.SHIFTS).add(Activity.PATROL, 3).add(Activity.ESCORT, 1).build();
    public final static RoutineData HUNTING_WATCH = RoutineData.builder(Period.SHIFTS).add(Activity.PATROL, 3).add(Activity.HUNT, 1).build();
    public final static RoutineData GUARD = RoutineData.builder(Period.SHIFTS).add(Activity.POST, 1).build();
    // Scouts need to hunt for food to live
    public final static RoutineData SCOUT = RoutineData.builder(Period.SHIFTS).add(Activity.HUNT, 3).add(Activity.PATROL, 1).build();
    public final static RoutineData OUTLAW = RoutineData.builder(Period.ALWAYS).add(Activity.HUNT, 2).add(Activity.FORAGE, 1).build();
    public final static RoutineData LEADER = RoutineData.builder(Period.DAY).add(Activity.PATROL, 1).add(Activity.TABLE, 2).add(Activity.VISIT, 1).build();
    // Bounders stay in the Shire biome.
    public final static RoutineData BOUNDS_WATCH = RoutineData.builder(Period.SHIFTS).keepingBounds().build();

    public final static RoutineData GATHERER = RoutineData.builder(Period.DAY).timid().add(Activity.VISIT, 1).add(Activity.TABLE, 1).add(Activity.FORAGE, 1).build();
    public final static RoutineData GATHERER_AND_FISHER = RoutineData.builder(Period.DAY).timid().add(Activity.VISIT, 1).add(Activity.TABLE, 1).add(Activity.FORAGE, 3).add(Activity.FISH, 2).add(Activity.FARM, 2).build();
    public final static RoutineData GATHERER_AND_HUNTER = RoutineData.builder(Period.DAY).timid().add(Activity.VISIT, 1).add(Activity.TABLE, 1).add(Activity.FORAGE, 3).add(Activity.HUNT, 1).add(Activity.FARM, 2).build();
    // Dwarves trade their work for food
    public final static RoutineData DWARF = RoutineData.builder(Period.DAY).timid().add(Activity.VISIT, 1).add(Activity.TABLE, 1).add(Activity.MINE, 3).build();
    public final static RoutineData HOBBIT = RoutineData.builder(Period.DAY).timid().add(Activity.TABLE, 2).add(Activity.VISIT, 2).add(Activity.FORAGE, 4).add(Activity.FISH, 1).add(Activity.FARM, 2).build();

    public final static RoutineData WORKER = RoutineData.builder(Period.SHIFTS).working(StationKind.FORGE, StationKind.HEARTH, StationKind.WOOD_PILE)
            .add(Activity.WORK, 2).add(Activity.MINE, 2).add(Activity.CHOP, 2).add(Activity.FORAGE, 1).build();
}
