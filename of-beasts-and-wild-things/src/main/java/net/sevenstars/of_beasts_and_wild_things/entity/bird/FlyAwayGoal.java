package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.entity.player.PlayerEntity;

// Flees from players through the air instead of along the ground
public class FlyAwayGoal extends FleeEntityGoal<PlayerEntity> {
    // more than they would climb on foot, so they take off even when the raised spot isn't open air
    static final int HEIGHT = WalkingBirdPathNodeMaker.MAX_CLIMB + 2;

    public FlyAwayGoal(FlyingBirdEntity bird, float distance, double slowSpeed, double fastSpeed) {
        super(bird, PlayerEntity.class, distance, slowSpeed, fastSpeed);
    }

    @Override
    public boolean canStart() {
        if (!super.canStart()) return false;
        this.fleePath = this.fleeingEntityNavigation.findPathTo(this.fleePath.getTarget().up(HEIGHT), 0);
        return this.fleePath != null;
    }
}
