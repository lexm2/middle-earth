package net.sevenstars.of_beasts_and_wild_things.entity.heron;

import net.minecraft.client.render.entity.animation.*;

// Exported from Birds/Heron/heron_ingame.bbmodel in the assets repo
public class HeronAnimations {
    public static final AnimationDefinition IDLE = AnimationDefinition.Builder.create(6.25F).looping()
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5625F, AnimationHelper.createRotationalVector(2.86F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.125F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.6875F, AnimationHelper.createRotationalVector(-2.86F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(6.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition WALK = AnimationDefinition.Builder.create(1.0F).looping()
        .addBoneAnimation("left_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(28.65F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-28.65F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(28.65F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-28.65F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(28.65F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-28.65F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition STRIKE = AnimationDefinition.Builder.create(1.0F)
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(36.46F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(51.57F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(36.46F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("upper_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(16.21F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(22.92F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(16.21F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition FLY = AnimationDefinition.Builder.create(0.9F).looping()
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-12.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("body", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.1125F, AnimationHelper.createTranslationalVector(0.0F, -0.28F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.225F, AnimationHelper.createTranslationalVector(0.0F, -0.4F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.3375F, AnimationHelper.createTranslationalVector(0.0F, -0.28F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5625F, AnimationHelper.createTranslationalVector(0.0F, 0.28F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.675F, AnimationHelper.createTranslationalVector(0.0F, 0.4F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7875F, AnimationHelper.createTranslationalVector(0.0F, 0.28F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.9F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(75.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(75.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-40.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("upper_neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(70.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-30.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -98.59F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.1125F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -120.88F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.225F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -130.11F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.3375F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -120.88F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -98.59F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5625F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -76.31F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.675F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -67.08F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7875F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -76.31F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(0.0F, -90.0F, -98.59F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 98.59F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.1125F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 120.88F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.225F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 130.11F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.3375F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 120.88F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 98.59F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5625F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 76.31F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.675F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 67.08F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7875F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 76.31F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(0.0F, 90.0F, 98.59F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_tip", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 14.39F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.1125F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.29F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.225F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -13.97F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.3375F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -20.05F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -14.39F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5625F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -0.29F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.675F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 13.97F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7875F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 20.05F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 14.39F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_tip", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -14.39F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.1125F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -0.29F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.225F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 13.97F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.3375F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 20.05F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 14.39F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5625F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.29F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.675F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -13.97F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.7875F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -20.05F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -14.39F), Transformation.Interpolations.CUBIC)
        ))
        .build();
}
