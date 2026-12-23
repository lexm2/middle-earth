package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import net.sevenstars.middleearth.features.npcs.NpcEntity;

// For commoners, whose target is only an enemy after them
public class ThreatGoal extends ActiveTargetGoal<LivingEntity> {
    // In blocks
    private static final double RANGE = 16;
    // A player counts when this close, its intent unknown
    private static final double PLAYER_RANGE = 8;
    // One try in this many, so about once a second
    private static final int CHANCE = 20;

    private final NpcEntity npc;

    public ThreatGoal(NpcEntity npc) {
        super(npc, LivingEntity.class, CHANCE, true, false, null);
        this.npc = npc;
    }

    // A blow wakes a sleeper and names its threat
    @Override
    public boolean canStart() {
        return !npc.isFighter() && npc.getTarget() == null && !npc.isSleeping() && super.canStart();
    }

    // Dropped once it targets someone else, or the player moves off
    @Override
    public boolean shouldContinue() {
        LivingEntity threat = npc.getTarget();
        boolean after = threat instanceof MobEntity mob ? mob.getTarget() == npc : threat == null || npc.squaredDistanceTo(threat) < RANGE * RANGE;
        return after && super.shouldContinue();
    }

    // Cheapest check first, the sight ray is last
    @Override
    protected void findClosestTarget() {
        ServerWorld world = getServerWorld(npc);
        TargetPredicate enemy = TargetPredicate.createAttackable();
        targetEntity = world.getClosestEntity(world.getEntitiesByClass(MobEntity.class, npc.getBoundingBox().expand(RANGE), other -> other.getTarget() == npc),
                enemy.setBaseMaxDistance(RANGE), npc, npc.getX(), npc.getEyeY(), npc.getZ());
        if(targetEntity == null)
            targetEntity = world.getClosestPlayer(enemy.setBaseMaxDistance(PLAYER_RANGE), npc, npc.getX(), npc.getEyeY(), npc.getZ());
    }
}
