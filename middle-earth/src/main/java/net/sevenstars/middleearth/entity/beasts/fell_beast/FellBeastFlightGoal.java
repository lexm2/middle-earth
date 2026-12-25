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
    private static final double CRUISE = 0.85, SWOOP = 1.25, TOUCHDOWN = 0.3;
    private static final double RADIUS = 26.0, HEIGHT = 16.0, AWAY_RADIUS = 60.0, AWAY_EXTRA_HEIGHT = 18.0, FLARE_HEIGHT = 7.0;
    private static final int IDLE_CHANCE = 600, SWOOP_TIME = 240, LAND_TIME = 300, SNAG_TIME = 20;
    // on the ground before it may take off, and before it breaks off a ground fight to swoop again
    private static final int REST_TIME = 200, ANGRY_REST_TIME = 160, FIGHT_TIME = 300;
    private static final double GIVE_CHASE = 20.0;
    // it can't turn onto a target closer than this, so it flies out first
    private static final double RUN_UP_DISTANCE = 40.0;
    private static final float LINED_UP = 20.0F;

    private enum Phase { CLIMB, CIRCLE, KEEP_AWAY, RUN_UP, SWOOP, LAND }

    private final FellBeastEntity beast;
    private Phase phase = Phase.CLIMB;
    private Vec3d home = Vec3d.ZERO, spot = Vec3d.ZERO;
    private int timer, swoops, landedAt, snagged;
    private boolean clockwise;

    public FellBeastFlightGoal(FellBeastEntity beast) {
        this.beast = beast;
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK, Control.JUMP));
    }

    @Override
    public boolean canStart() {
        if (this.beast.isFlying()) return true;
        // a tame one only flies with a rider
        if (this.beast.isTame() || this.beast.fight.isHeldDown()) return false;
        return this.beast.isOnGround() && !this.beast.isStriking() && this.wantsToFly() && this.hasRoom();
    }

    private boolean wantsToFly() {
        if (this.beast.fight.keepsAway()) return true;
        LivingEntity target = this.beast.getTarget();
        int grounded = this.beast.age - this.landedAt;
        if (grounded < (target == null ? REST_TIME : ANGRY_REST_TIME)) return false;
        if (target == null) return this.beast.getRandom().nextInt(toGoalTicks(IDLE_CHANCE)) == 0;
        return grounded >= FIGHT_TIME || this.beast.fight.wantsAir() || this.beast.distanceTo(target) > GIVE_CHASE || this.isCutOff();
    }

    private boolean isCutOff() {
        Path path = this.beast.getNavigation().getCurrentPath();
        // when not attacking the path is a leftover from wandering
        return this.beast.isAttacking() && path != null && !path.reachesTarget();
    }

    private boolean hasRoom() {
        World world = this.beast.getEntityWorld();
        // straight up will do to get out of a gully
        if (this.beast.fight.isWedged()) return world.isSpaceEmpty(this.beast, this.beast.getBoundingBox().stretch(0.0, 6.0, 0.0));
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
        this.beast.fly();
        this.home = this.beast.getEntityPos();
        this.clockwise = this.beast.getRandom().nextBoolean();
        this.swoops = 3 + this.beast.getRandom().nextInt(2);
        // its rider fell off
        if (this.beast.isTame()) this.startLanding(null);
        else this.enter(Phase.CLIMB, this.beast.getTarget() != null ? 40 : 100);
        this.snagged = 0;
    }

    @Override
    public void stop() {
        if (this.beast.isFlying()) this.beast.touchDown();
        this.landedAt = this.beast.age;
        this.beast.fight.onLanded();
    }

    private void enter(Phase phase, int time) {
        this.phase = phase;
        this.timer = time;
    }

    @Override
    public void tick() {
        // ticks once more after touching down
        if (!this.beast.isFlying()) return;
        this.timer--;
        // caught under an overhang, so it drops down and walks out
        this.snagged = this.beast.isHanging() ? this.snagged + 1 : 0;
        if (this.snagged > SNAG_TIME) {
            this.beast.touchDown();
            return;
        }
        LivingEntity target = this.beast.getTarget();
        if (this.beast.fight.mustLand() && this.phase != Phase.LAND) this.startLanding(target);
        if (this.beast.fight.keepsAway() && this.phase != Phase.CLIMB && this.phase != Phase.KEEP_AWAY) {
            // it may have been about to touch down
            this.beast.fly();
            // on a slope this comes and goes, and must not put off the next swoop each time
            if (this.phase != Phase.CIRCLE) this.circle();
            this.phase = Phase.KEEP_AWAY;
        }
        switch (this.phase) {
            case CLIMB -> {
                this.flyTo(this.beast.ahead(20.0), this.clearHeight(), CRUISE);
                if (this.timer <= 0 || this.beast.getY() - this.groundAt(this.beast.getEntityPos()) > HEIGHT * 0.7) this.circle();
            }
            case CIRCLE -> {
                this.flyTo(this.aroundCircle(target, RADIUS), this.clearHeight(), CRUISE);
                if (this.timer <= 0) {
                    if (target != null && this.swoops > 0) this.enter(Phase.RUN_UP, SWOOP_TIME);
                    else this.startLanding(target);
                }
            }
            case KEEP_AWAY -> {
                this.flyTo(this.aroundCircle(target, AWAY_RADIUS), this.clearHeight() + AWAY_EXTRA_HEIGHT, CRUISE);
                // not circle(), the time it kept away counts, so it can come straight down on whoever steps out
                if (!this.beast.fight.keepsAway()) this.phase = Phase.CIRCLE;
            }
            case RUN_UP, SWOOP -> {
                if (target == null || !target.isAlive() || this.timer <= 0) {
                    this.swoops--;
                    this.circle();
                }
                else if (this.phase == Phase.RUN_UP) this.runUp(target);
                else this.swoop(target);
            }
            case LAND -> this.land();
        }
    }

    private void circle() {
        this.enter(Phase.CIRCLE, this.beast.getTarget() != null ? 20 + this.beast.getRandom().nextInt(40) : 300 + this.beast.getRandom().nextInt(100));
    }

    private void runUp(LivingEntity target) {
        Vec3d to = target.getEntityPos().subtract(this.beast.getEntityPos());
        this.flyTo(this.beast.getEntityPos().subtract(to.normalize().multiply(20.0)), this.clearHeight(), CRUISE);
        // not enter(), the swoop shares the timer
        if (to.horizontalLength() >= RUN_UP_DISTANCE) this.phase = Phase.SWOOP;
    }

    private void swoop(LivingEntity target) {
        double distance = target.getEntityPos().subtract(this.beast.getEntityPos()).horizontalLength();
        float off = this.beast.angleTo(target);
        // stays up until it is lined up, then comes down in a straight run
        boolean diving = off < LINED_UP || distance < 10.0;
        this.flyTo(target.getEntityPos(), diving ? target.getY() + 0.5 : this.clearHeight(), diving ? SWOOP : CRUISE);
        boolean hit = this.beast.isInAttackRange(target);
        boolean passed = off >= 90.0F && distance <= RUN_UP_DISTANCE * 0.7;
        if (hit) this.beast.startAttack(FellBeastAttack.FLY_BITE);
        if (hit || passed) {
            this.swoops--;
            this.circle();
        }
    }

    private void startLanding(LivingEntity target) {
        // if it can't land it swoops again instead of circling for ever
        this.swoops = Math.max(this.swoops, 1);
        Vec3d spot = target != null ? target.getEntityPos() : this.beast.ahead(30.0);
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
            this.beast.fly();
            this.circle();
            return;
        }
        double height = this.beast.getY() - this.groundAt(this.beast.getEntityPos());
        this.beast.setFlaring(height < FLARE_HEIGHT);
        double distance = this.spot.subtract(this.beast.getEntityPos()).horizontalLength();
        // slow enough near the ground to settle rather than skid; past the spot it goes straight on down
        double speed = MathHelper.clampedMap(height, 0.0, 10.0, TOUCHDOWN, CRUISE);
        if (distance > 8.0) this.flyTo(this.spot, this.spot.y + distance * 0.35, speed);
        else this.flyTo(this.beast.ahead(8.0), this.beast.getY() - Math.max(2.5, height * 0.6), speed);
    }

    private void flyTo(Vec3d to, double height, double speed) {
        boolean blocked = this.beast.horizontalCollision || this.beast.isOnGround();
        this.beast.getMoveControl().moveTo(to.x, blocked ? this.beast.getY() + 10.0 : height, to.z, speed);
    }

    // a point further round the circle than the beast is now
    private Vec3d aroundCircle(LivingEntity target, double radius) {
        Vec3d centre = target != null ? target.getEntityPos() : this.home;
        double angle = MathHelper.atan2(this.beast.getZ() - centre.z, this.beast.getX() - centre.x) + (this.clockwise ? 0.7 : -0.7);
        return centre.add(Math.cos(angle) * radius, 0.0, Math.sin(angle) * radius);
    }

    // over the highest ground on the way
    private double clearHeight() {
        double ground = this.groundAt(this.beast.getEntityPos());
        for (int distance = 2; distance <= 32; distance += 2) ground = Math.max(ground, this.groundAt(this.beast.ahead(distance)));
        return ground + HEIGHT;
    }

    private double groundAt(Vec3d pos) {
        World world = this.beast.getEntityWorld();
        int x = MathHelper.floor(pos.x), z = MathHelper.floor(pos.z);
        if (!world.isChunkLoaded(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z))) return this.beast.getY() - HEIGHT;
        return world.getTopY(Heightmap.Type.MOTION_BLOCKING, x, z);
    }
}
