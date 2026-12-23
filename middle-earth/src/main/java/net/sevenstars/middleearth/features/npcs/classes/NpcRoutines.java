package net.sevenstars.middleearth.features.npcs.classes;

import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;

public class NpcRoutines {
    // Guards, patrols, scouts and the orcs who work shifts
    public static final RoutineData SHIFTS = new RoutineData(Period.SHIFTS, false, false);
    // Leaders and hunters. Doesn't run from a fight
    public static final RoutineData DAY = new RoutineData(Period.DAY, false, false);
    // Gatherers, herders and trades. Runs home from a fight and leaves it to the guards
    public static final RoutineData TIMID_DAY = new RoutineData(Period.DAY, true, false);
    public static final RoutineData OUTLAW = new RoutineData(Period.ALWAYS, false, false);
    // Keeps to its bed, at any hour
    public static final RoutineData CONFINED = new RoutineData(Period.DAY, false, true);
}
