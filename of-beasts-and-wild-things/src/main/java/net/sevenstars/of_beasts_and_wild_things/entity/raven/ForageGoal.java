package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.goal.WanderAroundGoal;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

// Short trips over the ground in hops instead of along a path
class ForageGoal extends WanderAroundGoal {
    private static final int GIVE_UP_TICKS = 200;
    private final RavenEntity raven;
    private int startAge, hopPause;

    ForageGoal(RavenEntity raven) {
        super(raven, 1.0, 60);
        this.raven = raven;
    }

    @Override
    public boolean canStart() {
        return this.raven.isOnGround() && this.raven.getNavigation().isIdle() && !RoostGoal.isTree(this.raven.getSteppingBlockState()) && super.canStart();
    }

    @Nullable
    @Override
    protected Vec3d getWanderTarget() {
        return FuzzyTargeting.find(this.raven, 5, 1);
    }

    @Override
    public void start() {
        this.startAge = this.raven.age;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (!this.raven.isOnGround() || --this.hopPause > 0) return;
        this.raven.hop(new Vec3d(this.targetX, this.targetY, this.targetZ));
        // now and then a second one right away
        this.hopPause = this.raven.getRandom().nextInt(4) == 0 ? 1 : 6 + this.raven.getRandom().nextInt(9);
    }

    @Override
    public boolean shouldContinue() {
        return this.raven.age - this.startAge < GIVE_UP_TICKS && !this.raven.isTouchingWater()
                && this.raven.squaredDistanceTo(this.targetX, this.raven.getY(), this.targetZ) > 0.12;
    }
}
