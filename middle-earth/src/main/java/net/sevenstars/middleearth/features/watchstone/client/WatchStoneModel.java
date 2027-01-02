package net.sevenstars.middleearth.features.watchstone.client;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.AnimationDefinition;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.ModelWithArms;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.AnimationState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.Arm;
import net.sevenstars.middleearth.features.watchstone.FightingStyle;
import net.sevenstars.middleearth.features.watchstone.StatuePose;
import net.sevenstars.middleearth.features.watchstone.client.WatchStoneRenderState.Stance;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

// The player's own boxes, from Watch-stone/watch_stone.bbmodel in the assets repo. Drawn with a block texture that repeats every 16 pixels
public class WatchStoneModel extends EntityModel<WatchStoneRenderState> implements ModelWithArms<WatchStoneRenderState> {
    // Limb swing to milliseconds, so the feet keep up with the ground
    private static final float RUN_PACE = 31;
    private static final float WALK_PACE = 104;

    // The ends of their clips, in milliseconds
    private static final long AWOKEN = 1000;
    private static final long COLLAPSED = 1750;

    private static final float PLINTH_HEIGHT = 2;

    // The hand, where vanilla puts a held item
    private static final float HAND_X = -1;
    private static final float HAND_Y = 10;

    private final ModelPart plinth;
    private final ModelPart figure;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart weapon;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    private final Map<StatuePose, Animation> poses = new EnumMap<>(StatuePose.class);
    private final Animation wake;
    private final Animation breathe;
    private final Animation walk;
    private final Animation run;
    private final Map<FightingStyle, Animation> blows = new EnumMap<>(FightingStyle.class);
    private final Animation stamp;
    private final Animation settle;
    private final Animation collapse;
    private final Animation rise;

    public WatchStoneModel(ModelPart root) {
        super(root);
        plinth = root.getChild("plinth");
        figure = root.getChild("figure");
        body = figure.getChild("body");
        head = body.getChild("head");
        rightArm = body.getChild("right_arm");
        weapon = rightArm.getChild("weapon");
        leftArm = body.getChild("left_arm");
        rightLeg = figure.getChild("right_leg");
        leftLeg = figure.getChild("left_leg");

        for(StatuePose pose : StatuePose.values())
            poses.put(pose, getClip(pose).createAnimation(root));
        wake = WatchStoneAnimations.WAKE.createAnimation(root);
        breathe = WatchStoneAnimations.BREATHE.createAnimation(root);
        walk = WatchStoneAnimations.WALK.createAnimation(root);
        run = WatchStoneAnimations.RUN.createAnimation(root);
        for(FightingStyle style : FightingStyle.values())
            blows.put(style, getClip(style).createAnimation(root));
        stamp = WatchStoneAnimations.STAMP.createAnimation(root);
        settle = WatchStoneAnimations.SETTLE.createAnimation(root);
        collapse = WatchStoneAnimations.COLLAPSE.createAnimation(root);
        rise = WatchStoneAnimations.RISE.createAnimation(root);
    }

    private static AnimationDefinition getClip(StatuePose pose) {
        return switch(pose) {
            case FOLDED -> WatchStoneAnimations.STILL;
            case GUARD -> WatchStoneAnimations.GUARD;
            case WARDING -> WatchStoneAnimations.WARDING;
            case OATH -> WatchStoneAnimations.OATH;
            case POINTING -> WatchStoneAnimations.POINTING;
            case MOURNING -> WatchStoneAnimations.MOURNING;
            case SEATED -> WatchStoneAnimations.SEATED;
            case PLANTED -> WatchStoneAnimations.PLANTED;
            case UPRIGHT -> WatchStoneAnimations.UPRIGHT;
            case SHOULDERED -> WatchStoneAnimations.SHOULDERED;
            case SALUTING -> WatchStoneAnimations.SALUTING;
            case LEVELLED -> WatchStoneAnimations.LEVELLED;
            case RAISED -> WatchStoneAnimations.RAISED;
        };
    }

    private static AnimationDefinition getClip(FightingStyle style) {
        return switch(style) {
            case FISTS -> WatchStoneAnimations.SMASH;
            case SWEEP -> WatchStoneAnimations.SWEEP;
            case CHOP -> WatchStoneAnimations.CHOP;
            case THRUST -> WatchStoneAnimations.THRUST;
            case SLAM -> WatchStoneAnimations.SLAM;
            case STAB -> WatchStoneAnimations.STAB;
        };
    }

    public static TexturedModelData getTexturedModelData() {
        return TexturedModelData.of(getModelData(), 16, 16);
    }

    // A flat sheet with its own texture, so it takes a model of its own
    public static TexturedModelData getFaceTexturedModelData() {
        ModelData data = getModelData();
        data.getRoot().getChild("figure").getChild("body").getChild("head")
                .addChild("face", ModelPartBuilder.create().uv(0, 0).cuboid(-4, -8, -4.05f, 8, 8, 0), ModelTransform.NONE);
        data.getRoot().resetChildrenExceptExact(Set.of("face"));
        return TexturedModelData.of(data, 16, 16);
    }

    private static ModelData getModelData() {
        ModelData data = new ModelData();
        // In the ground, until it is lifted together with the figure
        data.getRoot().addChild("plinth", ModelPartBuilder.create().uv(0, 0).cuboid(-7, 0, -7, 14, 2, 14), ModelTransform.origin(0, 24, 0));
        ModelPartData figure = data.getRoot().addChild("figure", ModelPartBuilder.create(), ModelTransform.origin(0, 24, 0));
        ModelPartData body = figure.addChild("body", ModelPartBuilder.create().uv(13, 13).cuboid(-4, -12, -2, 8, 12, 4), ModelTransform.origin(0, -12, 0));
        body.addChild("head", ModelPartBuilder.create().uv(9, 9).cuboid(-4, -8, -4, 8, 8, 8), ModelTransform.origin(0, -12, 0));
        ModelPartData rightArm = body.addChild("right_arm", ModelPartBuilder.create().uv(1, 13).cuboid(-3, -2, -2, 4, 12, 4), ModelTransform.origin(-5, -10, 0));
        rightArm.addChild("weapon", ModelPartBuilder.create(), ModelTransform.origin(HAND_X, HAND_Y, 0));
        body.addChild("left_arm", ModelPartBuilder.create().uv(2, 13).cuboid(-1, -2, -2, 4, 12, 4), ModelTransform.origin(5, -10, 0));
        figure.addChild("right_leg", ModelPartBuilder.create().uv(1, 13).cuboid(-2, 0, -2, 4, 12, 4), ModelTransform.origin(-1.9f, -12, 0));
        figure.addChild("left_leg", ModelPartBuilder.create().uv(2, 13).cuboid(-2, 0, -2, 4, 12, 4), ModelTransform.origin(1.9f, -12, 0));
        return data;
    }

    @Override
    public void setAngles(WatchStoneRenderState state) {
        super.setAngles(state);
        boolean limbs = state.stance != Stance.IN_BLOCK;
        rightArm.visible = leftArm.visible = limbs;
        rightLeg.visible = leftLeg.visible = limbs;

        plinth.visible = false;
        switch(state.stance) {
            case IN_BLOCK -> root.originY -= PLINTH_HEIGHT;
            case STILL -> {
                poses.get(StatuePose.FOLDED).apply(0, 1);
                strikePose(state.pose, 1);
            }
            case RISING -> {
                rise.apply(state.rising, state.age);
                strikePose(state.pose, progress(state.rising, state.age, 900, 1800));
            }
            case SETTLING -> {
                settle.apply(state.settling, state.age);
                strikePose(state.pose, progress(state.settling, state.age, 300, 1050));
            }
            case COLLAPSING -> collapse.apply(state.collapsing, state.age);
            case KNEELING -> collapse.apply(COLLAPSED, 1);
            case AWAKE -> moveAbout(state);
        }
    }

    // All clips start and end with folded arms. This turns those into its own pose, and lifts it on its plinth
    private void strikePose(StatuePose pose, float strength) {
        if(strength <= 0)
            return;
        poses.get(StatuePose.FOLDED).apply(0, -strength);
        poses.get(pose).apply(0, strength);
        root.originY -= PLINTH_HEIGHT * strength;
        plinth.visible = true;
    }

    // From 0 to 1 between two moments of a clip, in milliseconds
    private static float progress(AnimationState clip, float age, float from, float to) {
        float done = MathHelper.clamp((clip.getTimeInMilliseconds(age) - from) / (to - from), 0, 1);
        return done * done * (3 - 2 * done);
    }

    private void moveAbout(WatchStoneRenderState state) {
        head.yaw += state.relativeHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        head.pitch += state.pitch * MathHelper.RADIANS_PER_DEGREE;
        float moving = Math.min(state.limbSwingAmplitude * 2, 1);
        float running = MathHelper.clamp((state.limbSwingAmplitude - 0.6f) * 4, 0, 1);
        if(state.waking.isRunning()) {
            wake.apply(state.waking, state.age);
            strikePose(state.pose, 1 - progress(state.waking, state.age, 250, 700));
        }
        else
            wake.apply(AWOKEN, 1);
        breathe.apply((long)(state.age * 50), 1 - moving);
        walk.apply((long)(state.limbSwingAnimationProgress * WALK_PACE), moving * (1 - running));
        run.apply((long)(state.limbSwingAnimationProgress * RUN_PACE), running);
        blows.get(FightingStyle.of(state.rightHandItem)).apply(state.striking, state.age);
        stamp.apply(state.stamping, state.age);
    }

    @Override
    public void setArmAngle(WatchStoneRenderState state, Arm arm, MatrixStack matrices) {
        root.applyTransform(matrices);
        figure.applyTransform(matrices);
        body.applyTransform(matrices);
        // Only a command puts something in the left
        if(arm == Arm.LEFT) {
            leftArm.applyTransform(matrices);
            return;
        }
        rightArm.applyTransform(matrices);
        // Turned in the hand. Vanilla goes from the shoulder to the hand itself
        weapon.applyTransform(matrices);
        matrices.translate(-HAND_X / 16, -HAND_Y / 16, 0);
    }
}
