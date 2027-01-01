package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.client.model.*;

public class ThrushModel extends PerchingBirdModel {
    public ThrushModel(ModelPart root) {
        super(root, ThrushAnimations.IDLE, ThrushAnimations.HOP, ThrushAnimations.FLY, 2.5F);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData parts = data.getRoot();
        ModelPartData root = parts.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(-2.0F, 24.0F, 1.0F));
        ModelPartData right_leg = root.addChild("right_leg", ModelPartBuilder.create().uv(0, 28).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, new Dilation(0.0F)).uv(0, 35).cuboid(-2.5F, 2.0F, -3.5F, 4.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(0.5F, -5.0F, 0.5F));
        ModelPartData left_leg = root.addChild("left_leg", ModelPartBuilder.create().uv(0, 28).mirrored().cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, new Dilation(0.0F)).mirrored(false).uv(0, 35).mirrored().cuboid(-1.5F, 2.0F, -3.5F, 4.0F, 3.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.origin(3.5F, -5.0F, 0.5F));
        ModelPartData body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.of(2.0F, -9.2F, 0.3F, -0.3491F, 0.0F, 0.0F));
        ModelPartData body_tail = body.addChild("body_tail", ModelPartBuilder.create().uv(0, 9).cuboid(-3.5F, -3.0F, -5.0F, 6.0F, 7.0F, 10.0F, new Dilation(0.3F)), ModelTransform.origin(0.5F, 0.3878F, -0.4027F));
        ModelPartData tail = body_tail.addChild("tail", ModelPartBuilder.create().uv(22, 45).cuboid(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 13.0F, new Dilation(-0.4F)), ModelTransform.origin(-0.5F, 0.0F, 5.5F));
        ModelPartData left_wing = body.addChild("left_wing", ModelPartBuilder.create().uv(0, 44).cuboid(0.044F, -0.0512F, -0.0606F, 1.0F, 5.0F, 9.0F, new Dilation(0.0F)), ModelTransform.of(3.0F, -2.9319F, -3.8658F, 0.14F, -0.0395F, 0.0101F));
        ModelPartData left_outer_wing = left_wing.addChild("left_outer_wing", ModelPartBuilder.create().uv(16, 11).cuboid(0.0F, -8.5F, -8.0F, 0.0F, 15.0F, 18.0F, new Dilation(0.0F)), ModelTransform.origin(0.544F, 2.4488F, 8.9394F));
        ModelPartData right_wing = body.addChild("right_wing", ModelPartBuilder.create().uv(0, 44).mirrored().cuboid(-1.044F, -0.0512F, -0.0606F, 1.0F, 5.0F, 9.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-3.0F, -2.9319F, -3.8658F, 0.14F, 0.0395F, -0.0101F));
        ModelPartData right_outer_wing = right_wing.addChild("right_outer_wing", ModelPartBuilder.create().uv(16, 11).mirrored().cuboid(0.0F, -8.5F, -8.0F, 0.0F, 15.0F, 18.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.origin(-0.544F, 2.4488F, 8.9394F));
        ModelPartData head = body.addChild("head", ModelPartBuilder.create().uv(46, 0).cuboid(-2.0F, -5.5F, -3.0F, 4.0F, 7.0F, 5.0F, new Dilation(0.4F)).uv(17, 0).cuboid(-1.0F, -4.6F, -6.4F, 2.0F, 2.0F, 5.0F, new Dilation(-0.4F)), ModelTransform.of(0.0F, -0.8F, -3.6F, 0.3054F, 0.0F, 0.0F));
        ModelPartData beak = head.addChild("beak", ModelPartBuilder.create().uv(32, 1).cuboid(-1.0F, -0.4F, -3.0F, 2.0F, 1.0F, 4.0F, new Dilation(-0.3F)), ModelTransform.origin(0.0F, -2.9F, -2.9F));
        return TexturedModelData.of(data, 64, 64);
    }
}
