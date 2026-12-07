package net.sevenstars.middleearth.features.npcs.classes;

import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;

public class NpcRoutines {
    // Guards, patrols, scouts and the orcs who work shifts
    public final static RoutineData SHIFTS = RoutineData.builder(Period.SHIFTS).build();
    // Leaders and hunters. Doesn't run from a fight
    public final static RoutineData DAY = RoutineData.builder(Period.DAY).build();
    // Gatherers, herders and trades
    public final static RoutineData TIMID_DAY = RoutineData.builder(Period.DAY).timid().build();
    public final static RoutineData OUTLAW = RoutineData.builder(Period.ALWAYS).build();
}
