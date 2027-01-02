package net.sevenstars.middleearth.features.watchstone.client;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.client.RenderUtil;

// Carved face, glowing eyes and cracks
class WatchStoneDetails extends FeatureRenderer<WatchStoneRenderState, WatchStoneModel> {
    private static final Identifier FACE = MiddleEarth.id("textures/entity/watch_stone/face.png");
    // The eyes of an angry Drúadan glowed red
    private static final Identifier EYES = MiddleEarth.id("textures/entity/watch_stone/eyes.png");

    // The later stages look like gravel on a whole body
    private static final int CRACKS = 6;

    private final WatchStoneModel face;

    WatchStoneDetails(FeatureRendererContext<WatchStoneRenderState, WatchStoneModel> context, WatchStoneModel face) {
        super(context);
        this.face = face;
    }

    @Override
    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, WatchStoneRenderState state, float limbAngle, float limbDistance) {
        WatchStoneModel figure = getContextModel();
        // The creature's renderer knows no mining cracks
        if(state.crumblingOverlay != null)
            queue.submitModel(figure, state, matrices, figure.getLayer(state.texture), light, OverlayTexture.DEFAULT_UV, 0, state.crumblingOverlay);
        if(!state.hasFace)
            return;
        int crack = (int)Math.ceil(state.wear * CRACKS) - 1;
        if(crack >= 0)
            RenderUtil.renderModel(figure, state, matrices, queue, ModelBaker.BLOCK_DESTRUCTION_RENDER_LAYERS.get(crack), light, OverlayTexture.DEFAULT_UV, null);
        RenderUtil.renderTranslucentTexture(face, state, matrices, queue, FACE, light, OverlayTexture.DEFAULT_UV);
        if(state.openEyes)
            RenderUtil.renderModel(face, state, matrices, queue, RenderLayers.eyes(EYES), light, OverlayTexture.DEFAULT_UV, null);
    }
}
