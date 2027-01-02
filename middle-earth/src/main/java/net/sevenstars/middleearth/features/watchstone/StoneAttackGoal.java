package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;

class StoneAttackGoal extends MeleeAttackGoal {
    private final WatchStoneEntity stone;
    private int nextBlow;

    StoneAttackGoal(WatchStoneEntity stone) {
        super(stone, 1, true);
        this.stone = stone;
    }

    @Override
    protected void resetCooldown() {
        nextBlow = stone.age + stone.getStyle().cooldown;
    }

    @Override
    protected boolean isCooledDown() {
        return stone.age >= nextBlow;
    }

    // Or the first blow after waking goes the wrong way
    @Override
    protected boolean canAttack(LivingEntity target) {
        return super.canAttack(target) && stone.isFacing(target);
    }

    @Override
    public void tick() {
        super.tick();
        LivingEntity target = mob.getTarget();
        if(target == null)
            return;
        // Nothing pushes it back, so it would walk on into them
        mob.getNavigation().setSpeed(stone.isCloseTo(target) && mob.canSee(target) ? 0 : 1);
        // A path ends one block short, and that can be just too far to hit someone who stands still
        if(mob.getNavigation().isIdle() && mob.squaredDistanceTo(target) < 4 && !mob.isInAttackRange(target) && mob.canSee(target))
            mob.getMoveControl().moveTo(target.getX(), target.getY(), target.getZ(), 1);
    }
}
