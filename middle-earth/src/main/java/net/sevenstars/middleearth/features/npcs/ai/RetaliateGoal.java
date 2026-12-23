package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.sevenstars.middleearth.features.npcs.NpcEntity;

import org.jetbrains.annotations.Nullable;

public class RetaliateGoal extends RevengeGoal {
    public RetaliateGoal(NpcEntity npc) {
        super(npc);
    }

    // Vanilla also wants the attacker inside the home radius, which would tie a fighter to its post
    @Override
    protected boolean canTrack(@Nullable LivingEntity target, TargetPredicate predicate) {
        return target != null && predicate.test(getServerWorld(mob), mob, target);
    }
}
