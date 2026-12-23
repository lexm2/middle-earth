package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.util.Hand;
import net.sevenstars.middleearth.features.npcs.NpcEntity;

// Off-hand shield up against shooters, down within reach for the melee goal
// Holds no control so the melee goal keeps walking
public class ShieldGoal extends Goal {
    // Ticks down after being knocked, as an axe's on a player
    private static final int DISABLED_TICKS = 100;

    private final NpcEntity npc;
    // Age from which it may be raised again
    private int disabledUntil;

    public ShieldGoal(NpcEntity npc) {
        this.npc = npc;
    }

    private static boolean shoots(LivingEntity target) {
        return target instanceof RangedAttackMob || target.isHolding(NpcEntity::isRanged);
    }

    private boolean wants() {
        LivingEntity target = npc.getTarget();
        return target != null && npc.getOffHandStack().contains(DataComponentTypes.BLOCKS_ATTACKS) && npc.stance() == NpcEntity.Stance.FIGHT
                && !npc.holdsRanged() && shoots(target) && !npc.isInAttackRange(target);
    }

    @Override
    public boolean canStart() {
        return npc.age >= disabledUntil && wants();
    }

    // Lowered by something else, an axe's blow
    @Override
    public boolean shouldContinue() {
        if(!npc.isUsingItem()) {
            disabledUntil = npc.age + DISABLED_TICKS;
            return false;
        }
        return wants();
    }

    @Override
    public void start() {
        npc.setCurrentHand(Hand.OFF_HAND);
    }

    @Override
    public void stop() {
        if(npc.isUsingItem() && npc.getActiveHand() == Hand.OFF_HAND)
            npc.clearActiveItem();
    }
}
