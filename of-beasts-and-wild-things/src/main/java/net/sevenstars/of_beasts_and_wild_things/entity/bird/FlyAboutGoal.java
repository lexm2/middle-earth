package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.ai.goal.FlyGoal;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

// Now and then takes off for another spot
public class FlyAboutGoal extends FlyGoal {
    public FlyAboutGoal(FlyingBirdEntity bird, int chance) {
        super(bird, 1.0);
        this.chance = chance;
    }

    // raised, or they would walk to a spot on the ground nearby
    @Nullable
    @Override
    protected Vec3d getWanderTarget() {
        Vec3d target = super.getWanderTarget();
        return target == null ? null : target.add(0.0, WalkingBirdPathNodeMaker.FLIGHT_HEIGHT, 0.0);
    }
}
