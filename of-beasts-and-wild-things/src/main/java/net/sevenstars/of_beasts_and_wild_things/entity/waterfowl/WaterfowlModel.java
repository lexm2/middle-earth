package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;
import net.sevenstars.of_beasts_and_wild_things.entity.swan.SwanEntityAnimations;

// The duck and goose share one rig with the swan's bone names, so the swan's clips drive them too
@Environment(EnvType.CLIENT)
public class WaterfowlModel extends EntityModel<WaterfowlRenderState> {
    private final ModelPart root, head;
    private final Animation walk, swim, dabble, eat, preen, ruffle, attack;

    public WaterfowlModel(ModelPart part) {
        super(part);
        root = part.getChild("root");
        head = root.getChild("body").getChild("head_and_neck");
        walk = SwanEntityAnimations.WALK.createAnimation(part);
        swim = SwanEntityAnimations.SWIM.createAnimation(part);
        dabble = SwanEntityAnimations.EATING_IN_WATER.createAnimation(part);
        eat = SwanEntityAnimations.EATING.createAnimation(part);
        preen = WaterfowlAnimations.PREEN.createAnimation(part);
        ruffle = SwanEntityAnimations.RUFFLE_WING.createAnimation(part);
        attack = SwanEntityAnimations.ATTACK.createAnimation(part);
    }

    @Override
    public void setAngles(WaterfowlRenderState state) {
        super.setAngles(state);
        root.originY -= state.raise;
        boolean dabbling = state.idleAction == WaterfowlEntity.IdleAction.DABBLE && state.idleState.isRunning();
        // the dabble clip paddles too, so it replaces the swimming
        if (dabbling) dabble.apply(state.idleState, state.age);
        else if (state.swimState.isRunning()) swim.apply(state.swimState, state.age);
        else walk.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude, 6.0F, 1.5F);
        switch (state.idleAction) {
            case EAT -> eat.apply(state.idleState, state.age);
            case PREEN -> preen.apply(state.idleState, state.age);
            case RUFFLE -> ruffle.apply(state.idleState, state.age);
            case DABBLE -> { }
        }
        // sped up to end with the 20 ticks between two bites
        attack.apply(state.attackState, state.age, 1.25F);
        head.yaw += MathHelper.clamp(state.relativeHeadYaw, -40F, 40F) * MathHelper.RADIANS_PER_DEGREE;
        head.pitch += MathHelper.clamp(state.pitch, -25F, 25F) * MathHelper.RADIANS_PER_DEGREE * 0.5F;
    }

    public static TexturedModelData duck() {
        ModelData data = new ModelData();
        ModelPartData parts = data.getRoot();
        ModelPartData root = parts.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 26.0F, 0.0F));
        ModelPartData body = root.addChild("body", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.5F, -1.5F, -5.0F, 5.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(-0.5F, -6.5F, 0.0F));
        ModelPartData wing_left = body.addChild("wing_left", ModelPartBuilder.create(), ModelTransform.origin(4.0F, -0.75F, -4.5F));
        ModelPartData wing_left_inner = wing_left.addChild("wing_left_inner", ModelPartBuilder.create()
                .uv(16, 12).cuboid(-1.5F, -0.75F, -0.5F, 1.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        ModelPartData wing_right = body.addChild("wing_right", ModelPartBuilder.create(), ModelTransform.origin(-3.0F, -0.75F, -4.5F));
        ModelPartData wing_right_inner = wing_right.addChild("wing_right_inner", ModelPartBuilder.create()
                .uv(0, 12).cuboid(-0.5F, -0.75F, -0.5F, 1.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        ModelPartData head_and_neck = body.addChild("head_and_neck", ModelPartBuilder.create(), ModelTransform.origin(0.5F, -2.5F, -2.0F));
        ModelPartData neck = head_and_neck.addChild("neck", ModelPartBuilder.create()
                .uv(21, 4).cuboid(-1.5F, 1.25F, -3.0F, 3.0F, 1.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(-0.5F, -1.25F, 1.0F));
        ModelPartData head = head_and_neck.addChild("head", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-1.0F, -1.0F, -7.5F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(9, 12).cuboid(-1.5F, -3.0F, -6.5F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F))
                .uv(23, 0).cuboid(-1.5F, -2.0F, -3.5F, 3.0F, 2.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(-0.5F, 0.0F, 2.5F));
        ModelPartData backtail = body.addChild("backtail", ModelPartBuilder.create()
                .uv(0, 24).cuboid(-2.5F, -0.25F, 0.75F, 5.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -1.25F, 1.25F));
        ModelPartData leg_left = root.addChild("leg_left", ModelPartBuilder.create()
                .uv(3, 3).cuboid(0.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(14, 3).cuboid(-0.5F, 1.0F, -2.5F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(1.0F, -3.0F, -0.5F));
        ModelPartData leg_right = root.addChild("leg_right", ModelPartBuilder.create()
                .uv(0, 2).cuboid(-1.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(14, 0).cuboid(-2.5F, 1.0F, -2.5F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, -3.0F, -0.5F));
        return TexturedModelData.of(data, 32, 32);
    }

    public static TexturedModelData goose() {
        ModelData data = new ModelData();
        ModelPartData parts = data.getRoot();
        ModelPartData root = parts.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 26.0F, 0.0F));
        ModelPartData body = root.addChild("body", ModelPartBuilder.create()
                .uv(1, 1).cuboid(-2.5F, -3.5F, -5.0F, 5.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.origin(-0.5F, -6.5F, 0.0F));
        ModelPartData wing_left = body.addChild("wing_left", ModelPartBuilder.create(), ModelTransform.origin(4.0F, -2.75F, -4.5F));
        ModelPartData wing_left_inner = wing_left.addChild("wing_left_inner", ModelPartBuilder.create()
                .uv(16, 12).cuboid(-1.5F, -0.75F, -0.5F, 1.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        ModelPartData wing_right = body.addChild("wing_right", ModelPartBuilder.create(), ModelTransform.origin(-3.0F, -2.75F, -4.5F));
        ModelPartData wing_right_inner = wing_right.addChild("wing_right_inner", ModelPartBuilder.create()
                .uv(0, 12).cuboid(-0.5F, -0.75F, -0.5F, 1.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        ModelPartData head_and_neck = body.addChild("head_and_neck", ModelPartBuilder.create(), ModelTransform.origin(0.5F, -2.5F, -2.0F));
        ModelPartData neck = head_and_neck.addChild("neck", ModelPartBuilder.create()
                .uv(1, 24).cuboid(-1.0F, -4.75F, -4.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F))
                .uv(11, 24).cuboid(-1.0F, -0.75F, -5.0F, 2.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(-0.5F, -1.25F, 1.0F));
        ModelPartData head = head_and_neck.addChild("head", ModelPartBuilder.create()
                .uv(18, 24).cuboid(-1.0F, -1.0F, -7.5F, 2.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(-1, 12).cuboid(-1.0F, -2.0F, -6.5F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(11, 13).cuboid(-1.0F, -2.0F, -5.5F, 2.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(-0.5F, -6.0F, 1.5F));
        ModelPartData backtail = body.addChild("backtail", ModelPartBuilder.create()
                .uv(25, 11).cuboid(-2.5F, -2.25F, -0.25F, 5.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -1.25F, 1.25F));
        ModelPartData leg_left = root.addChild("leg_left", ModelPartBuilder.create()
                .uv(0, 0).cuboid(0.0F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F))
                .uv(21, 6).cuboid(-1.0F, 1.0F, -2.5F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(1.0F, -3.0F, -0.5F));
        ModelPartData leg_right = root.addChild("leg_right", ModelPartBuilder.create()
                .uv(3, 3).cuboid(-1.0F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F))
                .uv(21, 9).cuboid(-2.0F, 1.0F, -2.5F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, -3.0F, -0.5F));
        return TexturedModelData.of(data, 64, 64);
    }
}
