package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.EnumSet;

// Once it has been calm for a while. An enemy or a fire takes over, and then the wait starts again
class ReturnToPostGoal extends Goal {
    private static final int CALM_TICKS = 600;
    private static final int RETURN_TICKS = 1200;
    private static final int TURNING_SPEED = 6;

    private final WatchStoneEntity stone;
    private int ticks;
    private int waited;
    private BlockPos post;

    ReturnToPostGoal(WatchStoneEntity stone) {
        this.stone = stone;
        setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        return stone.getTarget() == null;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        ticks = 0;
        waited = 0;
        post = null;
    }

    @Override
    public void stop() {
        stone.getNavigation().stop();
    }

    @Override
    public void tick() {
        // It can have got one since this goal was last asked to continue
        if(stone.getTarget() != null || ++ticks < CALM_TICKS)
            return;
        if(ticks % 10 == 0)
            post = stone.findPost(waited > WatchStoneEntity.PATIENCE_TICKS);
        if(post == null)
            return;
        Vec3d spot = post.toBottomCenterPos();
        boolean arrived = stone.squaredDistanceTo(spot) < 1;
        if(!arrived && ticks < CALM_TICKS + RETURN_TICKS) {
            if(ticks % 10 == 0)
                stone.getNavigation().startMovingTo(spot.x, spot.y, spot.z, 0, 0.62);
            return;
        }
        stone.getNavigation().stop();
        stone.setVelocity(Vec3d.ZERO);
        float yaw = MathHelper.stepUnwrappedAngleTowards(stone.getBodyYaw(), stone.getPostYaw(), TURNING_SPEED);
        if(arrived && MathHelper.angleBetween(yaw, stone.getPostYaw()) > 0.1f)
            stone.face(yaw);
        else if(WatchStoneBlock.isOccupied(stone.getEntityWorld(), post, stone))
            waited++;
        else
            stone.settle(post);
    }
}
