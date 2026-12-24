package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.player.PlayerEntity;

// Flees from players through the air instead of along the ground
public class FlyAwayGoal extends FleeEntityGoal<PlayerEntity> {
    static final int HEIGHT = 4;

    public FlyAwayGoal(FlyingBirdEntity bird, float distance, double slowSpeed, double fastSpeed) {
        super(bird, PlayerEntity.class, distance, slowSpeed, fastSpeed);
    }

    @Override
    public boolean canStart() {
        if (!super.canStart()) return false;
        Path path = this.fleeingEntityNavigation.findPathTo(this.fleePath.getTarget().up(HEIGHT), 0);
        if (path != null) this.fleePath = path;
        return true;
    }
}
