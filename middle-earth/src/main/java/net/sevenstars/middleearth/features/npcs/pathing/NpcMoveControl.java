package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

// Vanilla hops whenever the feet are in a block with a shape above them, which on a ladder is a climb up even when the way is down or aside; this one climbs by its own jump
public class NpcMoveControl extends MoveControl {
    // Half speed stepping off a ledge, or it carries on past the ladder it steps onto
    private static final double SLOW = 0.5;

    public NpcMoveControl(MobEntity entity) {
        super(entity);
    }

    @Override
    public void tick() {
        // Vanilla measures the rise against the node's whole-number y, which a layer on a block hides
        if(state == State.MOVE_TO && entity.isOnGround() && !entity.isClimbing() && NpcPathNodeMaker.floorY(entity.getEntityWorld(), BlockPos.ofFloored(targetX, targetY, targetZ), entity.getStepHeight()) - entity.getY() > entity.getStepHeight()
                && Math.pow(targetX - entity.getX(), 2) + Math.pow(targetZ - entity.getZ(), 2) < Math.max(1, entity.getWidth()))
            entity.getJumpControl().setActive();
        // On a ladder, or stepping down more than a step (a 9/16 bed is a step), the walk goes without the hop
        boolean climbing = entity.isClimbing();
        boolean dropping = targetY < entity.getY() - entity.getStepHeight();
        if(state != State.MOVE_TO || !(climbing || dropping)) {
            super.tick();
            return;
        }
        state = State.WAIT;
        // Up a ladder it climbs by jumping, and steers to the middle of the shaft meanwhile: off to one side its head catches on the floor beside the hole
        if(climbing && targetY > entity.getY())
            entity.getJumpControl().setActive();
        double dx = targetX - entity.getX();
        double dz = targetZ - entity.getZ();
        if(dx * dx + dz * dz < 2.5E-7) {
            entity.setForwardSpeed(0);
            return;
        }
        entity.setYaw(wrapDegrees(entity.getYaw(), (float) (MathHelper.atan2(dz, dx) * 180 / Math.PI) - 90, 90));
        entity.setMovementSpeed((float) (speed * (entity.isOnGround() && dropping && dx * dx + dz * dz < 1 ? SLOW : 1) * entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)));
    }
}
