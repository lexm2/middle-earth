package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.util.math.BlockPos;

// Flees from players and predators through the air instead of along the ground
public class FlyAwayGoal extends FleeEntityGoal<LivingEntity> {
    private final FlyingBirdEntity bird;

    public FlyAwayGoal(FlyingBirdEntity bird, float distance, double slowSpeed, double fastSpeed) {
        super(bird, LivingEntity.class, distance, slowSpeed, fastSpeed, BirdEntity::isThreat);
        this.bird = bird;
    }

    @Override
    public boolean canStart() {
        if (!super.canStart()) return false;
        BlockPos target = this.fleePath.getTarget();
        this.fleePath = this.fleeingEntityNavigation.findPathTo(target.withY(this.bird.flightY(target.getY())), 0);
        return this.fleePath != null;
    }
}
