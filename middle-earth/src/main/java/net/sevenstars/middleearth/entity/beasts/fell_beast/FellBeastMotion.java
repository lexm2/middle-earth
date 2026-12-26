package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;

// Client side: how much of each pose shows, and how far it leans, worked out from the way it moves
class FellBeastMotion {
    private static final int LONG_AGO = -1000;
    private static final float MAX_LEAN = 35.0F, MAX_DIVE_LEAN = 85.0F;
    // blocks a tick downwards: starts to fold its wings, and has them folded
    private static final float FOLD_SINK = 0.7F, FOLDED_SINK = 1.1F;
    private static final float MAX_BANK = 60.0F;
    static final int HOVER_SPEED = 2;
    // degrees of lean: starts to climb in earnest, and does nothing else
    private static final float CLIMB_LEAN = 8.0F, STEEP_LEAN = 20.0F;
    // degrees a tick its path bends when it pulls up or tips over as hard as it can
    private static final float MAX_PULL = 5.0F;
    // the server only sends its speed every few ticks
    private static final int PULL_TICKS = 3;
    // blocks over the ground where it holds its wings up to land, or they would go into it
    private static final double WINGS_UP_HEIGHT = 6.0;

    final Eased air = new Eased(), flare = new Eased(), flap = new Eased(), fold = new Eased(), slump = new Eased(), wingsUp = new Eased();
    // blocks walked, backwards ones taken off
    final Eased walked = new Eased();
    // degrees: bank right and climb are positive
    final Eased bank = new Eased(), wingtips = new Eased(), lean = new Eased();
    // -1 tipping over to 1 pulling up
    final Eased pull = new Eased();
    int tookOff = LONG_AGO, touchedDown = LONG_AGO;
    // the last one may still be fading out when the next begins
    Blow blow = new Blow(FellBeastAttack.BITE, LONG_AGO), blowBefore = this.blow;
    private boolean wasFlying;
    private double lastSink;
    private final float[] lastPaths = new float[PULL_TICKS];

    void attack(FellBeastAttack attack, int age) {
        this.blowBefore = this.blow;
        this.blow = new Blow(attack, age);
    }

    void tick(FellBeastEntity beast) {
        // falls with its wings out until it hits the ground
        boolean limp = beast.hasYielded() || beast.isDead();
        boolean flying = limp ? this.wasFlying && !beast.isOnGround() : beast.isFlying();
        this.trackChange(beast, flying, limp);

        double x = beast.getX() - beast.lastX, rise = beast.getY() - beast.lastY, z = beast.getZ() - beast.lastZ;
        double forward = MathHelper.hypot(x, z);
        float path = (float) MathHelper.atan2(rise, Math.max(forward, 0.2)) * MathHelper.DEGREES_PER_RADIAN;

        this.poseInAir(beast, flying);
        this.moveWings(beast, flying, limp, rise, MathHelper.clamp(path, -MAX_DIVE_LEAN, MAX_LEAN));
        this.slump.step(limp && !flying ? 1.0F : 0.0F, 0.08F);
        Vec3d facing = beast.getRotationVector(0.0F, beast.bodyYaw);
        this.walked.set(this.walked.value + (float) (x * facing.x + z * facing.z));
        this.turn(beast, flying, forward, path);
        this.playFlap(beast, flying);
    }

    private void trackChange(FellBeastEntity beast, boolean flying, boolean limp) {
        if (beast.age <= 1) {
            this.air.set(flying ? 1.0F : 0.0F);
            this.flare.set(beast.isFlaring() ? 1.0F : 0.0F);
            this.slump.set(limp ? 1.0F : 0.0F);
        } else if (flying != this.wasFlying) {
            if (flying) this.tookOff = beast.age;
            else if (!limp) this.touchedDown = beast.age;
        }
        this.wasFlying = flying;
    }

    private void poseInAir(FellBeastEntity beast, boolean flying) {
        if (flying) {
            this.air.step(1.0F, 0.07F);
            this.flare.step(beast.isFlaring() ? 1.0F : 0.0F, 0.05F);
            boolean low = beast.getY() - beast.getEntityWorld().getTopY(Heightmap.Type.MOTION_BLOCKING, beast.getBlockX(), beast.getBlockZ()) < WINGS_UP_HEIGHT;
            this.wingsUp.step(low ? 1.0F : 0.0F, beast.age <= 1 ? 1.0F : 0.12F);
        } else {
            this.air.step(0.0F, 0.12F);
            // held while touching down, so the hover hands over to the landed pose
            this.flare.set(this.air.value == 0.0F ? 0.0F : this.flare.value);
            this.wingsUp.set(this.wingsUp.value);
        }
    }

    private void moveWings(FellBeastEntity beast, boolean flying, boolean limp, double rise, float climb) {
        // spreads them again to slow its fall
        boolean braking = -rise < this.lastSink - 0.02;
        this.lastSink = -rise;
        if (limp) {
            this.flap.step(0.0F, 0.1F);
            this.fold.step(0.0F, 0.1F);
            this.lean.ease(0.0F, 0.12F);
        } else {
            // beats to climb, holds its wings out to sink, and in level flight does some of both
            float level = 0.5F + 0.8F * MathHelper.sin((beast.age + beast.getId() * 31) * 0.03F);
            if (beast.getControllingPassenger() instanceof PlayerEntity) this.flap.step(beast.isRiderBeating() ? 1.0F : 0.0F, 0.1F);
            else this.flap.step(MathHelper.clamp(level + climb * 0.1F, 0.0F, 1.0F), 0.05F);
            this.fold.step(flying && !braking ? MathHelper.clampedMap((float) -rise, FOLD_SINK, FOLDED_SINK, 0.0F, 1.0F) : 0.0F, 0.1F);
            this.lean.ease(flying ? climb * 0.7F : 0.0F, 0.12F);
        }
    }

    private void turn(FellBeastEntity beast, boolean flying, double forward, float path) {
        float turn = MathHelper.wrapDegrees(beast.bodyYaw - beast.lastBodyYaw);
        this.bank.ease(flying ? MathHelper.clamp(FellBeastMoveControl.rollFor(turn, (float) forward), -MAX_BANK, MAX_BANK) : 0.0F, 0.4F);
        this.wingtips.ease(this.bank.value, 0.1F);
        this.pull.ease(flying ? MathHelper.clamp((path - this.lastPaths[beast.age % PULL_TICKS]) / (PULL_TICKS * MAX_PULL), -1.0F, 1.0F) : 0.0F, 0.2F);
        this.lastPaths[beast.age % PULL_TICKS] = path;
    }

    private void playFlap(FellBeastEntity beast, boolean flying) {
        if (flying && !beast.isSilent() && this.isFlapSoundTick(beast.age)) {
            beast.getEntityWorld().playSoundClient(beast.getX(), beast.getY(), beast.getZ(),
                    SoundEvents.ENTITY_ENDER_DRAGON_FLAP, beast.getSoundCategory(), 2.0F, 0.7F, false);
        }
    }

    private boolean isFlapSoundTick(int age) {
        if (this.flare.value > 0.5F) return this.wingsUp.value <= 0.5F && reaches(FellBeastMarkers.HOVER_FLAPS, age, FellBeastMarkers.HOVER_LENGTH, HOVER_SPEED);
        int sinceTakeOff = age - this.tookOff;
        if (sinceTakeOff < FellBeastMarkers.TAKE_OFF_LENGTH) return reaches(FellBeastMarkers.TAKE_OFF_FLAPS, sinceTakeOff, FellBeastMarkers.TAKE_OFF_LENGTH, 1);
        if (this.flap.value <= 0.5F || this.fold.value > 0.5F) return false;
        return climbShare(this.lean.value) > 0.5F ? reaches(FellBeastMarkers.CLIMB_FLAPS, age, FellBeastMarkers.CLIMB_LENGTH, 1)
                : reaches(FellBeastMarkers.FLY_FLAPS, age, FellBeastMarkers.FLY_LENGTH, 1);
    }

    // at more than normal speed a clip can step over the exact tick
    private static boolean reaches(int[] flaps, int ticks, int length, int speed) {
        for (int flap : flaps) if (Math.floorMod(ticks * speed - flap, length) < speed) return true;
        return false;
    }

    // how much of its wingbeats are the heavy ones it climbs with
    static float climbShare(float lean) {
        return MathHelper.clampedMap(lean, CLIMB_LEAN, STEEP_LEAN, 0.0F, 1.0F);
    }

    record Blow(FellBeastAttack attack, int start) {
        float since(float age) {
            return age - this.start;
        }
    }

    static class Eased {
        private float last, value;

        float get(float tickProgress) {
            return MathHelper.lerp(tickProgress, this.last, this.value);
        }

        void set(float value) {
            this.last = this.value;
            this.value = value;
        }

        void step(float to, float step) {
            this.set(MathHelper.stepTowards(this.value, to, step));
        }

        void ease(float to, float share) {
            this.set(MathHelper.lerp(share, this.value, to));
        }
    }
}
