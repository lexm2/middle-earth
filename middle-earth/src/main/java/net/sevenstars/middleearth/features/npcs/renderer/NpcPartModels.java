package net.sevenstars.middleearth.features.npcs.renderer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;

// Each is a bare biped skeleton with cuboids on one part, so the biped model poses it like the body
@Environment(EnvType.CLIENT)
public final class NpcPartModels {
    private NpcPartModels() {
    }

    public static TexturedModelData hair() {
        ModelPartBuilder head = ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.0f, 0.0f, -4.0f, 8, 11, 8, Dilation.NONE)
                .uv(32, 0).cuboid(-4.0f, 1.0f, -4.0f, 8, 11, 8, Dilation.NONE.add(0.5f))
                .uv(37, 37).cuboid(-6.5f, -3.5f, -4.1f, 14.0f, 25.0f, -0.5f, Dilation.NONE.add(0.25f));
        return TexturedModelData.of(skeleton(head, ModelPartBuilder.create(), ModelPartBuilder.create()), 64, 64);
    }

    public static TexturedModelData ear() {
        ModelData data = skeleton(ModelPartBuilder.create(), ModelPartBuilder.create(), ModelPartBuilder.create());
        ModelPartData head = data.getRoot().getChild("head");
        head.addChild("ear_right", ModelPartBuilder.create().uv(0, 6).cuboid(3.5f, -8.0f, 2.0f, 7.0f, 6.0f, 0.0f),
                ModelTransform.rotation(0.0f, (float) Math.toRadians(-160), 0.0f));
        head.addChild("ear_left", ModelPartBuilder.create().uv(0, 6).cuboid(3.5f, -8.0f, -2.0f, 7.0f, 6.0f, 0.0f),
                ModelTransform.rotation(0.0f, (float) Math.toRadians(-20), 0.0f));
        return TexturedModelData.of(data, 16, 16);
    }

    // The four shapes overlap on one head; the texture only has pixels on the one the race uses
    public static TexturedModelData nose() {
        ModelPartBuilder head = ModelPartBuilder.create()
                .uv(0, 2).cuboid(-1.0f, -4.0f, -4.5f, 2, 2, 1)
                .uv(0, 6).cuboid(-1.0f, -4.0f, -6.0f, 2, 4, 2)
                .uv(11, 0).cuboid(-2.0f, -6.0f, -5.0f, 4, 3, 1)
                .uv(11, 5).cuboid(-2.0f, -5.0f, -5.0f, 4, 3, 1);
        return TexturedModelData.of(skeleton(head, ModelPartBuilder.create(), ModelPartBuilder.create()), 32, 32);
    }

    public static TexturedModelData feet() {
        ModelPartBuilder rightLeg = ModelPartBuilder.create().uv(0, 4).mirrored().cuboid(-2.0f, 10.0f, -4.0f, 4, 2, 2);
        ModelPartBuilder leftLeg = ModelPartBuilder.create().uv(0, 4).cuboid(-2.0f, 10.0f, -4.0f, 4, 2, 2);
        return TexturedModelData.of(skeleton(ModelPartBuilder.create(), rightLeg, leftLeg), 16, 16);
    }

    private static ModelData skeleton(ModelPartBuilder head, ModelPartBuilder rightLeg, ModelPartBuilder leftLeg) {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", head, ModelTransform.NONE).addChild("hat", ModelPartBuilder.create(), ModelTransform.NONE);
        root.addChild("body", ModelPartBuilder.create(), ModelTransform.NONE);
        root.addChild("right_arm", ModelPartBuilder.create(), ModelTransform.origin(-5.0f, 2.0f, 0.0f));
        root.addChild("left_arm", ModelPartBuilder.create(), ModelTransform.origin(5.0f, 2.0f, 0.0f));
        root.addChild("right_leg", rightLeg, ModelTransform.origin(-1.9f, 12.0f, 0.0f));
        root.addChild("left_leg", leftLeg, ModelTransform.origin(1.9f, 12.0f, 0.0f));
        return data;
    }
}
