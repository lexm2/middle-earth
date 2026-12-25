package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.function.Function;

// Client side: how much of each pose shows, and how far it leans, worked out from the way it moves
class FellBeastMotion {
    private static final float MAX_LEAN = 35.0F, MAX_DIVE_LEAN = 85.0F;
    // blocks a tick downwards: starts to fold its wings, and has them folded
    private static final float FOLD_SINK = 0.7F, FOLDED_SINK = 1.1F;
    private static final float MAX_BANK = 60.0F;
    static final int TAKE_OFF_TICKS = 40, HOVER_SPEED = 2;
    // about when the wings sweep down hard, in ticks of each clip; the hover clip holds two beats
    private static final int TAKE_OFF_BEAT = 30, FLY_BEAT = 11, FLY_PERIOD = 40, HOVER_BEAT = 5, HOVER_PERIOD = 35;

    final Eased air = new Eased(), flare = new Eased(), flap = new Eased(), fold = new Eased();
    // degrees: bank right and climb are positive
    final Eased bank = new Eased(), wingtips = new Eased(), lean = new Eased();
    int tookOff = -1000, touchedDown = -1000, attacked = -1000;
    FellBeastAttack attack = FellBeastAttack.BITE;
    // where the rider sits, facing -z; the renderer hands over the way to find it, as it has the model
    Function<FellBeastEntity, Vec3d> seatFinder;
    Vec3d seat;
    private boolean wasFlying;
    private double lastSink;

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
        float climb = (float) MathHelper.clamp(MathHelper.atan2(y, Math.max(forward, 0.2)) * MathHelper.DEGREES_PER_RADIAN, -MAX_DIVE_LEAN, MAX_LEAN);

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
        if (ridden) this.flap.step(beast.isBeating() ? 1.0F : 0.0F, 0.1F);
        else this.flap.step(MathHelper.clamp(level + climb * 0.1F, 0.0F, 1.0F), 0.05F);

        // spreads them again to slow its fall
        boolean braking = -y < this.lastSink - 0.02;
        this.lastSink = -y;
        this.fold.step(flying && !braking ? MathHelper.clampedMap((float) -y, FOLD_SINK, FOLDED_SINK, 0.0F, 1.0F) : 0.0F, 0.1F);

        float turn = MathHelper.wrapDegrees(beast.bodyYaw - beast.lastBodyYaw);
        this.bank.ease(flying ? MathHelper.clamp(FellBeastMoveControl.rollFor(turn, (float) forward), -MAX_BANK, MAX_BANK) : 0.0F, 0.4F);
        this.wingtips.ease(this.bank.value, 0.1F);
        this.lean.ease(flying ? climb * 0.7F : 0.0F, 0.12F);

        if (this.seatFinder != null && beast.hasPassengers()) this.seat = this.seatFinder.apply(beast);

        if (flying && !beast.isSilent() && this.isBeating(beast.age)) {
            beast.getEntityWorld().playSoundClient(beast.getX(), beast.getY(), beast.getZ(),
                    SoundEvents.ENTITY_ENDER_DRAGON_FLAP, beast.getSoundCategory(), 2.0F, 0.7F, false);
        }
    }

    private boolean isBeating(int age) {
        // the hover clip plays at double speed, so it can step over the exact tick
        if (this.flare.value > 0.5F) return Math.floorMod(age * HOVER_SPEED - HOVER_BEAT, HOVER_PERIOD) < HOVER_SPEED;
        int sinceTakeOff = age - this.tookOff;
        if (sinceTakeOff < TAKE_OFF_TICKS) return sinceTakeOff == TAKE_OFF_BEAT;
        return this.flap.value > 0.5F && age % FLY_PERIOD == FLY_BEAT;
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
