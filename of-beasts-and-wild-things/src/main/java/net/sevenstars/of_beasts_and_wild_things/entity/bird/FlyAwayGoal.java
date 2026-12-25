package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.FleeEntityGoal;

// Flees from players and predators through the air instead of along the ground
public class FlyAwayGoal extends FleeEntityGoal<LivingEntity> {
    public FlyAwayGoal(FlyingBirdEntity bird, float distance, double slowSpeed, double fastSpeed) {
        super(bird, LivingEntity.class, distance, slowSpeed, fastSpeed, BirdEntity::isThreat);
    }

    @Override
    public boolean canStart() {
        if (!super.canStart()) return false;
        this.fleePath = this.fleeingEntityNavigation.findPathTo(this.fleePath.getTarget().up(WalkingBirdPathNodeMaker.FLIGHT_HEIGHT), 0);
        return this.fleePath != null;
    }
}
