package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.client.model.*;

public class DuckModel extends WaterfowlModel {
    public DuckModel(ModelPart root) {
        super(root, DuckAnimations.WALK, DuckAnimations.SWIM, DuckAnimations.DABBLE, DuckAnimations.EAT, DuckAnimations.PREEN, DuckAnimations.RUFFLE, DuckAnimations.ATTACK);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData parts = data.getRoot();
        ModelPartData root = parts.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.0F));
        ModelPartData body = root.addChild("body", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.5F, -2.5F, -3.5F, 5.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.5F, -1.5F));
        ModelPartData neck = body.addChild("neck", ModelPartBuilder.create()
                .uv(21, 4).cuboid(-1.5F, -1.0F, -1.0F, 3.0F, 1.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -2.5F, -2.0F));
        ModelPartData head = neck.addChild("head", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-1.0F, -1.0F, -3.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(9, 12).cuboid(-1.5F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F))
                .uv(23, 0).cuboid(-1.5F, -2.0F, 1.0F, 3.0F, 2.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -1.0F, -0.5F));
        ModelPartData tail = body.addChild("tail", ModelPartBuilder.create()
                .uv(0, 24).cuboid(-2.5F, 0.0F, 0.0F, 5.0F, 4.0F, 4.0F, new Dilation(-0.05F)), ModelTransform.origin(0.0F, -2.5F, 3.5F));
        ModelPartData left_wing = body.addChild("left_wing", ModelPartBuilder.create()
                .uv(16, 12).cuboid(0.0F, 0.0F, -1.0F, 1.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(2.5F, -2.5F, -2.5F));
        ModelPartData right_wing = body.addChild("right_wing", ModelPartBuilder.create()
                .uv(0, 12).cuboid(-1.0F, 0.0F, -1.0F, 1.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(-2.5F, -2.5F, -2.5F));
        ModelPartData left_leg = root.addChild("left_leg", ModelPartBuilder.create()
                .uv(3, 3).cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(14, 3).cuboid(-1.0F, 1.0F, -2.5F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(1.5F, -1.0F, -0.5F));
        ModelPartData right_leg = root.addChild("right_leg", ModelPartBuilder.create()
                .uv(0, 2).cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(14, 0).cuboid(-2.0F, 1.0F, -2.5F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(-1.5F, -1.0F, -0.5F));
        return TexturedModelData.of(data, 32, 32);
    }
}
