package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sevenstars.of_beasts_and_wild_things.entity.model.EntityModelLayersWT;

// Babies are the adult model at half size with the adult skin
public class WaterfowlRenderer extends MobEntityRenderer<WaterfowlEntity, WaterfowlRenderState, WaterfowlModel> {
    private WaterfowlRenderer(EntityRendererFactory.Context context, WaterfowlModel model, float shadow) {
        super(context, model, shadow);
    }

    public static WaterfowlRenderer duck(EntityRendererFactory.Context context) {
        return new WaterfowlRenderer(context, new DuckModel(context.getPart(EntityModelLayersWT.DUCK)), 0.3F);
    }

    public static WaterfowlRenderer goose(EntityRendererFactory.Context context) {
        return new WaterfowlRenderer(context, new GooseModel(context.getPart(EntityModelLayersWT.GOOSE)), 0.4F);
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
        state.afloat = bird.afloat.getValue(tickProgress);
        state.calm = bird.calm.getValue(tickProgress);
        state.looking = bird.looking.getValue(tickProgress);
        state.eatState.copyFrom(bird.eatState);
        state.dabbleState.copyFrom(bird.dabbleState);
        state.preenState.copyFrom(bird.preenState);
        state.ruffleState.copyFrom(bird.ruffleState);
        state.attackState.copyFrom(bird.attackState);
    }
}
