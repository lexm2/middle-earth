package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.client.render.entity.animation.*;

// Exported from Birds/Duck/duck_ingame.bbmodel in the assets repo
public class DuckAnimations {
    public static final AnimationDefinition WALK = AnimationDefinition.Builder.create(1.0F).looping()
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 3.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, -3.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 3.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("body", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.1F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createTranslationalVector(0.0F, 0.6F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, 0.1F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createTranslationalVector(0.0F, 0.6F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.1F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, -3.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(6.0F, 0.0F, -6.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 3.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(6.0F, 0.0F, 6.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, -3.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.25F, AnimationHelper.createRotationalVector(-6.0F, 0.0F, -2.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(-6.0F, 0.0F, 2.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, -8.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 8.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, -8.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.64F, AnimationHelper.createRotationalVector(22.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.86F, AnimationHelper.createRotationalVector(-10.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .addBoneAnimation("left_leg", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, -1.6F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 1.6F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.62F, AnimationHelper.createTranslationalVector(0.0F, 1.0F, 0.96F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.85F, AnimationHelper.createTranslationalVector(0.0F, 1.0F, -1.28F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, -1.6F), Transformation.Interpolations.LINEAR)
        ))
        .addBoneAnimation("right_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.14F, AnimationHelper.createRotationalVector(22.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.36F, AnimationHelper.createRotationalVector(-10.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .addBoneAnimation("right_leg", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 1.6F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.12F, AnimationHelper.createTranslationalVector(0.0F, 1.0F, 0.96F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.35F, AnimationHelper.createTranslationalVector(0.0F, 1.0F, -1.28F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, -1.6F), Transformation.Interpolations.LINEAR),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 1.6F), Transformation.Interpolations.LINEAR)
        ))
        .build();

    public static final AnimationDefinition SWIM = AnimationDefinition.Builder.create(2.0F).looping()
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-2.0F, 0.0F, 1.5F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-3.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-2.0F, 0.0F, -1.5F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-3.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(-2.0F, 0.0F, 1.5F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("body", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, 0.2F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createTranslationalVector(0.0F, 0.2F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(2.0F, 0.0F, -1.5F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(2.0F, 0.0F, 1.5F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(2.0F, 0.0F, -1.5F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-2.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-2.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.35F, AnimationHelper.createRotationalVector(0.0F, 10.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(0.0F, -10.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.65F, AnimationHelper.createRotationalVector(0.0F, 8.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.8F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(-25.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(60.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.35F, AnimationHelper.createRotationalVector(70.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(-25.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_leg", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(60.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.35F, AnimationHelper.createRotationalVector(70.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-25.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(60.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition EAT = AnimationDefinition.Builder.create(3.5F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(13.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(13.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("body", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, 0.6F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createTranslationalVector(0.0F, 0.6F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(62.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(68.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(60.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(69.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(60.0F, 14.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.8F, AnimationHelper.createRotationalVector(68.0F, 14.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(60.0F, -12.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(68.0F, -12.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.9F, AnimationHelper.createRotationalVector(60.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, -1.6F, -1.2F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createTranslationalVector(0.0F, -1.6F, -1.2F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.8F, AnimationHelper.createRotationalVector(8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(-5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(8.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.9F, AnimationHelper.createRotationalVector(-5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-6.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-6.0F, 6.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(-6.0F, -6.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition DABBLE = AnimationDefinition.Builder.create(3.0F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(24.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(20.0F, 0.0F, 3.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.8F, AnimationHelper.createRotationalVector(24.0F, 0.0F, -3.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(20.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(75.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(75.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createTranslationalVector(0.0F, -1.4F, -1.4F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createTranslationalVector(0.0F, -1.4F, -1.4F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(15.0F, 0.0F, 12.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.1F, AnimationHelper.createRotationalVector(5.0F, 0.0F, -12.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(15.0F, 0.0F, 12.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.7F, AnimationHelper.createRotationalVector(5.0F, 0.0F, -12.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(15.0F, 0.0F, 10.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.75F, AnimationHelper.createRotationalVector(-18.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.5F, AnimationHelper.createRotationalVector(-14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(-14.0F, 14.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.25F, AnimationHelper.createRotationalVector(-14.0F, -14.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(-14.0F, 14.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.75F, AnimationHelper.createRotationalVector(-14.0F, -14.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(-10.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition PREEN = AnimationDefinition.Builder.create(4.0F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -5.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.7F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -5.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.3F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 5.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.3F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 5.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(22.0F, 112.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(34.0F, 118.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.1F, AnimationHelper.createRotationalVector(22.0F, 112.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.3F, AnimationHelper.createRotationalVector(34.0F, 120.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.5F, AnimationHelper.createRotationalVector(22.0F, 112.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.7F, AnimationHelper.createRotationalVector(34.0F, 116.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.9F, AnimationHelper.createRotationalVector(18.0F, 60.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.1F, AnimationHelper.createRotationalVector(18.0F, -60.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.4F, AnimationHelper.createRotationalVector(22.0F, -112.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.7F, AnimationHelper.createRotationalVector(34.0F, -118.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.9F, AnimationHelper.createRotationalVector(22.0F, -112.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.1F, AnimationHelper.createRotationalVector(34.0F, -120.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.4F, AnimationHelper.createRotationalVector(22.0F, -112.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createTranslationalVector(0.0F, 0.5F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.4F, AnimationHelper.createTranslationalVector(0.0F, 0.5F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 26.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.1F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 20.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.6F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 28.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(2.5F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -26.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -20.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(3.3F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -28.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(4.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition RUFFLE = AnimationDefinition.Builder.create(1.4F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.27F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, -9.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.39F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 9.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.51F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, -9.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.63F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, -6.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.87F, AnimationHelper.createRotationalVector(-4.0F, 0.0F, 4.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createRotationalVector(0.0F, -17.6F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.27F, AnimationHelper.createRotationalVector(0.0F, 19.8F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.39F, AnimationHelper.createRotationalVector(0.0F, -19.8F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.51F, AnimationHelper.createRotationalVector(0.0F, 19.8F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.63F, AnimationHelper.createRotationalVector(0.0F, -17.6F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(0.0F, 13.2F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.87F, AnimationHelper.createRotationalVector(0.0F, -8.8F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -22.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.27F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -10.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.39F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -26.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.51F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -10.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.63F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -24.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 22.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.27F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 10.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.39F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 26.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.51F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 10.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.63F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 24.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 8.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("tail", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.8F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.9F, AnimationHelper.createRotationalVector(0.0F, 16.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, -16.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.1F, AnimationHelper.createRotationalVector(0.0F, 16.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.2F, AnimationHelper.createRotationalVector(0.0F, -12.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.4F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();

    public static final AnimationDefinition ATTACK = AnimationDefinition.Builder.create(1.0F)
        .addBoneAnimation("body", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createRotationalVector(-14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.45F, AnimationHelper.createRotationalVector(-10.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createRotationalVector(-14.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("body", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createTranslationalVector(0.0F, 0.5F, 0.3F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.4F, AnimationHelper.createTranslationalVector(0.0F, 0.4F, -0.8F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.75F, AnimationHelper.createTranslationalVector(0.0F, 0.5F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createRotationalVector(-5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.38F, AnimationHelper.createRotationalVector(48.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.55F, AnimationHelper.createRotationalVector(40.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("neck", new Transformation(Transformation.Targets.MOVE_ORIGIN,
            new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.3F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.38F, AnimationHelper.createTranslationalVector(0.0F, -0.4F, -1.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.6F, AnimationHelper.createTranslationalVector(0.0F, -0.3F, -0.6F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.15F, AnimationHelper.createRotationalVector(12.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.38F, AnimationHelper.createRotationalVector(-26.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.55F, AnimationHelper.createRotationalVector(-22.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("left_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.13F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -120.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.28F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -55.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.43F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -120.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.58F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -55.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.73F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -110.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.88F, AnimationHelper.createRotationalVector(0.0F, 0.0F, -35.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .addBoneAnimation("right_wing", new Transformation(Transformation.Targets.ROTATE,
            new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.13F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 120.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.28F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 55.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.43F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 120.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.58F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 55.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.73F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 110.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(0.88F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 35.0F), Transformation.Interpolations.CUBIC),
            new Keyframe(1.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)
        ))
        .build();
}
