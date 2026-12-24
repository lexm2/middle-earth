package net.sevenstars.of_beasts_and_wild_things.entity.heron;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;

public class HeronModel extends EntityModel<HeronRenderState> {
    static final int STRIKE_PERIOD = 400;
    private final ModelPart leftLeg, rightLeg, body, leftWing, leftTip, rightWing, rightTip, neck, upperNeck, head;

    public HeronModel(ModelPart root) {
        super(root);
        ModelPart r = root.getChild("root");
        leftLeg = r.getChild("left_leg");
        rightLeg = r.getChild("right_leg");
        body = r.getChild("body");
        leftWing = body.getChild("left_wing");
        leftTip = leftWing.getChild("left_tip");
        rightWing = body.getChild("right_wing");
        rightTip = rightWing.getChild("right_tip");
        neck = body.getChild("neck");
        upperNeck = neck.getChild("upper_neck");
        head = upperNeck.getChild("head");
    }

    @Override
    public void setAngles(HeronRenderState state) {
        super.setAngles(state);
        float age = state.age, wingOpen = state.wingOpen, ground = 1.0F - wingOpen;
        float swing = state.limbSwingAnimationProgress, amount = Math.min(state.limbSwingAmplitude, 1.0F);
        head.yaw += state.relativeHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        head.pitch += state.pitch * MathHelper.RADIANS_PER_DEGREE * 0.5F;

        leftLeg.pitch += MathHelper.cos(swing * 0.5F) * 0.5F * amount * ground;
        rightLeg.pitch += MathHelper.cos(swing * 0.5F + MathHelper.PI) * 0.5F * amount * ground;
        neck.pitch += MathHelper.sin(age * 0.05F) * 0.05F * ground;
        // a strike at the water: every ~20 s per bird, lasting about 1 s
        float t = (age + state.seed) % STRIKE_PERIOD;
        if (t < 20.0F && state.touchingWater) {
            float s = MathHelper.sin(t / 20.0F * MathHelper.PI);
            neck.pitch += s * 0.9F;
            upperNeck.pitch += s * 0.4F;
        }

        float beat = MathHelper.sin(age * 0.35F);
        spreadWings(wingOpen, 0.15F + beat * 0.55F, MathHelper.sin(age * 0.35F - 0.8F) * 0.35F);
        // the neck folds back into an S and the legs trail behind
        blendPitch(body, wingOpen, 0.0F);
        blendPitch(leftLeg, wingOpen, 75.0F);
        blendPitch(rightLeg, wingOpen, 75.0F);
        blendPitch(neck, wingOpen, -60.0F);
        blendPitch(upperNeck, wingOpen, 100.0F);
        blendPitch(head, wingOpen, -40.0F);
        body.originY += beat * 0.4F * wingOpen;   // the body lifts a little on each downbeat
    }

    // the model's rest pose has the wings folded, so flight blends from the rest angles to the flight angles
    private static void blendPitch(ModelPart part, float wingOpen, float degrees) {
        part.pitch = MathHelper.lerp(wingOpen, part.pitch, degrees * MathHelper.RADIANS_PER_DEGREE);
    }

    // flap and tipLag in radians; the tips only show once the wings are mostly open
    private void spreadWings(float wingOpen, float flap, float tipLag) {
        leftWing.yaw = MathHelper.lerp(wingOpen, leftWing.yaw, 0.0F);
        rightWing.yaw = MathHelper.lerp(wingOpen, rightWing.yaw, 0.0F);
        leftWing.roll = MathHelper.lerp(wingOpen, leftWing.roll, -flap * wingOpen);
        rightWing.roll = MathHelper.lerp(wingOpen, rightWing.roll, flap * wingOpen);
        leftTip.roll = -tipLag * wingOpen;
        rightTip.roll = tipLag * wingOpen;
        leftTip.visible = rightTip.visible = wingOpen > 0.5F;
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
