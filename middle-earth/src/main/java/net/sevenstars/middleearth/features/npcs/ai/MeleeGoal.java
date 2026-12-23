package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.sevenstars.middleearth.features.npcs.NpcEntity;

// Not pausing when idle: that setting ends a fight with an enemy outside the home radius
public class MeleeGoal extends MeleeAttackGoal {
    private final NpcEntity npc;

    public MeleeGoal(NpcEntity npc) {
        super(npc, NpcEntity.RUN_SPEED, false);
        this.npc = npc;
    }

    private boolean fights() {
        return npc.stance() == NpcEntity.Stance.FIGHT;
    }

    @Override
    public boolean canStart() {
        return fights() && super.canStart();
    }

    @Override
    public boolean shouldContinue() {
        return fights() && super.shouldContinue();
    }
}
