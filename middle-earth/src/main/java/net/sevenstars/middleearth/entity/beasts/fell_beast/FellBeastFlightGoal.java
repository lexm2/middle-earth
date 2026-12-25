package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

import java.util.EnumSet;

// Takes off, circles, swoops at its target a few times and lands. Runs the whole time it is in the air, and as the
// top goal keeps the ground goals out
public class FellBeastFlightGoal extends Goal {
    private static final double CRUISE = 0.7, SWOOP = 0.95, TOUCHDOWN = 0.3;
    private static final double RADIUS = 26.0, HEIGHT = 16.0, FLARE_HEIGHT = 7.0;
    private static final int IDLE_CHANCE = 600, SWOOP_TIME = 400, LAND_TIME = 300;
    // on the ground before it may take off, and before it breaks off a ground fight to swoop again
    private static final int REST_TIME = 200, FIGHT_TIME = 500;
    private static final double GIVE_CHASE = 16.0;
    // it can't turn onto a target closer than this, so it flies out first
    private static final double RUN_UP_DISTANCE = 34.0;
    private static final float LINED_UP = 20.0F;

    private enum Phase { CLIMB, CIRCLE, RUN_UP, SWOOP, LAND }

    private final FellBeastEntity beast;
    private Phase phase = Phase.CLIMB;
    private Vec3d home = Vec3d.ZERO, spot = Vec3d.ZERO;
    private int timer, swoops, landedAt;
    private boolean clockwise;

    public FellBeastFlightGoal(FellBeastEntity beast) {
        this.beast = beast;
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK, Control.JUMP));
    }

    @Override
    public boolean canStart() {
        if (this.beast.isFlying()) return true;
        // a tame one only flies with a rider
        if (this.beast.isTame()) return false;
        int grounded = this.beast.age - this.landedAt;
        if (grounded < REST_TIME || !this.beast.isOnGround() || this.beast.isStriking() || !this.hasRoom()) return false;
        LivingEntity target = this.beast.getTarget();
        if (target == null) return this.beast.getRandom().nextInt(toGoalTicks(IDLE_CHANCE)) == 0;
        return grounded >= FIGHT_TIME || this.beast.distanceTo(target) > GIVE_CHASE || this.isCutOff();
    }

    private boolean isCutOff() {
        Path path = this.beast.getNavigation().getCurrentPath();
        // when not attacking the path is a leftover from wandering
        return this.beast.isAttacking() && path != null && !path.reachesTarget();
    }

    private boolean hasRoom() {
        World world = this.beast.getEntityWorld();
        return world.isSkyVisible(this.beast.getBlockPos().up(3))
                && world.isSpaceEmpty(this.beast, this.beast.getBoundingBox().expand(3.0, 0.0, 3.0).offset(0.0, 3.0, 0.0));
    }

    @Override
    public boolean shouldContinue() {
        return this.beast.isFlying();
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.beast.getNavigation().stop();
        this.home = this.beast.getEntityPos();
        this.clockwise = this.beast.getRandom().nextBoolean();
        this.swoops = 2 + this.beast.getRandom().nextInt(2);
        // its rider fell off
        if (this.beast.isTame()) this.startLanding(null);
        else this.enter(Phase.CLIMB, 100);
    }

    @Override
    public void stop() {
        if (this.beast.isFlying()) this.beast.touchDown();
        this.landedAt = this.beast.age;
    }

    private void enter(Phase phase, int time) {
        this.phase = phase;
        this.timer = time;
        this.beast.fly();
    }

    @Override
    public void tick() {
        // ticks once more after touching down
        if (!this.beast.isFlying()) return;
        this.timer--;
        LivingEntity target = this.beast.getTarget();
        switch (this.phase) {
            case CLIMB -> {
                this.flyTo(this.ahead(20.0), this.clearHeight(), CRUISE);
                if (this.timer <= 0 || this.beast.getY() - this.groundAt(this.beast.getEntityPos()) > HEIGHT * 0.7) this.circle();
            }
            case CIRCLE -> {
                Vec3d centre = target != null ? target.getEntityPos() : this.home;
                this.flyTo(this.aroundCircle(centre), this.clearHeight(), CRUISE);
                if (this.timer <= 0) {
                    if (target != null && this.swoops > 0) this.enter(Phase.RUN_UP, SWOOP_TIME);
                    else this.startLanding(target);
                }
            }
            case RUN_UP, SWOOP -> {
                if (target == null || !target.isAlive() || this.timer <= 0) this.circle();
                else if (this.phase == Phase.RUN_UP) this.runUp(target);
                else this.swoop(target);
            }
            case LAND -> this.land();
        }
    }

    private void circle() {
        this.enter(Phase.CIRCLE, (this.beast.getTarget() != null ? 60 : 300) + this.beast.getRandom().nextInt(100));
    }

    private void runUp(LivingEntity target) {
        Vec3d to = target.getEntityPos().subtract(this.beast.getEntityPos());
        this.flyTo(this.beast.getEntityPos().subtract(to.normalize().multiply(20.0)), this.clearHeight(), CRUISE);
        // not enter(), the swoop shares the timer
        if (to.horizontalLength() >= RUN_UP_DISTANCE) this.phase = Phase.SWOOP;
    }

    private void swoop(LivingEntity target) {
        double distance = target.getEntityPos().subtract(this.beast.getEntityPos()).horizontalLength();
        float off = Math.abs(MathHelper.subtractAngles(this.beast.getYaw(), this.beast.yawTo(target.getX(), target.getZ())));
        // stays up until it is lined up, then comes down in a straight run
        boolean diving = off < LINED_UP || distance < 10.0;
        this.flyTo(target.getEntityPos(), diving ? target.getY() + 0.5 : this.clearHeight(), diving ? SWOOP : CRUISE);
        if (this.beast.isInAttackRange(target)) {
            this.beast.startAttack(FellBeastAttack.FLY_BITE);
        } else if (off < 90.0F || distance > RUN_UP_DISTANCE * 0.7) {
            return;
        }
        // hit it, or flew past
        this.swoops--;
        this.circle();
    }

    private void startLanding(LivingEntity target) {
        // if it can't land it swoops again instead of circling for ever
        this.swoops = Math.max(this.swoops, 1);
        Vec3d spot = target != null ? target.getEntityPos() : this.ahead(30.0);
        BlockPos ground = BlockPos.ofFloored(spot.x, this.groundAt(spot) - 0.5, spot.z);
        World world = this.beast.getEntityWorld();
        if (!world.getBlockState(ground).isSolidBlock(world, ground)) {
            this.circle();
            return;
        }
        this.spot = new Vec3d(spot.x, ground.getY() + 1.0, spot.z);
        this.enter(Phase.LAND, LAND_TIME);
    }

    private void land() {
        if (this.beast.isOnGround()) {
            this.beast.touchDown();
            return;
        }
        if (this.timer <= 0 || this.beast.horizontalCollision || this.beast.isTouchingWater()) {
            this.circle();
            return;
        }
        double height = this.beast.getY() - this.groundAt(this.beast.getEntityPos());
        this.beast.setFlaring(height < FLARE_HEIGHT);
        double distance = this.spot.subtract(this.beast.getEntityPos()).horizontalLength();
        // slow enough near the ground to settle rather than skid; past the spot it goes straight on down
        double speed = MathHelper.clampedMap(height, 0.0, 10.0, TOUCHDOWN, CRUISE);
        if (distance > 8.0) this.flyTo(this.spot, this.spot.y + distance * 0.35, speed);
        else this.flyTo(this.ahead(8.0), this.beast.getY() - Math.max(2.5, height * 0.6), speed);
    }

    private void flyTo(Vec3d to, double height, double speed) {
        boolean blocked = this.beast.horizontalCollision || this.beast.isOnGround();
        this.beast.getMoveControl().moveTo(to.x, blocked ? this.beast.getY() + 10.0 : height, to.z, speed);
    }

    private Vec3d ahead(double distance) {
        return this.beast.getEntityPos().add(this.beast.getRotationVector(0.0F, this.beast.getYaw()).multiply(distance));
    }

    // a point further round the circle than the beast is now
    private Vec3d aroundCircle(Vec3d centre) {
        double angle = MathHelper.atan2(this.beast.getZ() - centre.z, this.beast.getX() - centre.x) + (this.clockwise ? 0.7 : -0.7);
        return centre.add(Math.cos(angle) * RADIUS, 0.0, Math.sin(angle) * RADIUS);
    }

    // over the highest ground on the way
    private double clearHeight() {
        double ground = this.groundAt(this.beast.getEntityPos());
        for (int distance = 2; distance <= 32; distance += 2) ground = Math.max(ground, this.groundAt(this.ahead(distance)));
        return ground + HEIGHT;
    }

    private double groundAt(Vec3d pos) {
        World world = this.beast.getEntityWorld();
        int x = MathHelper.floor(pos.x), z = MathHelper.floor(pos.z);
        if (!world.isChunkLoaded(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z))) return this.beast.getY() - HEIGHT;
        return world.getTopY(Heightmap.Type.MOTION_BLOCKING, x, z);
    }
}
