package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.client.render.entity.animation.*;

// Exported from Birds/Goose/goose_ingame.bbmodel in the assets repo
public class GooseAnimations {
    public static final AnimationDefinition WALK = AnimationDefinition.Builder.create(1.0F).looping()
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 3.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 5.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, -3.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -5.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 3.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("body", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, -0.2F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createTranslationalVector(0.0F, 0.3F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, -0.2F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createTranslationalVector(0.0F, 0.3F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, -0.2F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("lower_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(10.0F, -3.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(2.0F, 0.0F, -3.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(10.0F, 3.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(2.0F, 0.0F, 3.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(10.0F, -3.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("upper_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-6.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(2.0F, 0.0F, -2.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-6.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(2.0F, 0.0F, 2.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-6.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, -6.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 6.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, -6.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.62F, AnimationHelper.createRotationalVector(12.2182F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.72F, AnimationHelper.createRotationalVector(2.4F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(-26.4F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .addBoneAnimation("left_leg", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, -0.259F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.25F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, -0.259F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.62F, AnimationHelper.createTranslationalVector(0.0F, 0.753F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.72F, AnimationHelper.createTranslationalVector(0.0F, 1.081F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.9F, AnimationHelper.createTranslationalVector(0.0F, 0.647F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, -0.259F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .addBoneAnimation("left_foot", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.62F, AnimationHelper.createRotationalVector(8.3182F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.72F, AnimationHelper.createRotationalVector(27.0686F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(44.0336F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .addBoneAnimation("right_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.12F, AnimationHelper.createRotationalVector(12.2182F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.22F, AnimationHelper.createRotationalVector(2.4F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.4F, AnimationHelper.createRotationalVector(-26.4F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .addBoneAnimation("right_leg", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, -0.259F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.12F, AnimationHelper.createTranslationalVector(0.0F, 0.753F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.22F, AnimationHelper.createTranslationalVector(0.0F, 1.081F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.4F, AnimationHelper.createTranslationalVector(0.0F, 0.647F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, -0.259F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.75F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, -0.259F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .addBoneAnimation("right_foot", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.12F, AnimationHelper.createRotationalVector(8.3182F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.22F, AnimationHelper.createRotationalVector(27.0686F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.4F, AnimationHelper.createRotationalVector(44.0336F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-24.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .build();

    public static final AnimationDefinition SWIM = AnimationDefinition.Builder.create(2.0F).looping()
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-3.0F, 0.0F, 1.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-3.0F, 0.0F, -1.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(-3.0F, 0.0F, 1.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("body", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, 0.2F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createTranslationalVector(0.0F, 0.2F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("lower_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(4.0F, 0.0F, -1.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(4.0F, 0.0F, 1.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(4.0F, 0.0F, -1.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("upper_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-2.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-2.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(-2.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-15.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(50.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.35F, AnimationHelper.createRotationalVector(55.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(-15.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(50.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.35F, AnimationHelper.createRotationalVector(55.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-15.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(50.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_foot", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(10.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(55.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(10.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_foot", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(55.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(10.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition EAT = AnimationDefinition.Builder.create(3.5F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(12.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(12.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("lower_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(84.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(80.0F, 12.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.3F, AnimationHelper.createRotationalVector(80.0F, -12.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.9F, AnimationHelper.createRotationalVector(82.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("upper_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(42.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.85F, AnimationHelper.createRotationalVector(48.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.05F, AnimationHelper.createRotationalVector(38.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.3F, AnimationHelper.createRotationalVector(48.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.6F, AnimationHelper.createRotationalVector(38.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.9F, AnimationHelper.createRotationalVector(48.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.2F, AnimationHelper.createRotationalVector(38.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.5F, AnimationHelper.createRotationalVector(48.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.9F, AnimationHelper.createRotationalVector(40.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(-62.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.85F, AnimationHelper.createRotationalVector(-56.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.95F, AnimationHelper.createRotationalVector(-62.0F, 0.0F, 10.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.05F, AnimationHelper.createRotationalVector(-70.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.3F, AnimationHelper.createRotationalVector(-56.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(-62.0F, 0.0F, -10.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.6F, AnimationHelper.createRotationalVector(-70.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.9F, AnimationHelper.createRotationalVector(-56.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(-62.0F, 0.0F, 10.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.2F, AnimationHelper.createRotationalVector(-70.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.5F, AnimationHelper.createRotationalVector(-56.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.9F, AnimationHelper.createRotationalVector(-64.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(-8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(-8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition DABBLE = AnimationDefinition.Builder.create(3.0F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(16.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(13.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.3F, AnimationHelper.createRotationalVector(16.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("lower_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(95.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.3F, AnimationHelper.createRotationalVector(90.0F, 14.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(90.0F, -14.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(92.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("upper_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(50.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(50.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(-35.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(-20.0F, 0.0F, 12.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(-35.0F, 0.0F, -12.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-20.0F, 0.0F, 12.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.8F, AnimationHelper.createRotationalVector(-35.0F, 0.0F, -12.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(-20.0F, 0.0F, 8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(-35.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.75F, AnimationHelper.createRotationalVector(-12.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(-14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(-14.0F, 10.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-14.0F, -10.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.8F, AnimationHelper.createRotationalVector(-14.0F, 10.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.3F, AnimationHelper.createRotationalVector(-14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition PREEN = AnimationDefinition.Builder.create(4.0F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -4.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.7F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -4.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 4.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.3F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 4.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("lower_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7F, AnimationHelper.createRotationalVector(-10.0F, 70.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.7F, AnimationHelper.createRotationalVector(-10.0F, 70.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(-6.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.6F, AnimationHelper.createRotationalVector(-10.0F, -70.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.4F, AnimationHelper.createRotationalVector(-10.0F, -70.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("upper_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7F, AnimationHelper.createRotationalVector(58.0F, 50.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(68.0F, 54.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(56.0F, 48.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.45F, AnimationHelper.createRotationalVector(68.0F, 54.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.7F, AnimationHelper.createRotationalVector(56.0F, 50.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(10.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.6F, AnimationHelper.createRotationalVector(58.0F, -50.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.85F, AnimationHelper.createRotationalVector(68.0F, -54.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.05F, AnimationHelper.createRotationalVector(56.0F, -48.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.25F, AnimationHelper.createRotationalVector(68.0F, -54.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.4F, AnimationHelper.createRotationalVector(56.0F, -50.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7F, AnimationHelper.createRotationalVector(42.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(52.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(40.0F, 0.0F, 8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.45F, AnimationHelper.createRotationalVector(52.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.7F, AnimationHelper.createRotationalVector(40.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.6F, AnimationHelper.createRotationalVector(42.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.85F, AnimationHelper.createRotationalVector(52.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.05F, AnimationHelper.createRotationalVector(40.0F, 0.0F, -8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.25F, AnimationHelper.createRotationalVector(52.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.4F, AnimationHelper.createRotationalVector(40.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 24.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 18.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.7F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 26.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.6F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -24.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -18.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.4F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -26.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition RUFFLE = AnimationDefinition.Builder.create(1.6F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(-14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("body", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createTranslationalVector(0.0F, 0.3F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.3F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("lower_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(16.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(16.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -115.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.35F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -60.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -115.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.65F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -60.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -115.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.95F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -60.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -15.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 115.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.35F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 115.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.65F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 115.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.95F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 15.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.1F, AnimationHelper.createRotationalVector(0.0F, 16.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(0.0F, -16.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.3F, AnimationHelper.createRotationalVector(0.0F, 16.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(0.0F, -12.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.6F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition ATTACK = AnimationDefinition.Builder.create(1.0F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(-8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(6.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("lower_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(-14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.42F, AnimationHelper.createRotationalVector(78.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(70.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("upper_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(24.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.42F, AnimationHelper.createRotationalVector(8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(-6.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.42F, AnimationHelper.createRotationalVector(-84.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(-78.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -105.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.35F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -65.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -110.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.65F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -65.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -95.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.2F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 105.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.35F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 65.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 110.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.65F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 65.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 95.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.3F, AnimationHelper.createRotationalVector(-12.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7F, AnimationHelper.createRotationalVector(-12.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();
}
