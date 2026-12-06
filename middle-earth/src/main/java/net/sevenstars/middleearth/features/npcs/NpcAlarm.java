package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.world.ServerWorld;

import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class NpcAlarm {
    // Vanilla forgets attackers after 5 seconds, which would end fights with neutrals
    private static final long GRUDGE_TICKS = 20 * 60;

    // Offender to the tick the grudge ends, not saved
    private final Map<UUID, Long> grudges = new HashMap<>();
    // Last target called about or answered: once per enemy, and helpers do not call in turn
    private @Nullable UUID raised;

    public void bearGrudge(Entity offender, long now) {
        grudges.values().removeIf(end -> end <= now);
        grudges.put(offender.getUuid(), now + GRUDGE_TICKS);
    }

    public boolean hasGrudgeAgainst(Entity other, long now) {
        return grudges.getOrDefault(other.getUuid(), 0L) > now;
    }

    // Each helper is told the enemy struck it; its revenge goal does the rest
    public void call(ServerWorld world, NpcEntity caller, LivingEntity target) {
        if(target.getUuid().equals(raised))
            return;
        raised = target.getUuid();
        if(caller.household().refuge().isEmpty() || !NpcRelations.isEnemy(caller, target))
            return;
        double range = caller.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
        for(NpcEntity helper : world.getEntitiesByClass(NpcEntity.class, caller.getBoundingBox().expand(range), other -> answers(other, caller))) {
            helper.alarm().raised = target.getUuid();
            helper.setAttacker(target);
        }
    }

    // A friend of the same site, free to fight. One in a fight of its own is left to it
    private static boolean answers(NpcEntity helper, NpcEntity caller) {
        return helper != caller && helper.isFighter() && helper.getTarget() == null && helper.household().refuge().equals(caller.household().refuge()) && helper.isTeammate(caller);
    }
}
