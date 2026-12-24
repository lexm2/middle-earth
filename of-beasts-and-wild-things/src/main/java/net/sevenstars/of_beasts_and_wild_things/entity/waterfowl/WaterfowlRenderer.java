package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Identifier;
import net.sevenstars.of_beasts_and_wild_things.entity.model.EntityModelLayersWT;

// Babies are the adult model at half size with the adult skin
@Environment(EnvType.CLIENT)
public class WaterfowlRenderer extends MobEntityRenderer<WaterfowlEntity, WaterfowlRenderState, WaterfowlModel> {
    // how deep a bird sits when it rests on the water, in pixels
    private static final float SUBMERGED = 6.2F;
    private final float waterline;

    // waterline: how far up the model the water should reach, in pixels
    private WaterfowlRenderer(EntityRendererFactory.Context context, EntityModelLayer layer, float shadow, float waterline) {
        super(context, new WaterfowlModel(context.getPart(layer)), shadow);
        this.waterline = waterline;
    }

    public static WaterfowlRenderer duck(EntityRendererFactory.Context context) {
        return new WaterfowlRenderer(context, EntityModelLayersWT.DUCK, 0.3F, 2.5F);
    }

    public static WaterfowlRenderer goose(EntityRendererFactory.Context context) {
        return new WaterfowlRenderer(context, EntityModelLayersWT.GOOSE, 0.4F, 4.5F);
    }

    @Override
    public Identifier getTexture(WaterfowlRenderState state) {
        return state.variant.texture;
    }

    // ageScale is set but never applied by LivingEntityRenderer; there is no separate baby model to do it
    @Override
    protected void scale(WaterfowlRenderState state, MatrixStack matrices) {
        matrices.scale(state.ageScale, state.ageScale, state.ageScale);
    }

    @Override
    public WaterfowlRenderState createRenderState() {
        return new WaterfowlRenderState();
    }

    @Override
    public void updateRenderState(WaterfowlEntity bird, WaterfowlRenderState state, float tickProgress) {
        super.updateRenderState(bird, state, tickProgress);
        state.variant = bird.getVariant();
        state.swimState.copyFrom(bird.swimState);
        state.idleState.copyFrom(bird.idleState);
        state.idleAction = bird.getIdleAction();
        state.attackState.copyFrom(bird.attackState);
        float submerged = Math.min((float) bird.getFluidHeight(FluidTags.WATER) * 16.0F, SUBMERGED);
        state.raise = Math.max(submerged / state.ageScale - waterline, 0.0F);
    }
}
