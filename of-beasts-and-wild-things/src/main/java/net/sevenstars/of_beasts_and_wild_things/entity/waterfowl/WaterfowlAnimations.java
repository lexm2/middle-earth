package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.client.render.entity.animation.AnimationDefinition;
import net.minecraft.client.render.entity.animation.AnimationHelper;
import net.minecraft.client.render.entity.animation.Keyframe;
import net.minecraft.client.render.entity.animation.Transformation;

// The other clips are the swan's; its CLEAN_WING holds the wing and neck differently
public final class WaterfowlAnimations {
    private WaterfowlAnimations() {
    }

    public static final AnimationDefinition PREEN = AnimationDefinition.Builder.create(3.75F).looping()
            .addBoneAnimation("wing_right", new Transformation(Transformation.Targets.ROTATE,
                new Keyframe(0.0F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.5833F, AnimationHelper.createRotationalVector(-40.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(0.9167F, AnimationHelper.createRotationalVector(-55.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(2.7917F, AnimationHelper.createRotationalVector(-55.0F, 0.0F, 60.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(3.75F, AnimationHelper.createRotationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
            .addBoneAnimation("wing_right", new Transformation(Transformation.Targets.MOVE_ORIGIN,
                new Keyframe(0.0F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC),
                new Keyframe(3.75F, AnimationHelper.createTranslationalVector(0.0F, 0.0F, 0.0F), Transformation.Interpolations.CUBIC)))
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
}
