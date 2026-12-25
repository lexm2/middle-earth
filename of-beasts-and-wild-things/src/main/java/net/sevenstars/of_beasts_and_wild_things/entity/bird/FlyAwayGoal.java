package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.entity.player.PlayerEntity;
import net.sevenstars.of_beasts_and_wild_things.utils.EntityTypeTagsWT;

// Flees from players and predators through the air instead of along the ground
public class FlyAwayGoal extends FleeEntityGoal<LivingEntity> {
    // more than they would climb on foot, so they take off even when the raised spot isn't open air
    static final int HEIGHT = WalkingBirdPathNodeMaker.MAX_CLIMB + 2;

    public FlyAwayGoal(FlyingBirdEntity bird, float distance, double slowSpeed, double fastSpeed) {
        super(bird, LivingEntity.class, distance, slowSpeed, fastSpeed,
                threat -> threat instanceof PlayerEntity || threat.getType().isIn(EntityTypeTagsWT.PREDATORS));
    }

    @Override
    public boolean canStart() {
        if (!super.canStart()) return false;
        this.fleePath = this.fleeingEntityNavigation.findPathTo(this.fleePath.getTarget().up(HEIGHT), 0);
        return this.fleePath != null;
    }
}
