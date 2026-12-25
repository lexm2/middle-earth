package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;

public class RavenModel extends EntityModel<RavenRenderState> {
    private final ModelPart head;
    private final Animation idle, walk, hop, fly;

    public RavenModel(ModelPart root) {
        super(root);
        head = root.getChild("root").getChild("body").getChild("head");
        idle = RavenAnimations.IDLE.createAnimation(root);
        walk = RavenAnimations.HOP.createAnimation(root);
        hop = RavenAnimations.HOP_ONCE.createAnimation(root);
        fly = RavenAnimations.FLY.createAnimation(root);
    }

    @Override
    public void setAngles(RavenRenderState state) {
        super.setAngles(state);
        head.yaw += state.relativeHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        head.pitch += state.pitch * MathHelper.RADIANS_PER_DEGREE;
        long time = (long) (state.age * 50.0F);
        if (state.flying && !state.hopState.isRunning()) fly.apply(time, 1.0F);
        else {
            idle.apply(time, 1.0F);
            if (state.hopState.isRunning()) hop.apply(state.hopState, state.age);
            else walk.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude, 1.0F, 2.0F);
        }
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData parts = data.getRoot();
        ModelPartData root = parts.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(-2.0F, 24.0F, 1.0F));
        ModelPartData right_leg = root.addChild("right_leg", ModelPartBuilder.create().uv(0, 28).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, new Dilation(0.0F)).uv(0, 35).cuboid(-2.5F, 2.0F, -3.5F, 4.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(0.5F, -5.0F, 0.5F));
        ModelPartData left_leg = root.addChild("left_leg", ModelPartBuilder.create().uv(0, 28).mirrored().cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, new Dilation(0.0F)).mirrored(false).uv(0, 35).mirrored().cuboid(-1.5F, 2.0F, -3.5F, 4.0F, 3.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.origin(3.5F, -5.0F, 0.5F));
        ModelPartData body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.of(2.0F, -9.1681F, 0.2658F, -0.2618F, 0.0F, 0.0F));
        ModelPartData body_tail = body.addChild("body_tail", ModelPartBuilder.create().uv(0, 9).cuboid(-3.5F, -3.0F, -5.0F, 6.0F, 7.0F, 10.0F, new Dilation(0.1F)), ModelTransform.origin(0.5F, 0.3878F, -0.4027F));
        ModelPartData tail = body_tail.addChild("tail", ModelPartBuilder.create().uv(22, 45).cuboid(-2.5F, -2.0F, -0.5F, 5.0F, 4.0F, 13.0F, new Dilation(0.0F)), ModelTransform.origin(-0.5F, 0.0F, 5.5F));
        ModelPartData left_wing = body.addChild("left_wing", ModelPartBuilder.create().uv(0, 44).cuboid(0.044F, -0.0512F, -0.0606F, 1.0F, 5.0F, 9.0F, new Dilation(0.0F)), ModelTransform.of(3.0F, -2.9319F, -3.8658F, -0.0132F, -0.0395F, 0.0101F));
        ModelPartData left_outer_wing = left_wing.addChild("left_outer_wing", ModelPartBuilder.create().uv(16, 11).cuboid(0.0F, -8.5F, -8.0F, 0.0F, 15.0F, 18.0F, new Dilation(0.0F)), ModelTransform.origin(0.544F, 2.4488F, 8.9394F));
        ModelPartData right_wing = body.addChild("right_wing", ModelPartBuilder.create().uv(0, 44).mirrored().cuboid(-1.044F, -0.0512F, -0.0606F, 1.0F, 5.0F, 9.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-3.0F, -2.9319F, -3.8658F, -0.0132F, 0.0395F, -0.0101F));
        ModelPartData right_outer_wing = right_wing.addChild("right_outer_wing", ModelPartBuilder.create().uv(16, 11).mirrored().cuboid(0.0F, -8.5F, -8.0F, 0.0F, 15.0F, 18.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.origin(-0.544F, 2.4488F, 8.9394F));
        ModelPartData head = body.addChild("head", ModelPartBuilder.create().uv(46, 0).cuboid(-2.0F, -5.5F, -3.0F, 4.0F, 7.0F, 5.0F, new Dilation(0.0F)).uv(11, 2).cuboid(-1.0F, -3.5F, -8.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F)).uv(17, 0).cuboid(-1.0F, -5.5F, -8.0F, 2.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -0.3319F, -4.2658F, 0.2182F, 0.0F, 0.0F));
        ModelPartData beak = head.addChild("beak", ModelPartBuilder.create().uv(32, 1).cuboid(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.5F, -3.0F));
        return TexturedModelData.of(data, 64, 64);
    }
}
