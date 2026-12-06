package net.sevenstars.middleearth.features.npcs.classes;

import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Outing;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;
import net.sevenstars.middleearth.features.npcs.classes.data.StationKind;

public class NpcRoutines {
    // The rank and file patrol and go out with those who work beyond the walls
    public final static RoutineData WATCH = RoutineData.builder(Period.SHIFTS).add(Outing.PATROL, 3).add(Outing.ESCORT, 1).build();
    public final static RoutineData HUNTING_WATCH = RoutineData.builder(Period.SHIFTS).add(Outing.PATROL, 3).add(Outing.HUNT, 1).build();
    public final static RoutineData GUARD = RoutineData.builder(Period.SHIFTS).add(Outing.POST, 1).build();
    // Scouts need to hunt for food to live
    public final static RoutineData SCOUT = RoutineData.builder(Period.SHIFTS).add(Outing.HUNT, 3).add(Outing.PATROL, 1).build();
    public final static RoutineData OUTLAW = RoutineData.builder(Period.ALWAYS).add(Outing.HUNT, 2).add(Outing.FORAGE, 1).build();
    public final static RoutineData LEADER = RoutineData.builder(Period.DAY).add(Outing.PATROL, 1).add(Outing.TABLE, 2).add(Outing.VISIT, 1).build();
    // Bounders stay in the Shire biome.
    public final static RoutineData BOUNDS_WATCH = RoutineData.builder(Period.SHIFTS).keepingBounds().build();

    public final static RoutineData GATHERER = RoutineData.builder(Period.DAY).timid().add(Outing.VISIT, 1).add(Outing.TABLE, 1).add(Outing.FORAGE, 1).build();
    public final static RoutineData GATHERER_AND_FISHER = RoutineData.builder(Period.DAY).timid().add(Outing.VISIT, 1).add(Outing.TABLE, 1).add(Outing.FORAGE, 3).add(Outing.FISH, 2).add(Outing.FARM, 2).build();
    public final static RoutineData GATHERER_AND_HUNTER = RoutineData.builder(Period.DAY).timid().add(Outing.VISIT, 1).add(Outing.TABLE, 1).add(Outing.FORAGE, 3).add(Outing.HUNT, 1).add(Outing.FARM, 2).build();
    // Dwarves trade their work for food
    public final static RoutineData DWARF = RoutineData.builder(Period.DAY).timid().add(Outing.VISIT, 1).add(Outing.TABLE, 1).add(Outing.MINE, 3).build();
    public final static RoutineData HOBBIT = RoutineData.builder(Period.DAY).timid().add(Outing.TABLE, 2).add(Outing.VISIT, 2).add(Outing.FORAGE, 4).add(Outing.FISH, 1).add(Outing.FARM, 2).build();

    public final static RoutineData WORKER = RoutineData.builder(Period.SHIFTS).working(StationKind.FORGE, StationKind.HEARTH, StationKind.WOOD_PILE)
            .add(Outing.WORK, 2).add(Outing.MINE, 2).add(Outing.CHOP, 2).add(Outing.FORAGE, 1).build();
}
