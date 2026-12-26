package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

// In the air it always moves forward and turns at a limited rate, so it flies in wide arcs. The speed given to
// moveTo is then in blocks per tick
public class FellBeastMoveControl extends MoveControl {
    private static final float GROUND_TURN = 12.0F, GROUND_TURN_CHANGE = 4.0F;
    private static final double LOOK_AHEAD = 2.5;
    // it turns by rolling, this many degrees a tick if it lay on its side, and less when it is very fast
    private static final float ROLLED_TURN = 6.5F, FAST_TURN_SPEED = 1.2F, ROLL_RATE = 8.0F, ROLL_CHANGE = 2.0F;
    private static final float MAX_ROLL = 35.0F;
    private static final float MAX_CLIMB = 0.35F, MAX_SINK = 0.8F, CLIMB_CHANGE = 0.06F, SPEED_CHANGE = 0.025F;
    // what it has over this speed after a dive carries it back up
    private static final float ZOOM_SPEED = 0.9F, ZOOM_CLIMB = 0.8F, ZOOM_SLOWING = 0.045F;
    // diving at its prey, in degrees, blocks and degrees a tick; it levels out this far short, to go through and not into the ground
    private static final float DIVE_PITCH = 60.0F, DIVE_TURN = 6.0F, DIVE_PULL = 8.0F, DIVE_PUSH = 0.07F, DIVE_ROLL = 45.0F;
    private static final double LEVEL_OUT = 6.0;
    private static final float RIDDEN_TURN = 8.0F, RIDDEN_ROLL = 60.0F;
    // with a rider it glides on its momentum, in blocks and degrees a tick
    private static final float GRAVITY = 0.05F, DRAG = 0.005F, SLOWING = 0.001F, ROLL_SLOWING = 0.003F;
    private static final float WINGBEAT = 0.03F, WINGBEAT_SPEED = 1.2F, PATH_TURN = 4.0F;
    // jump held climbs as hard as it can, wherever the rider looks
    private static final float CLIMB_PITCH = -55.0F, CLIMB_WINGBEAT = 0.08F, CLIMB_TURN = 8.0F, CLIMB_STALL = 0.35F;
    // slower than this the nose drops, whatever the rider wants
    private static final float STALL_SPEED = 0.55F, STALL_PITCH = 75.0F, MIN_SPEED = 0.1F;
    private static final float TAKE_OFF_SPEED = 0.9F, TAKE_OFF_PITCH = -40.0F, TAKE_OFF_PUSH = 0.09F;
    // back held, to settle down
    private static final float SETTLE = 0.2F, SINK = 0.25F, BRAKING = 0.04F, SINK_CHANGE = 0.07F;
    // it levels off this high over the ground, unless it is diving steeply with room below, or sinking this fast
    private static final float SKIM = 1.0F, STEEP_PITCH = 35.0F, STEEP_ROOM = 15.0F, STEEP_SINK = 1.2F;
    static final float LANDING_SPEED = 0.65F;
    // a tap of a key keeps the wings going this long
    private static final int BEAT_TIME = 10;

    private final FellBeastEntity beast;
    private float roll, rollRate, forward, climb, groundTurn;
    private int beatTicks, climbTicks;
    private boolean settling, diving;

    public FellBeastMoveControl(FellBeastEntity beast) {
        super(beast);
        this.beast = beast;
    }

    @Override
    public void tick() {
        if (!this.beast.isFlying()) {
            this.rest((float) this.beast.getVelocity().horizontalLength());
            if (this.state == State.MOVE_TO) this.lookAhead();
            else this.groundTurn = 0.0F;
            super.tick();
        } else {
            if (this.diving) this.dive();
            else this.fly();
        }
    }

    @Override
    public void moveTo(double x, double y, double z, double speed) {
        super.moveTo(x, y, z, speed);
        this.diving = false;
    }

    void diveAt(Vec3d spot, double speed) {
        this.moveTo(spot.x, spot.y, spot.z, speed);
        this.diving = true;
    }

    private void fly() {
        float zoom = Math.max(MAX_CLIMB, (this.forward - ZOOM_SPEED) * ZOOM_CLIMB);
        float climb = MathHelper.clamp((float) (this.targetY - this.beast.getY()) * 0.08F, -MAX_SINK, zoom);
        boolean zooming = climb > MAX_CLIMB;
        this.forward = MathHelper.stepTowards(this.forward, (float) this.speed, zooming ? ZOOM_SLOWING : SPEED_CHANGE);
        float pathSpeed = this.pathSpeed();
        // pulls out of a dive as hard as it went in, or its head would go into the ground
        boolean pullingOut = this.climb < 0.0F && pathSpeed > FAST_TURN_SPEED;
        this.climb = MathHelper.stepTowards(this.climb, climb, pullingOut ? pathSpeed * DIVE_PULL * MathHelper.RADIANS_PER_DEGREE : CLIMB_CHANGE);
        this.move(this.beast.yawTo(this.targetX, this.targetZ), MAX_ROLL);
    }

    // straight at the spot, faster and faster
    private void dive() {
        double drop = this.beast.getY() - this.targetY;
        double far = Math.max(MathHelper.hypot(this.targetX - this.beast.getX(), this.targetZ - this.beast.getZ()) - LEVEL_OUT, 0.5);
        float speed = Math.min(this.pathSpeed() + DIVE_PUSH, (float) this.speed);
        float aim = MathHelper.clamp((float) MathHelper.atan2(drop, far) * MathHelper.DEGREES_PER_RADIAN, -DIVE_PITCH, DIVE_PITCH);
        float down = speed * MathHelper.sin(MathHelper.stepTowards(this.pathPitch(), aim, DIVE_TURN) * MathHelper.RADIANS_PER_DEGREE);
        // no faster up than it flies, however far above it the spot is
        this.climb = MathHelper.clamp(levelOff(drop, speed, DIVE_PULL), -down, speed);
        this.forward = MathHelper.sqrt(speed * speed - this.climb * this.climb);
        this.move(this.beast.yawTo(this.targetX, this.targetZ), DIVE_ROLL);
    }

    // a new path starts under its own feet, and turning to a spot that close makes it jerk about
    private void lookAhead() {
        Path path = this.beast.getNavigation().getCurrentPath();
        if (path == null || path.isFinished()) return;
        int last = Math.min(path.getCurrentNodeIndex() + 4, path.getLength() - 1);
        for (int i = path.getCurrentNodeIndex(); i <= last; i++) {
            Vec3d node = path.getNodePosition(this.beast, i);
            // no cutting corners up or down a slope
            if (Math.abs(node.y - this.beast.getY()) > 1.0) return;
            this.targetX = node.x;
            this.targetZ = node.z;
            if (node.subtract(this.beast.getEntityPos()).horizontalLength() > LOOK_AHEAD) return;
        }
    }

    // vanilla lets a mob on foot turn 90 degrees a tick
    @Override
    protected float wrapDegrees(float from, float to, float max) {
        // eases in and out, as every new path may point it another way
        this.groundTurn = easeRate(this.groundTurn, MathHelper.subtractAngles(from, to), GROUND_TURN, GROUND_TURN_CHANGE);
        return from + this.groundTurn;
    }

    // for when the rider falls off, as only their client knew its speed
    void loseRider() {
        this.rest(STALL_SPEED);
    }

    // for when a rider gets on in the air, as only the server knew its speed
    void takeOver(Vec3d move) {
        this.rest((float) move.horizontalLength());
        this.climb = (float) move.y;
        this.beatTicks = this.climbTicks = 0;
    }

    // once a tick on the server and on the rider's client; ahead is negative with the back key
    void readKeys(boolean jump, float ahead) {
        this.climbTicks = jump ? BEAT_TIME : this.climbTicks - 1;
        this.beatTicks = jump || ahead > 0.0F ? BEAT_TIME : this.beatTicks - 1;
        this.settling = ahead < 0.0F && !jump && !this.beast.isTakingOff();
    }

    boolean isBeating() {
        return this.beatTicks > 0;
    }

    boolean isSettling() {
        return this.settling;
    }

    // runs on the rider's client
    void ride(PlayerEntity rider) {
        this.readKeys(rider.isJumping(), rider.forwardSpeed);
        if (!this.beast.isFlying()) {
            this.rest((float) this.beast.getVelocity().horizontalLength());
            this.face(MathHelper.stepUnwrappedAngleTowards(this.beast.getYaw(), rider.getYaw(), RIDDEN_TURN));
            return;
        }
        if (this.settling) {
            this.forward = MathHelper.stepTowards(this.forward, SETTLE, BRAKING);
            this.climb = MathHelper.stepTowards(this.climb, -SINK, SINK_CHANGE);
        } else {
            this.glide(rider);
        }
        this.move(rider.getYaw(), RIDDEN_ROLL);
    }

    // it goes where the rider looks, or up with the jump key; diving gains speed, and climbing and the air cost it
    private void glide(PlayerEntity rider) {
        float speed = Math.max(this.pathSpeed(), MIN_SPEED);
        float path = this.pathPitch();

        boolean climbing = this.climbTicks > 0;
        float aim = climbing ? CLIMB_PITCH : rider.getPitch();
        float wanted = MathHelper.lerp(MathHelper.clamp(1.0F - speed / (climbing ? CLIMB_STALL : STALL_SPEED), 0.0F, 1.0F), aim, STALL_PITCH);
        if (this.beast.isTakingOff()) {
            wanted = climbing ? CLIMB_PITCH : TAKE_OFF_PITCH;
            speed = Math.max(speed, Math.min(speed + TAKE_OFF_PUSH, TAKE_OFF_SPEED));
        } else if (this.isBeating() && speed < WINGBEAT_SPEED) {
            speed += climbing ? CLIMB_WINGBEAT : WINGBEAT;
        }
        float bend = Math.min((wanted - path) * 0.25F, this.lowestPath(aim, speed) - path);
        path += MathHelper.clamp(bend, climbing ? -CLIMB_TURN : -PATH_TURN, PATH_TURN);

        float down = MathHelper.sin(path * MathHelper.RADIANS_PER_DEGREE);
        float side = MathHelper.sin(this.roll * MathHelper.RADIANS_PER_DEGREE);
        speed = Math.max(speed + GRAVITY * down - SLOWING - ROLL_SLOWING * side * side - DRAG * speed * speed, MIN_SPEED);
        this.forward = speed * MathHelper.cos(path * MathHelper.RADIANS_PER_DEGREE);
        this.climb = -speed * down;
    }

    // how far down it may point, in degrees, to level off over the ground
    private float lowestPath(float aim, float speed) {
        double room = this.roomBelow();
        boolean steep = aim > STEEP_PITCH && (room > STEEP_ROOM || this.climb < -STEEP_SINK);
        // once it is slow it comes down to land
        if (steep || speed <= LANDING_SPEED) return 90.0F;
        return (float) Math.asin(MathHelper.clamp(-levelOff(room, speed, PATH_TURN) / speed, -0.5F, 1.0F)) * MathHelper.DEGREES_PER_RADIAN;
    }

    // down to where it skims the ground just ahead
    private double roomBelow() {
        Vec3d from = this.beast.ahead(6.0).add(0.0, 3.0, 0.0);
        HitResult ground = this.beast.getEntityWorld().raycast(new RaycastContext(from, from.add(0.0, -32.0, 0.0),
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.ANY, this.beast));
        return this.beast.getY() - ground.getPos().y - SKIM;
    }

    // the fastest it may sink and still pull out, with some to spare
    private static float levelOff(double room, float speed, float turn) {
        double pull = 0.6 * turn * MathHelper.RADIANS_PER_DEGREE * speed;
        return (float) (room > 0.0 ? -Math.sqrt(2.0 * pull * room) : -0.2 * room);
    }

    void rest(float forward) {
        this.roll = this.rollRate = 0.0F;
        this.climb = 0.0F;
        this.forward = forward;
        this.diving = false;
    }

    private float pathSpeed() {
        return MathHelper.hypot(this.forward, this.climb);
    }

    // degrees, down is positive
    private float pathPitch() {
        return (float) MathHelper.atan2(-this.climb, this.forward) * MathHelper.DEGREES_PER_RADIAN;
    }

    private static float rolledTurn(float speed) {
        return ROLLED_TURN / Math.max(1.0F, speed / FAST_TURN_SPEED);
    }

    // how far it must roll to turn this many degrees a tick, to the right if positive
    static float rollFor(float turn, float speed) {
        return (float) Math.asin(MathHelper.clamp(turn / rolledTurn(speed), -1.0F, 1.0F)) * MathHelper.DEGREES_PER_RADIAN;
    }

    // turns faster the further off it is, and picks up and loses that speed gradually
    private static float easeRate(float rate, float off, float max, float change) {
        return MathHelper.stepTowards(rate, MathHelper.clamp(off * 0.4F, -max, max), change);
    }

    private void move(float towards, float maxRoll) {
        float off = MathHelper.subtractAngles(this.beast.getYaw(), towards);
        float wanted = MathHelper.clamp(rollFor(off * 0.15F, this.forward), -maxRoll, maxRoll);
        this.rollRate = easeRate(this.rollRate, wanted - this.roll, ROLL_RATE, ROLL_CHANGE);
        this.roll += this.rollRate;

        float yaw = this.beast.getYaw() + rolledTurn(this.forward) * MathHelper.sin(this.roll * MathHelper.RADIANS_PER_DEGREE);
        this.face(yaw);
        this.beast.setVelocity(this.beast.getRotationVector(0.0F, yaw).multiply(this.forward).add(0.0, this.climb, 0.0));
    }

    private void face(float yaw) {
        this.beast.setYaw(yaw);
        this.beast.setBodyYaw(yaw);
        this.beast.setHeadYaw(yaw);
    }
}
