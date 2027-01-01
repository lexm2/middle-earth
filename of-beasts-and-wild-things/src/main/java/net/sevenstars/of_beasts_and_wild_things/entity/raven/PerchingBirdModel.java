package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.AnimationDefinition;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;

public abstract class PerchingBirdModel extends EntityModel<RavenRenderState> {
    private final ModelPart head;
    private final Animation idle, walk, fly;
    private final float walkSpeed;

    protected PerchingBirdModel(ModelPart root, AnimationDefinition idle, AnimationDefinition walk, AnimationDefinition fly, float walkSpeed) {
        super(root);
        head = root.getChild("root").getChild("body").getChild("head");
        this.idle = idle.createAnimation(root);
        this.walk = walk.createAnimation(root);
        this.fly = fly.createAnimation(root);
        this.walkSpeed = walkSpeed;
    }

    @Override
    public void setAngles(RavenRenderState state) {
        super.setAngles(state);
        head.yaw += state.relativeHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        head.pitch += state.pitch * MathHelper.RADIANS_PER_DEGREE;
        float ground = 1.0F - state.wingOpen;
        long time = (long) (state.age * 50.0F);
        idle.apply(time, ground);
        // the rest pose has the wings folded, so taking off and landing blend into the flight pose
        fly.apply(time, state.wingOpen);
        walk(state, ground);
    }

    protected void walk(RavenRenderState state, float ground) {
        walk.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude * ground, walkSpeed, 2.0F);
    }
}
