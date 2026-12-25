package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

// In the air it always moves forward and turns at a limited rate, so it flies in wide arcs. The speed given to
// moveTo is then in blocks per tick
public class FellBeastMoveControl extends MoveControl {
    private static final float GROUND_TURN = 12.0F, RIDDEN_TURN = 8.0F;
    // it turns by rolling, this many degrees a tick if it lay on its side, and less when it is very fast
    private static final float ROLLED_TURN = 6.5F, FAST_TURN_SPEED = 1.2F, ROLL_RATE = 8.0F, ROLL_CHANGE = 2.0F;
    private static final float MAX_ROLL = 27.0F, RIDDEN_ROLL = 60.0F;
    private static final float MAX_CLIMB = 0.35F, MAX_DIVE = 0.55F, CLIMB_CHANGE = 0.03F, SPEED_CHANGE = 0.02F;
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
    private float roll, rollRate, forward, climb;
    private int beatTicks, climbTicks;
    private boolean settling;

    public FellBeastMoveControl(FellBeastEntity beast) {
        super(beast);
        this.beast = beast;
    }

    @Override
    public void tick() {
        if (!this.beast.isFlying()) {
            this.rest((float) this.beast.getVelocity().horizontalLength());
            super.tick();
        } else {
            float up = (float) (this.targetY - this.beast.getY());
            this.fly(this.beast.yawTo(this.targetX, this.targetZ), (float) this.speed, MathHelper.clamp(up * 0.08F, -MAX_DIVE, MAX_CLIMB));
        }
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
        float speed = Math.max((float) Math.hypot(this.forward, this.climb), MIN_SPEED);
        float path = (float) MathHelper.atan2(-this.climb, this.forward) * MathHelper.DEGREES_PER_RADIAN;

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
        return (float) Math.asin(MathHelper.clamp(-levelOff(room, speed) / speed, -0.5F, 1.0F)) * MathHelper.DEGREES_PER_RADIAN;
    }

    // down to where it skims the ground just ahead
    private double roomBelow() {
        Vec3d from = this.beast.ahead(6.0).add(0.0, 3.0, 0.0);
        HitResult ground = this.beast.getEntityWorld().raycast(new RaycastContext(from, from.add(0.0, -32.0, 0.0),
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.ANY, this.beast));
        return this.beast.getY() - ground.getPos().y - SKIM;
    }

    // the fastest it may sink and still pull out, with some to spare
    private static float levelOff(double room, float speed) {
        double pull = 0.6 * PATH_TURN * MathHelper.RADIANS_PER_DEGREE * speed;
        return (float) (room > 0.0 ? -Math.sqrt(2.0 * pull * room) : -0.2 * room);
    }

    private void rest(float forward) {
        this.roll = this.rollRate = 0.0F;
        this.climb = 0.0F;
        this.forward = forward;
    }

    private void fly(float towards, float speed, float climb) {
        this.forward = MathHelper.stepTowards(this.forward, speed, SPEED_CHANGE);
        this.climb = MathHelper.stepTowards(this.climb, climb, CLIMB_CHANGE);
        this.move(towards, MAX_ROLL);
    }

    private static float rolledTurn(float speed) {
        return ROLLED_TURN / Math.max(1.0F, speed / FAST_TURN_SPEED);
    }

    // how far it must roll to turn this many degrees a tick, to the right if positive
    static float rollFor(float turn, float speed) {
        return (float) Math.asin(MathHelper.clamp(turn / rolledTurn(speed), -1.0F, 1.0F)) * MathHelper.DEGREES_PER_RADIAN;
    }

    private void move(float towards, float maxRoll) {
        float off = MathHelper.subtractAngles(this.beast.getYaw(), towards);
        float wanted = MathHelper.clamp(rollFor(off * 0.15F, this.forward), -maxRoll, maxRoll);
        this.rollRate = MathHelper.stepTowards(this.rollRate, MathHelper.clamp((wanted - this.roll) * 0.4F, -ROLL_RATE, ROLL_RATE), ROLL_CHANGE);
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

    // vanilla lets a mob on foot turn 90 degrees a tick
    @Override
    protected float wrapDegrees(float from, float to, float max) {
        return super.wrapDegrees(from, to, Math.min(max, GROUND_TURN));
    }
}
