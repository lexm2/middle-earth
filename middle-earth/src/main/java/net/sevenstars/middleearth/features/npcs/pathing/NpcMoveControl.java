package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;

// Vanilla's hop climbs a ladder even when the way is down or aside, so this climbs by its own jump
public class NpcMoveControl extends MoveControl {
    // Half speed off a ledge, or it overshoots the ladder
    private static final double SLOW = 0.5;
    // Airborne, input counts 1/50 and vanilla zeroes speeds under 0.003: a slow walker would stay on a ladder top
    private static final float DRIFT = 0.2f;

    public NpcMoveControl(MobEntity entity) {
        super(entity);
    }

    @Override
    public void tick() {
        if(state == State.MOVE_TO) {
            aimAtRoomMiddle();
            jumpOntoRise();
            boolean climbing = entity.isClimbing();
            boolean dropping = targetY < entity.getY() - entity.getStepHeight();
            // No hop on a ladder or down more than a step (a 9/16 bed is a step)
            if(climbing || dropping) {
                walkWithoutHop(climbing, dropping);
                return;
            }
        }
        super.tick();
    }

    private BlockPos targetCell() {
        return BlockPos.ofFloored(targetX, targetY, targetZ);
    }

    private double squaredDistanceAcross() {
        double dx = targetX - entity.getX();
        double dz = targetZ - entity.getZ();
        return dx * dx + dz * dz;
    }

    // Safe to move the target, the navigation sets it again each tick
    private void aimAtRoomMiddle() {
        BlockPos cell = targetCell();
        VoxelShape shape = entity.getEntityWorld().getBlockState(cell).getCollisionShape(entity.getEntityWorld(), cell);
        if(!shape.isEmpty()) {
            targetX = roomMiddle(targetX, shape.getMin(Direction.Axis.X), shape.getMax(Direction.Axis.X));
            targetZ = roomMiddle(targetZ, shape.getMin(Direction.Axis.Z), shape.getMax(Direction.Axis.Z));
        }
    }

    // Middle of the room left beside a thin block, a 0.6 body fits with 0.0125 to spare
    private static double roomMiddle(double target, double min, double max) {
        double cell = Math.floor(target);
        if(min > 0.5)
            return cell + min / 2;
        return max < 0.5 ? cell + (max + 1) / 2 : target;
    }

    // Vanilla measures against the node's whole y, which a layer on a block hides
    private void jumpOntoRise() {
        if(entity.isOnGround() && !entity.isClimbing() && NpcPathNodeMaker.floorY(entity.getEntityWorld(), targetCell(), entity.getStepHeight()) - entity.getY() > entity.getStepHeight()
                && squaredDistanceAcross() < Math.max(1, entity.getWidth()))
            entity.getJumpControl().setActive();
    }

    // Without the hop and the vertical arrival test
    private void walkWithoutHop(boolean climbing, boolean dropping) {
        state = State.WAIT;
        // Steers to the shaft middle while climbing, or the head catches beside the hole
        if(climbing && targetY > entity.getY())
            entity.getJumpControl().setActive();
        double dx = targetX - entity.getX();
        double dz = targetZ - entity.getZ();
        double across = squaredDistanceAcross();
        if(across < 2.5E-7) {
            entity.setForwardSpeed(0);
            return;
        }
        entity.setYaw(wrapDegrees(entity.getYaw(), (float) (MathHelper.atan2(dz, dx) * 180 / Math.PI) - 90, 90));
        entity.setMovementSpeed((float) (speed * (entity.isOnGround() && dropping && across < 1 ? SLOW : 1) * entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)));
        if(!entity.isOnGround())
            entity.setForwardSpeed(Math.max(entity.forwardSpeed, DRIFT));
    }
}
