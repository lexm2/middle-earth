package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.client.render.entity.animation.AnimationDefinition;
import net.minecraft.client.render.entity.animation.AnimationHelper;
import net.minecraft.client.render.entity.animation.Keyframe;
import net.minecraft.client.render.entity.animation.Transformation;

// The walk, swim, eat and dabble clips are the swan's
public final class WaterfowlAnimations {
    private WaterfowlAnimations() {
    }

    public static final AnimationDefinition PREEN = AnimationDefinition.Builder.create(3.75F)
            .addBoneAnimation("wing_right", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5833F, AnimationHelper.createRotationalVector(-40.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.9167F, AnimationHelper.createRotationalVector(-55.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.7917F, AnimationHelper.createRotationalVector(-55.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(3.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("head_and_neck", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.9167F, AnimationHelper.createRotationalVector(99.6826F, 64.8081F, 64.1383F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.7917F, AnimationHelper.createRotationalVector(99.6826F, 64.8081F, 64.1383F), Transformation.Interpolations.CUBIC),
                new Keyframe(3.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("head_and_neck", new Transformation(Transformation.Targets.MOVE_ORIGIN,
                new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.9167F, AnimationHelper.createTranslationalVector(0.0F, -1.0F, -2.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.7917F, AnimationHelper.createTranslationalVector(0.0F, -1.0F, -2.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(3.75F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.2083F, AnimationHelper.createRotationalVector(17.1097F, -3.7317F, 11.9384F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.5F, AnimationHelper.createRotationalVector(17.1097F, 3.7317F, -11.9384F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.7917F, AnimationHelper.createRotationalVector(17.1097F, -3.7317F, 11.9384F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.0833F, AnimationHelper.createRotationalVector(17.1097F, 3.7317F, -11.9384F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.4167F, AnimationHelper.createRotationalVector(17.1097F, -3.7317F, 11.9384F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.7083F, AnimationHelper.createRotationalVector(17.1097F, 3.7317F, -11.9384F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.7917F, AnimationHelper.createRotationalVector(17.1097F, -3.7317F, 11.9384F), Transformation.Interpolations.CUBIC),
                new Keyframe(3.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("head", new Transformation(Transformation.Targets.MOVE_ORIGIN,
                new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.9167F, AnimationHelper.createTranslationalVector(0.0F, -0.2F, -0.39F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.2083F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, -0.5F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.7917F, AnimationHelper.createTranslationalVector(0.0F, -0.2F, -0.39F), Transformation.Interpolations.CUBIC),
                new Keyframe(3.75F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .build();

    public static final AnimationDefinition RUFFLE_WING = AnimationDefinition.Builder.create(1.0834333F)
            .addBoneAnimation("wing_left_inner", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.25F, AnimationHelper.createRotationalVector(17.5F, 0.0F, -37.5F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5416766F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.7916766F, AnimationHelper.createRotationalVector(17.5F, 0.0F, -37.5F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.0834333F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("wing_right_inner", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.25F, AnimationHelper.createRotationalVector(17.5F, 0.0F, 37.5F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5416766F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.7916766F, AnimationHelper.createRotationalVector(17.5F, 0.0F, 37.5F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.0834333F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .build();

    public static final AnimationDefinition ATTACK = AnimationDefinition.Builder.create(1.25F)
            .addBoneAnimation("wing_left_inner", new Transformation(Transformation.Targets.MOVE_ORIGIN,
                new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, -4.0F, 2.0F), Transformation.Interpolations.LINEAR),
                new Keyframe(1.25F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("wing_left_inner", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5F, AnimationHelper.createRotationalVector(-127.21F, -60.61F, -78.25F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.7083434F, AnimationHelper.createRotationalVector(-152.25F, -32.92F, -45.28F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.9167666F, AnimationHelper.createRotationalVector(-127.21F, -60.61F, -78.25F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("wing_right_inner", new Transformation(Transformation.Targets.MOVE_ORIGIN,
                new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, -3.0F, 2.0F), Transformation.Interpolations.LINEAR),
                new Keyframe(1.25F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("wing_right_inner", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5F, AnimationHelper.createRotationalVector(-130.4F, 60.27F, 77.4F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.7083434F, AnimationHelper.createRotationalVector(-153.62F, 31.8F, 46.47F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.9167666F, AnimationHelper.createRotationalVector(-130.4F, 60.27F, 77.4F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("head_and_neck", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5F, AnimationHelper.createRotationalVector(37.5F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.75F, AnimationHelper.createRotationalVector(45.28F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("head", new Transformation(Transformation.Targets.MOVE_ORIGIN,
                new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, -0.5F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, -0.5F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.25F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("head", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5F, AnimationHelper.createRotationalVector(-25.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.75F, AnimationHelper.createRotationalVector(-26.09F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.0F, AnimationHelper.createRotationalVector(-5.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(1.25F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .build();
}
