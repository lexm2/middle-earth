package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.AnimationDefinition;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.entity.AnimationState;
import net.minecraft.util.math.MathHelper;

public abstract class WaterfowlModel extends EntityModel<WaterfowlRenderState> {
    private final ModelPart head;
    private final Animation walk, swim, dabble, eat, preen, ruffle, attack;
    private final float attackSpeed;

    protected WaterfowlModel(ModelPart part, AnimationDefinition walk, AnimationDefinition swim, AnimationDefinition dabble, AnimationDefinition eat,
                             AnimationDefinition preen, AnimationDefinition ruffle, AnimationDefinition attack) {
        super(part);
        head = part.createPartGetter().apply("head");
        this.walk = walk.createAnimation(part);
        this.swim = swim.createAnimation(part);
        this.dabble = dabble.createAnimation(part);
        this.eat = eat.createAnimation(part);
        this.preen = preen.createAnimation(part);
        this.ruffle = ruffle.createAnimation(part);
        this.attack = attack.createAnimation(part);
        attackSpeed = attack.lengthInSeconds() * 20 / WaterfowlEntity.ATTACK_TICKS;
    }

    @Override
    public void setAngles(WaterfowlRenderState state) {
        super.setAngles(state);
        swim.apply((long) (state.age * 50.0F), state.afloat);
        walk.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude * (1.0F - state.afloat), 5.0F, 1.5F);
        idle(dabble, state.dabbleState, state);
        idle(eat, state.eatState, state);
        idle(preen, state.preenState, state);
        idle(ruffle, state.ruffleState, state);
        attack.apply(state.attackState, state.age, attackSpeed);
        head.yaw += MathHelper.clamp(state.relativeHeadYaw, -40F, 40F) * MathHelper.RADIANS_PER_DEGREE * state.looking;
        head.pitch += MathHelper.clamp(state.pitch, -25F, 25F) * MathHelper.RADIANS_PER_DEGREE * 0.5F * state.looking;
    }

    // moving off in the middle of one fades it out
    private static void idle(Animation animation, AnimationState clip, WaterfowlRenderState state) {
        if (clip.isRunning()) animation.apply(clip.getTimeInMilliseconds(state.age), state.calm);
    }
}
