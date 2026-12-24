package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public final class BirdMotion {
    private BirdMotion() {
    }

    // flapping slows the fall
    public static void glide(LivingEntity bird) {
        Vec3d velocity = bird.getVelocity();
        if (!bird.isOnGround() && velocity.y < 0.0) bird.setVelocity(velocity.multiply(1.0, 0.6, 1.0));
    }
}
