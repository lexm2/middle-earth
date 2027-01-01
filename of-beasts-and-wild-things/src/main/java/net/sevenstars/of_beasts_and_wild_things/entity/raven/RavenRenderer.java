package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;
import net.sevenstars.of_beasts_and_wild_things.entity.model.EntityModelLayersWT;

public class RavenRenderer extends MobEntityRenderer<FlyingBirdEntity, RavenRenderState, PerchingBirdModel> {
    private static final Identifier THRUSH = OfBeastsAndWildThings.id("textures/entity/thrush/thrush.png");
    private final float scale;

    private RavenRenderer(EntityRendererFactory.Context context, PerchingBirdModel model, float scale) {
        super(context, model, scale / 2);
        this.scale = scale;
    }

    public static RavenRenderer raven(EntityRendererFactory.Context context) {
        return new RavenRenderer(context, new RavenModel(context.getPart(EntityModelLayersWT.RAVEN)), 0.55F);
    }

    public static RavenRenderer thrush(EntityRendererFactory.Context context) {
        return new RavenRenderer(context, new ThrushModel(context.getPart(EntityModelLayersWT.THRUSH)), 0.4F);
    }

    @Override
    public Identifier getTexture(RavenRenderState state) {
        return state.texture;
    }

    @Override
    public RavenRenderState createRenderState() {
        return new RavenRenderState();
    }

    @Override
    public void updateRenderState(FlyingBirdEntity bird, RavenRenderState state, float tickProgress) {
        super.updateRenderState(bird, state, tickProgress);
        if (bird instanceof RavenEntity raven) {
            state.texture = raven.getVariant().texture;
            state.hopState.copyFrom(raven.hopState);
        } else state.texture = THRUSH;
        state.wingOpen = bird.wings.getValue(tickProgress);
    }

    @Override
    protected void scale(RavenRenderState state, MatrixStack matrices) {
        matrices.scale(scale, scale, scale);
    }
}
