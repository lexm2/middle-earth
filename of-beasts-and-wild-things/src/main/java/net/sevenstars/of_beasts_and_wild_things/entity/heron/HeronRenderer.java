package net.sevenstars.of_beasts_and_wild_things.entity.heron;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;
import net.sevenstars.of_beasts_and_wild_things.entity.model.EntityModelLayersWT;

public class HeronRenderer extends MobEntityRenderer<HeronEntity, HeronRenderState, HeronModel> {
    private static final Identifier TEXTURE = OfBeastsAndWildThings.id("textures/entity/heron/heron.png");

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
        state.wingOpen = heron.wings.getValue(tickProgress);
        // spread out, so neighbouring ids don't strike together
        state.seed = Math.floorMod(heron.getId() * 37, HeronModel.STRIKE_PERIOD);
    }
}
