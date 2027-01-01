package net.sevenstars.of_beasts_and_wild_things.entity.heron;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;

public class HeronModel extends EntityModel<HeronRenderState> {
    static final int STRIKE_PERIOD = 400;
    private final ModelPart leftTip, rightTip, head;
    private final Animation idle, walk, strike, fly;

    public HeronModel(ModelPart root) {
        super(root);
        ModelPart body = root.getChild("root").getChild("body");
        leftTip = body.getChild("left_wing").getChild("left_tip");
        rightTip = body.getChild("right_wing").getChild("right_tip");
        head = body.getChild("neck").getChild("upper_neck").getChild("head");
        idle = HeronAnimations.IDLE.createAnimation(root);
        walk = HeronAnimations.WALK.createAnimation(root);
        strike = HeronAnimations.STRIKE.createAnimation(root);
        fly = HeronAnimations.FLY.createAnimation(root);
    }

    @Override
    public void setAngles(HeronRenderState state) {
        super.setAngles(state);
        float ground = 1.0F - state.wingOpen;
        long time = (long) (state.age * 50.0F);
        head.yaw += state.relativeHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        head.pitch += state.pitch * MathHelper.RADIANS_PER_DEGREE * 0.5F * ground;

        idle.apply(time, ground);
        walk.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude * ground, 1.6F, 1.0F);
        // a strike at the water: every ~20 s per bird
        float strikeAge = (state.age + state.seed) % STRIKE_PERIOD;
        if (state.touchingWater && strikeAge < HeronAnimations.STRIKE.lengthInSeconds() * 20.0F) strike.apply((long) (strikeAge * 50.0F), ground);
        // the rest pose has the wings folded, so taking off and landing blend into the flight pose
        fly.apply(time, state.wingOpen);
        // folded, the tips would stick out below the wings
        leftTip.visible = rightTip.visible = state.wingOpen > 0.5F;
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData parts = data.getRoot();
        ModelPartData root = parts.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.0F));
        ModelPartData left_leg = root.addChild("left_leg", ModelPartBuilder.create().uv(34, 0).cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 15.0F, 1.0F, new Dilation(0.0F)).uv(50, 51).cuboid(-1.0F, 15.0F, -2.5F, 2.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-1.5F, -15.0F, 1.0F));
        ModelPartData right_leg = root.addChild("right_leg", ModelPartBuilder.create().uv(38, 0).cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 15.0F, 1.0F, new Dilation(0.0F)).uv(0, 58).cuboid(-1.0F, 15.0F, -2.5F, 2.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(1.5F, -15.0F, 1.0F));
        ModelPartData body = root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 11.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -17.0F, 1.0F, 0.2094F, 0.0F, 0.0F));
        ModelPartData tail = body.addChild("tail", ModelPartBuilder.create().uv(28, 51).cuboid(-2.0F, 0.0F, 0.0F, 4.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 6.0F));
        ModelPartData left_wing = body.addChild("left_wing", ModelPartBuilder.create().uv(0, 17).cuboid(-10.0F, 0.0F, 0.0F, 10.0F, 0.0F, 9.0F, new Dilation(0.0F)), ModelTransform.of(-3.6F, -2.5F, -3.0F, 0.0F, 1.5708F, 1.5708F));
        ModelPartData left_tip = left_wing.addChild("left_tip", ModelPartBuilder.create().uv(0, 35).cuboid(-11.0F, 0.0F, 0.0F, 11.0F, 0.0F, 8.0F, new Dilation(0.0F)), ModelTransform.origin(-10.0F, 0.0F, 0.0F));
        ModelPartData right_wing = body.addChild("right_wing", ModelPartBuilder.create().uv(0, 26).cuboid(0.0F, 0.0F, 0.0F, 10.0F, 0.0F, 9.0F, new Dilation(0.0F)), ModelTransform.of(3.6F, -2.5F, -3.0F, 0.0F, -1.5708F, -1.5708F));
        ModelPartData right_tip = right_wing.addChild("right_tip", ModelPartBuilder.create().uv(0, 43).cuboid(0.0F, 0.0F, 0.0F, 11.0F, 0.0F, 8.0F, new Dilation(0.0F)), ModelTransform.origin(10.0F, 0.0F, 0.0F));
        ModelPartData neck = body.addChild("neck", ModelPartBuilder.create().uv(38, 43).cuboid(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -2.0F, -4.0F, -0.3491F, 0.0F, 0.0F));
        ModelPartData upper_neck = neck.addChild("upper_neck", ModelPartBuilder.create().uv(46, 43).cuboid(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -6.0F, 0.0F, 0.5236F, 0.0F, 0.0F));
        ModelPartData head = upper_neck.addChild("head", ModelPartBuilder.create().uv(0, 51).cuboid(-1.5F, -2.5F, -3.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F)).uv(42, 51).cuboid(0.0F, -2.0F, 1.0F, 0.0F, 1.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -5.0F, 0.0F, -0.1745F, 0.0F, 0.0F));
        ModelPartData bill = head.addChild("bill", ModelPartBuilder.create().uv(14, 51).cuboid(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -0.5F, -3.0F));
        return TexturedModelData.of(data, 64, 64);
    }
}
