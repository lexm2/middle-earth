package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.util.math.Vec3d;

// exported from fell_beast.bbmodel, edit it there; in ticks of each clip at normal speed
class FellBeastMarkers {
    static final float BITE_STRIKE = 28.33F, BITE_DONE = 33.33F;
    static final float LEFT_CLAW_STRIKE = 28.33F, LEFT_CLAW_DONE = 33.33F;
    static final float RIGHT_CLAW_STRIKE = 28.33F, RIGHT_CLAW_DONE = 33.33F;
    static final float FLY_BITE_STRIKE = 0.83F, FLY_BITE_DONE = 20.0F;
    static final int[] TAKE_OFF_FLAPS = {30};
    static final int[] FLY_FLAPS = {11};
    static final int[] CLIMB_FLAPS = {11};
    static final int[] HOVER_FLAPS = {5, 40};
    static final int TAKE_OFF_LENGTH = 40, LANDED_LENGTH = 28, FLY_LENGTH = 40, CLIMB_LENGTH = 20, HOVER_LENGTH = 70;
    // blocks a planted foot moves back in a tick
    static final float WALK_STEP = 0.1F;
    // middle of each wing box when gliding: blocks to the left, up and forward
    static final Vec3d[] WING_BOXES = {new Vec3d(2.8, 3.2, 1.0), new Vec3d(-2.8, 3.2, 1.0), new Vec3d(6.6, 4.2, 1.7), new Vec3d(-6.6, 4.2, 1.7)};
}
