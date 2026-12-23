package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.NpcTerritory;

// A fighter's target is any enemy in the sight ring round its home point, which vanilla's goal never asks
public class SightTargetGoal extends ActiveTargetGoal<LivingEntity> {
    // Ticks
    private static final int UNSEEN_MEMORY = 300;

    private final NpcEntity npc;

    public SightTargetGoal(NpcEntity npc) {
        super(npc, LivingEntity.class, true, (target, world) -> NpcTerritory.inSight(npc, target));
        this.npc = npc;
    }

    // A sleeper wakes only to a blow or a call
    @Override
    public boolean canStart() {
        return npc.isFighter() && !npc.isSleeping() && super.canStart();
    }

    // Kept when something else clears it, and long out of sight, as the safe way round can hide the enemy
    @Override
    public void start() {
        super.start();
        target = targetEntity;
        maxTimeWithoutVisibility = UNSEEN_MEMORY;
    }
}
