package net.sevenstars.of_beasts_and_wild_things.entity.heron;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;
import net.sevenstars.of_beasts_and_wild_things.entity.model.EntityModelLayersWT;

public class HeronRenderer extends MobEntityRenderer<HeronEntity, HeronRenderState, HeronModel> {
    private static final Identifier TEXTURE = OfBeastsAndWildThings.id("textures/entity/heron/heron.png");
    private static final float SCALE = 0.9F;

    public HeronRenderer(EntityRendererFactory.Context context) {
        super(context, new HeronModel(context.getPart(EntityModelLayersWT.HERON)), 0.35F);
    }

    @Override
    public Identifier getTexture(HeronRenderState state) {
        return TEXTURE;
    }

    @Override
    public HeronRenderState createRenderState() {
        return new HeronRenderState();
    }

    @Override
    public void updateRenderState(HeronEntity heron, HeronRenderState state, float tickProgress) {
        super.updateRenderState(heron, state, tickProgress);
        state.open = heron.getWingOpen(tickProgress);
        state.seed = heron.getId() * 37;
    }

    @Override
    protected void scale(HeronRenderState state, MatrixStack matrices) {
        matrices.scale(SCALE, SCALE, SCALE);
    }
}
