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
    private static final double CRUISE = 0.85, DIVE = 2.2, TOUCHDOWN = 0.3;
    private static final double RADIUS = 26.0, AWAY_RADIUS = 60.0, FLARE_HEIGHT = 7.0;
    // over its target, and over the ground when it has none
    private static final double DIVE_HEIGHT = 28.0, AWAY_HEIGHT = 34.0, IDLE_HEIGHT = 16.0;
    // over whatever ground is in the way
    private static final double CLEARANCE = 7.0;
    private static final int IDLE_CHANCE = 600, SWOOP_TIME = 300, LAND_TIME = 300, SNAG_TIME = 20;
    // on the ground before it may take off, and before it breaks off a ground fight to swoop again
    private static final int REST_TIME = 200, ANGRY_REST_TIME = 160;
    static final int FIGHT_TIME = 300;
    private static final double GIVE_CHASE = 20.0;
    // it can't turn onto a target closer than this, so it flies out first
    private static final double RUN_UP_DISTANCE = 40.0, RUN_UP_HEIGHT = 14.0, LONGEST_RUN_UP = 60.0;
    // room to turn round in
    private static final double EDGE = 32.0;
    private static final float LINED_UP = 15.0F;
    // ticks of its target's movement it aims ahead by, at most
    private static final double LEAD = 20.0;
    // its head hangs down this far below it when it bites
    private static final double DIVE_OVER = 3.0;

    private enum Phase { CLIMB, CIRCLE, RUN_UP, LINE_UP, DIVE, LAND }

    private final FellBeastEntity beast;
    private Phase phase = Phase.CLIMB;
    private Vec3d home = Vec3d.ZERO, spot = Vec3d.ZERO;
    private int timer, swoops, snagged;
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
        boolean footed = this.beast.isOnGround() || this.beast.isTouchingWater();
        return footed && !this.beast.strikes.isStriking() && this.wantsToFly() && this.hasRoom();
    }

    private boolean wantsToFly() {
        if (this.beast.fight.keepsAway()) return true;
        LivingEntity target = this.beast.getTarget();
        int grounded = this.beast.groundTicks;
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
        this.beast.fight.onLanded();
    }

    private void enter(Phase phase, int time) {
        this.phase = phase;
        this.timer = time;
        // checked first, as thorns on its last bite may have brought it down
        if (this.beast.isFlaring()) this.beast.setFlaring(false);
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
        // a tame one only comes down, wherever its foe is
        LivingEntity target = this.beast.isTame() ? null : this.beast.getTarget();
        // arrows don't save anybody from a dive that has begun
        if (this.beast.fight.mustLand() && this.phase != Phase.LAND && this.phase != Phase.DIVE && this.landingSpot(target) != null) this.startLanding(target);
        boolean away = this.beast.fight.keepsAway();
        if (away && this.phase != Phase.CLIMB && this.phase != Phase.CIRCLE) this.circle();
        switch (this.phase) {
            case CLIMB -> {
                double height = this.heightOver(target);
                this.flyTo(this.beast.ahead(20.0), height, CRUISE);
                if (this.timer <= 0 || this.beast.getY() > height - 5.0) this.circle();
            }
            case CIRCLE -> {
                this.flyTo(this.aroundCircle(target, away ? AWAY_RADIUS : RADIUS), this.heightOver(target), CRUISE);
                // the timer runs on while it keeps away, so it can come straight down on whoever steps out
                if (!away && this.timer <= 0) {
                    if (target != null && this.swoops > 0) this.enter(Phase.RUN_UP, SWOOP_TIME);
                    else this.startLanding(target);
                }
            }
            case RUN_UP, LINE_UP, DIVE -> {
                // with nobody to fly at, or no way to get at them, it goes round first and not straight out again
                if (target == null || !target.isAlive() || this.timer <= 0) {
                    this.swoops--;
                    this.circle();
                }
                else if (this.phase == Phase.RUN_UP) this.runUp(target);
                else if (this.phase == Phase.LINE_UP) this.lineUp(target);
                else this.dive(target);
            }
            case LAND -> this.land();
        }
    }

    private void circle() {
        this.enter(Phase.CIRCLE, this.beast.getTarget() != null ? 20 + this.beast.getRandom().nextInt(40) : 300 + this.beast.getRandom().nextInt(100));
    }

    private void runUp(LivingEntity target) {
        Vec3d to = target.getEntityPos().subtract(this.beast.getEntityPos());
        this.flyTo(this.beast.getEntityPos().subtract(to.normalize().multiply(20.0)), this.heightOver(target), CRUISE);
        // not enter(), the whole swoop shares the timer
        double distance = to.horizontalLength();
        if (this.isAtEdge() || distance >= LONGEST_RUN_UP || distance >= RUN_UP_DISTANCE && -to.y >= RUN_UP_HEIGHT) this.phase = Phase.LINE_UP;
    }

    private void lineUp(LivingEntity target) {
        this.flyTo(target.getEntityPos(), this.heightOver(target), CRUISE);
        double distance = target.getEntityPos().subtract(this.beast.getEntityPos()).horizontalLength();
        if (this.beast.angleTo(target) < LINED_UP && this.beast.canSee(target)) this.phase = Phase.DIVE;
        // still behind a ridge
        else if (distance < 10.0) this.endSwoop();
    }

    private void dive(LivingEntity target) {
        Vec3d to = target.getEntityPos().subtract(this.beast.getEntityPos());
        double ticks = Math.min(to.length() / DIVE, LEAD);
        Vec3d spot = target.getEntityPos().add(target.getMovement().getHorizontal().multiply(ticks));
        this.beast.wings.diveAt(spot.add(0.0, DIVE_OVER, 0.0), DIVE);
        boolean hit = this.beast.strikes.canSnatch(target);
        if (hit) this.beast.strikes.snatch(getServerWorld(this.beast), target);
        boolean passed = this.beast.angleTo(target) >= 90.0F && to.horizontalLength() <= RUN_UP_DISTANCE * 0.7;
        if (hit || passed || this.beast.horizontalCollision) this.endSwoop();
    }

    // straight out again for the next one, as long as it has any left
    private void endSwoop() {
        if (--this.swoops > 0) this.enter(Phase.RUN_UP, SWOOP_TIME);
        else this.circle();
    }

    private void startLanding(LivingEntity target) {
        // if it can't land it swoops again instead of circling for ever
        this.swoops = Math.max(this.swoops, 1);
        this.spot = this.landingSpot(target);
        if (this.spot == null) this.circle();
        else this.enter(Phase.LAND, LAND_TIME);
    }

    // null over water and the like
    private Vec3d landingSpot(LivingEntity target) {
        Vec3d spot = target != null ? target.getEntityPos() : this.beast.ahead(30.0);
        BlockPos ground = BlockPos.ofFloored(spot.x, this.groundAt(spot) - 0.5, spot.z);
        World world = this.beast.getEntityWorld();
        return world.getBlockState(ground).isSolidBlock(world, ground) ? new Vec3d(spot.x, ground.getY() + 1.0, spot.z) : null;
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
        else this.flyTo(this.beast.ahead(8.0), this.beast.getY() - Math.max(2.5, height * 0.6), speed);
    }

    private void flyTo(Vec3d to, double height, double speed) {
        if (this.isAtEdge()) to = this.beast.getTarget() != null ? this.beast.getTarget().getEntityPos() : this.home;
        boolean blocked = this.beast.horizontalCollision || this.beast.isOnGround();
        this.beast.getMoveControl().moveTo(to.x, blocked ? this.beast.getY() + 10.0 : height, to.z, speed);
    }

    // it would freeze where the world doesn't tick, and never come back
    private boolean isAtEdge() {
        return !getServerWorld(this.beast).shouldTickEntityAt(BlockPos.ofFloored(this.beast.ahead(EDGE)));
    }

    // a point further round the circle than the beast is now
    private Vec3d aroundCircle(LivingEntity target, double radius) {
        Vec3d centre = target != null ? target.getEntityPos() : this.home;
        double angle = MathHelper.atan2(this.beast.getZ() - centre.z, this.beast.getX() - centre.x) + (this.clockwise ? 0.7 : -0.7);
        return centre.add(Math.cos(angle) * radius, 0.0, Math.sin(angle) * radius);
    }

    private double heightOver(LivingEntity target) {
        double ground = this.groundAt(this.beast.getEntityPos());
        for (int distance = 2; distance <= 32; distance += 2) ground = Math.max(ground, this.groundAt(this.beast.ahead(distance)));
        double above = this.beast.fight.keepsAway() ? AWAY_HEIGHT : target == null ? IDLE_HEIGHT : DIVE_HEIGHT;
        return target == null ? ground + above : Math.max(target.getY() + above, ground + CLEARANCE);
    }

    private double groundAt(Vec3d pos) {
        World world = this.beast.getEntityWorld();
        int x = MathHelper.floor(pos.x), z = MathHelper.floor(pos.z);
        if (!world.isChunkLoaded(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z))) return this.beast.getY() - IDLE_HEIGHT;
        return world.getTopY(Heightmap.Type.MOTION_BLOCKING, x, z);
    }
}
