package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

import java.util.List;

// blends the clips; the poses themselves are in the Blockbench file
public class FellBeastModel extends EntityModel<FellBeastRenderState> {
    // the landed clip ends in the first pose of the idle one
    private static final int TAKE_OFF_FADE = 10, LANDED_FADE = 6, ATTACK_FADE = 8;
    // the limb swing counts four for each block
    private static final float WALK_SPEED = 1.0F / (4.0F * FellBeastMarkers.WALK_STEP);
    // in degrees of roll: the banking clips show in full, and the most the wingtips lag behind
    private static final float MAX_BEND = 25.0F, MAX_LAG = 15.0F;

    private final ModelPart whole, body, neck, neckMid, neckLow, neckRise, head, rightWing, rightTip, leftWing, leftTip;
    // from the outside in, down to the seat
    private final List<ModelPart> toSeat;
    // the ones an attack clip poses all by itself
    private final List<ModelPart> neckParts;
    private final Animation idle, walk, takeOff, fly, glide, dive, hover, landed, climb, bankLeft, bankRight, pullUp, pushDown, bite, flyBite, leftClaw, rightClaw;

    public FellBeastModel(ModelPart part) {
        super(part);
        whole = part.getChild("whole");
        body = whole.getChild("body");
        ModelPart upperBody = body.getChild("upper_body");
        neck = upperBody.getChild("neck");
        neckMid = neck.getChild("neck_mid");
        neckLow = neckMid.getChild("neck_low");
        neckRise = neckLow.getChild("neck_rise");
        ModelPart neckTop = neckRise.getChild("neck_top");
        head = neckTop.getChild("head");
        rightWing = upperBody.getChild("right_arm");
        rightTip = rightWing.getChild("right_wing_finger");
        leftWing = upperBody.getChild("left_arm2");
        leftTip = leftWing.getChild("left_wing_finger");
        toSeat = List.of(part, whole, body, upperBody, upperBody.getChild("seat"));
        neckParts = List.of(neck, neckMid, neckLow, neckRise, neckRise.getChild("throat"), neckTop, head);

        idle = FellBeastAnimations.GROUND_IDLE.createAnimation(part);
        walk = FellBeastAnimations.WALK.createAnimation(part);
        takeOff = FellBeastAnimations.TAKE_OFF.createAnimation(part);
        fly = FellBeastAnimations.FLY.createAnimation(part);
        glide = FellBeastAnimations.GLIDE.createAnimation(part);
        dive = FellBeastAnimations.DIVE.createAnimation(part);
        hover = FellBeastAnimations.HOVER.createAnimation(part);
        landed = FellBeastAnimations.LANDED.createAnimation(part);
        climb = FellBeastAnimations.CLIMB.createAnimation(part);
        bankLeft = FellBeastAnimations.BANK_LEFT.createAnimation(part);
        bankRight = FellBeastAnimations.BANK_RIGHT.createAnimation(part);
        pullUp = FellBeastAnimations.PULL_UP.createAnimation(part);
        pushDown = FellBeastAnimations.PUSH_DOWN.createAnimation(part);
        bite = FellBeastAnimations.BITE.createAnimation(part);
        flyBite = FellBeastAnimations.FLY_BITE.createAnimation(part);
        leftClaw = FellBeastAnimations.LEFT_CLAW.createAnimation(part);
        rightClaw = FellBeastAnimations.RIGHT_CLAW.createAnimation(part);
    }

    // every pose is added at its own weight, and the weights always sum to one; steer adds the leaning ones on top
    @Override
    public void setAngles(FellBeastRenderState state) {
        super.setAngles(state);
        float air = smooth(state.air), ground = 1.0F - air;
        float landing = ground * MathHelper.clampedMap(state.sinceTouchDown, FellBeastMarkers.LANDED_LENGTH - LANDED_FADE, FellBeastMarkers.LANDED_LENGTH, 1.0F, 0.0F);
        float standing = ground - landing;
        float walking = standing * Math.min(state.limbSwingAmplitude * 5.0F, 1.0F);
        add(idle, state.age, standing - walking);
        add(walk, state.limbSwingAnimationProgress * WALK_SPEED, walking);
        add(landed, state.sinceTouchDown, landing);

        float flying = flyingShare(state.air, state.flare), hovering = air - flying;
        float diving = flying * smooth(state.fold), level = flying - diving;
        float rising = level * MathHelper.clampedMap(state.sinceTakeOff, FellBeastMarkers.TAKE_OFF_LENGTH - TAKE_OFF_FADE, FellBeastMarkers.TAKE_OFF_LENGTH, 1.0F, 0.0F);
        float flapping = (level - rising) * smooth(state.flap);
        add(takeOff, state.sinceTakeOff, rising);
        float climbing = flapping * smooth(FellBeastMotion.climbShare(state.lean));
        add(fly, state.age, flapping - climbing);
        add(climb, state.age, climbing);
        add(glide, state.age, level - rising - flapping);
        add(dive, state.age, diving);
        add(hover, state.age * FellBeastMotion.HOVER_SPEED, hovering);

        attack(state);
        slump(smooth(state.slump));
        steer(state, flying);
        turnNeck(state.relativeHeadYaw * MathHelper.RADIANS_PER_DEGREE * 0.8F * standing);
        head.pitch += state.pitch * MathHelper.RADIANS_PER_DEGREE * 0.5F * standing;
    }

    // down on its belly with its neck along the ground
    private void slump(float slump) {
        root.originY += 14.0F * slump;
        neck.pitch += 0.12F * slump;
        head.pitch -= 0.1F * slump;
        rightWing.roll += 0.25F * slump;
        leftWing.roll -= 0.25F * slump;
    }

    Vec3d seat(FellBeastRenderState state) {
        this.setAngles(state);
        MatrixStack matrices = new MatrixStack();
        toSeat.forEach(part -> part.applyTransform(matrices));
        Vector3f seat = matrices.peek().getPositionMatrix().transformPosition(new Vector3f());
        // models are drawn upside down, 1.501 above the feet
        return new Vec3d(-seat.x, 1.501 - seat.y, seat.z);
    }

    private void attack(FellBeastRenderState state) {
        float weight = MathHelper.clampedMap(state.sinceAttack, state.attack.done, state.attack.done + ATTACK_FADE, 1.0F, 0.0F);
        if (weight == 0.0F) return;
        Animation clip = switch (state.attack) {
            case BITE -> bite;
            case LEFT_CLAW -> leftClaw;
            case RIGHT_CLAW -> rightClaw;
            case FLY_BITE -> flyBite;
            // shows as a hover, see FellBeastRenderer
            case WING_BLAST -> null;
        };
        if (clip == null) return;
        neckParts.forEach(part -> settle(part, weight));
        add(clip, state.sinceAttack * state.attack.speed, weight);
    }

    private static void settle(ModelPart part, float share) {
        ModelTransform rest = part.getDefaultTransform();
        part.originX = MathHelper.lerp(share, part.originX, rest.x());
        part.originY = MathHelper.lerp(share, part.originY, rest.y());
        part.originZ = MathHelper.lerp(share, part.originZ, rest.z());
        part.pitch *= 1.0F - share;
        part.yaw *= 1.0F - share;
        part.roll *= 1.0F - share;
        part.yScale = MathHelper.lerp(share, part.yScale, 1.0F);
        part.zScale = MathHelper.lerp(share, part.zScale, 1.0F);
    }

    // rolls and pitches with its path, on top of which come the poses for it; the wingtips lag behind the roll
    private void steer(FellBeastRenderState state, float flying) {
        float share = MathHelper.RADIANS_PER_DEGREE * flying;
        // on the body, as one part would pitch first and then roll about the horizon
        body.roll -= state.bank * share;
        float lag = MathHelper.clamp(state.bank - state.wingtips, -MAX_LAG, MAX_LAG) * share;
        whole.pitch -= state.lean * share;
        rightTip.roll += lag;
        leftTip.roll += lag;
        float bend = MathHelper.clamp(state.bank / MAX_BEND, -1.0F, 1.0F) * flying;
        add(bankRight, state.age, bend);
        add(bankLeft, state.age, -bend);
        add(pullUp, state.age, state.pull * flying);
        add(pushDown, state.age, -state.pull * flying);
    }

    private void turnNeck(float yaw) {
        neck.yaw += yaw * 0.15F;
        neckMid.yaw += yaw * 0.2F;
        neckLow.yaw += yaw * 0.2F;
        neckRise.yaw += yaw * 0.2F;
        head.yaw += yaw * 0.25F;
    }

    private static void add(Animation animation, float ticks, float weight) {
        if (weight > 0.0F) animation.apply((long) (ticks * 50.0F), weight);
    }

    static float flyingShare(float air, float flare) {
        return smooth(air) * (1.0F - smooth(flare));
    }

    private static float smooth(float value) {
        return value * value * (3.0F - 2.0F * value);
    }
}
