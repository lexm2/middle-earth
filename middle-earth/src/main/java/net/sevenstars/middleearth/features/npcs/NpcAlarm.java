package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.Entity;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class NpcAlarm {
    // Vanilla forgets attackers after 5 seconds, which would end fights with neutrals
    private static final long GRUDGE_TICKS = 20 * 60;

    // Offender to the tick the grudge ends, not saved
    private final Map<UUID, Long> grudges = new HashMap<>();

    public void bearGrudge(Entity offender, long now) {
        grudges.values().removeIf(end -> end <= now);
        grudges.put(offender.getUuid(), now + GRUDGE_TICKS);
    }

    public boolean hasGrudgeAgainst(Entity other, long now) {
        return grudges.getOrDefault(other.getUuid(), 0L) > now;
    }
}
