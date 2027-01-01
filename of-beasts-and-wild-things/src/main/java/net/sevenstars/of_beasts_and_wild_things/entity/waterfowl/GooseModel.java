package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.client.model.*;

public class GooseModel extends WaterfowlModel {
    public GooseModel(ModelPart root) {
        super(root, GooseAnimations.WALK, GooseAnimations.SWIM, GooseAnimations.DABBLE, GooseAnimations.EAT, GooseAnimations.PREEN, GooseAnimations.RUFFLE, GooseAnimations.ATTACK);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData parts = data.getRoot();
        ModelPartData root = parts.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.0F));
        ModelPartData body = root.addChild("body", ModelPartBuilder.create()
                .uv(1, 1).cuboid(-2.5F, -2.5F, -3.5F, 5.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -5.5F, -1.5F));
        ModelPartData lower_neck = body.addChild("lower_neck", ModelPartBuilder.create()
                .uv(1, 27).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 2.0F, new Dilation(0.0F))
                .uv(11, 24).cuboid(-1.0F, -1.0F, -2.0F, 2.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -2.5F, -2.5F));
        ModelPartData upper_neck = lower_neck.addChild("upper_neck", ModelPartBuilder.create()
                .uv(1, 24).cuboid(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -2.0F, 0.0F));
        ModelPartData head = upper_neck.addChild("head", ModelPartBuilder.create()
                .uv(18, 24).cuboid(-1.0F, -1.0F, -4.0F, 2.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(-1, 12).cuboid(-1.0F, -2.0F, -3.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(11, 13).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.0F, 0.0F));
        ModelPartData tail = body.addChild("tail", ModelPartBuilder.create()
                .uv(25, 11).cuboid(-2.5F, 0.0F, 0.0F, 5.0F, 4.0F, 4.0F, new Dilation(-0.05F)), ModelTransform.origin(0.0F, -2.5F, 2.5F));
        ModelPartData left_wing = body.addChild("left_wing", ModelPartBuilder.create()
                .uv(16, 12).cuboid(0.0F, 0.0F, -1.0F, 1.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(2.5F, -2.5F, -2.5F));
        ModelPartData right_wing = body.addChild("right_wing", ModelPartBuilder.create()
                .uv(0, 12).cuboid(-1.0F, 0.0F, -1.0F, 1.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(-2.5F, -2.5F, -2.5F));
        ModelPartData left_leg = root.addChild("left_leg", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(1.5F, -3.0F, -0.5F));
        ModelPartData left_foot = left_leg.addChild("left_foot", ModelPartBuilder.create()
                .uv(21, 6).cuboid(-1.5F, 0.0F, -2.5F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 3.0F, 0.0F));
        ModelPartData right_leg = root.addChild("right_leg", ModelPartBuilder.create()
                .uv(3, 3).cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(-1.5F, -3.0F, -0.5F));
        ModelPartData right_foot = right_leg.addChild("right_foot", ModelPartBuilder.create()
                .uv(21, 9).cuboid(-1.5F, 0.0F, -2.5F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 3.0F, 0.0F));
        return TexturedModelData.of(data, 64, 64);
    }
}
