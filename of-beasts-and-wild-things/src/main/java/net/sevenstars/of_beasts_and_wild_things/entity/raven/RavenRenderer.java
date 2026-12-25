package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;
import net.sevenstars.of_beasts_and_wild_things.entity.model.EntityModelLayersWT;

import java.util.function.BiConsumer;

// The thrush of Erebor uses the raven's model too, smaller and with its own feathers
public class RavenRenderer<T extends FlyingBirdEntity> extends MobEntityRenderer<T, RavenRenderState, RavenModel> {
    private static final Identifier THRUSH = OfBeastsAndWildThings.id("textures/entity/thrush/thrush.png");
    private final BiConsumer<T, RavenRenderState> look;
    private final float scale;

    private RavenRenderer(EntityRendererFactory.Context context, BiConsumer<T, RavenRenderState> look, float scale) {
        super(context, new RavenModel(context.getPart(EntityModelLayersWT.RAVEN)), scale / 2);
        this.look = look;
        this.scale = scale;
    }

    public static RavenRenderer<RavenEntity> raven(EntityRendererFactory.Context context) {
        return new RavenRenderer<>(context, (raven, state) -> {
            state.texture = raven.getVariant().texture;
            state.hopState.copyFrom(raven.hopState);
        }, 0.4F);
    }

    public static RavenRenderer<ThrushEntity> thrush(EntityRendererFactory.Context context) {
        return new RavenRenderer<>(context, (thrush, state) -> state.texture = THRUSH, 0.25F);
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
    public void updateRenderState(T bird, RavenRenderState state, float tickProgress) {
        super.updateRenderState(bird, state, tickProgress);
        look.accept(bird, state);
        state.flying = bird.isInAir();
    }

    @Override
    protected void scale(RavenRenderState state, MatrixStack matrices) {
        matrices.scale(scale, scale, scale);
    }
}
