package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

// Client side: how much of each pose shows, and how far it leans, worked out from the way it moves
class FellBeastMotion {
    private static final float MAX_LEAN = 35.0F, MAX_DIVE_LEAN = 85.0F;
    // blocks a tick downwards: starts to fold its wings, and has them folded
    private static final float FOLD_SINK = 0.7F, FOLDED_SINK = 1.1F;
    private static final float MAX_BANK = 60.0F;
    static final int HOVER_SPEED = 2;
    // degrees of lean: starts to climb in earnest, and does nothing else
    private static final float CLIMB_LEAN = 8.0F, STEEP_LEAN = 20.0F;
    // degrees a tick its path bends when it pulls up or tips over as hard as it can
    private static final float MAX_PULL = 5.0F;

    final Eased air = new Eased(), flare = new Eased(), flap = new Eased(), fold = new Eased(), blast = new Eased(), slump = new Eased();
    // degrees: bank right and climb are positive
    final Eased bank = new Eased(), wingtips = new Eased(), lean = new Eased(), pull = new Eased();
    int tookOff = -1000, touchedDown = -1000, attacked = -1000;
    FellBeastAttack attack = FellBeastAttack.BITE;
    // where the rider sits, facing -z; it stays behind the standing beast's neck on the server
    Vec3d seat = new Vec3d(0.0, 3.25, -1.0);
    private boolean wasFlying;
    private double lastSink;
    private float lastPath;

    void attack(FellBeastAttack attack, int age) {
        this.attack = attack;
        this.attacked = age;
    }

    void tick(FellBeastEntity beast) {
        boolean flying = beast.isFlying();
        if (beast.age <= 1) {
            this.air.set(flying ? 1.0F : 0.0F);
        } else if (flying != this.wasFlying) {
            if (flying) this.tookOff = beast.age;
            else this.touchedDown = beast.age;
        }
        this.wasFlying = flying;

        double x = beast.getX() - beast.lastX, y = beast.getY() - beast.lastY, z = beast.getZ() - beast.lastZ;
        double forward = Math.sqrt(x * x + z * z);
        float path = (float) MathHelper.atan2(y, Math.max(forward, 0.2)) * MathHelper.DEGREES_PER_RADIAN;
        float climb = MathHelper.clamp(path, -MAX_DIVE_LEAN, MAX_LEAN);

        if (flying) {
            this.air.step(1.0F, 0.07F);
            this.flare.step(beast.isFlaring() ? 1.0F : 0.0F, 0.05F);
        } else {
            this.air.step(0.0F, 0.12F);
            // held while touching down, so the hover hands over to the landed pose
            this.flare.set(this.air.value == 0.0F ? 0.0F : this.flare.value);
        }
        // beats to climb, holds its wings out to sink, and in level flight does some of both
        float level = 0.5F + 0.8F * MathHelper.sin((beast.age + beast.getId() * 31) * 0.03F);
        boolean ridden = beast.getControllingPassenger() instanceof PlayerEntity;
        if (ridden) this.flap.step(beast.isRiderBeating() ? 1.0F : 0.0F, 0.1F);
        else this.flap.step(MathHelper.clamp(level + climb * 0.1F, 0.0F, 1.0F), 0.05F);

        // spreads them again to slow its fall
        boolean braking = -y < this.lastSink - 0.02;
        this.lastSink = -y;
        this.fold.step(flying && !braking ? MathHelper.clampedMap((float) -y, FOLD_SINK, FOLDED_SINK, 0.0F, 1.0F) : 0.0F, 0.1F);

        boolean blasting = this.attack == FellBeastAttack.WING_BLAST && beast.age - this.attacked < FellBeastAttack.WING_BLAST.done;
        this.blast.step(blasting ? 1.0F : 0.0F, 0.12F);
        this.slump.step(beast.hasYielded() ? 1.0F : 0.0F, 0.05F);

        float turn = MathHelper.wrapDegrees(beast.bodyYaw - beast.lastBodyYaw);
        this.bank.ease(flying ? MathHelper.clamp(FellBeastMoveControl.rollFor(turn, (float) forward), -MAX_BANK, MAX_BANK) : 0.0F, 0.4F);
        this.wingtips.ease(this.bank.value, 0.1F);
        this.lean.ease(flying ? climb * 0.7F : 0.0F, 0.12F);
        this.pull.ease(flying ? MathHelper.clamp((path - this.lastPath) / MAX_PULL, -1.0F, 1.0F) : 0.0F, 0.2F);
        this.lastPath = path;

        if (beast.hasPassengers()) this.seat = FellBeastRenderer.findSeat(beast);

        if ((flying || this.blast.value > 0.5F) && !beast.isSilent() && this.isFlapSoundTick(beast.age)) {
            beast.getEntityWorld().playSoundClient(beast.getX(), beast.getY(), beast.getZ(),
                    SoundEvents.ENTITY_ENDER_DRAGON_FLAP, beast.getSoundCategory(), 2.0F, 0.7F, false);
        }
    }

    private boolean isFlapSoundTick(int age) {
        if (Math.max(this.flare.value, this.blast.value) > 0.5F) return reaches(FellBeastMarkers.HOVER_FLAPS, age, FellBeastMarkers.HOVER_LENGTH, HOVER_SPEED);
        int sinceTakeOff = age - this.tookOff;
        if (sinceTakeOff < FellBeastMarkers.TAKE_OFF_LENGTH) return reaches(FellBeastMarkers.TAKE_OFF_FLAPS, sinceTakeOff, FellBeastMarkers.TAKE_OFF_LENGTH, 1);
        if (this.flap.value <= 0.5F) return false;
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
