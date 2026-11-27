package net.sevenstars.middleearth.features.npcs.renderer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.client.RenderUtil;
import net.sevenstars.middleearth.client.TexturedRenderLayersME;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.registries.AtlasesME;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;

// The body is several textures from the character atlas on one model
@Environment(EnvType.CLIENT)
public class NpcBodyFeatureRenderer extends FeatureRenderer<NpcEntityRenderState, BipedEntityModel<NpcEntityRenderState>> {
    private final SpriteAtlasTexture atlas = AtlasesME.getAtlasFromPath(TexturedRenderLayersME.CHARACTER_ATLAS_TEXTURES);

    public NpcBodyFeatureRenderer(FeatureRendererContext<NpcEntityRenderState, BipedEntityModel<NpcEntityRenderState>> context) {
        super(context);
    }

    @Override
    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, NpcEntityRenderState state, float limbAngle, float limbDistance) {
        RenderLayer layer = TexturedRenderLayersME.getCharacterTexturesRenderLayer();
        draw(matrices, queue, light, state, layer, NpcRenderedPart.BODY);
        draw(matrices, queue, light, state, layer, NpcRenderedPart.HEAD);
        if(!state.blinking)
            draw(matrices, queue, light, state, layer, NpcRenderedPart.EYE);
        draw(matrices, queue, light, state, layer, NpcRenderedPart.EYEBROW);
        draw(matrices, queue, light, state, layer, NpcRenderedPart.SCAR);
        draw(matrices, queue, light, state, layer, NpcRenderedPart.BEARD);
        boolean dressed = state.parts.containsKey(NpcRenderedPart.CLOTHING_BASE) || state.parts.containsKey(NpcRenderedPart.CLOTHING_OVER) || state.parts.containsKey(NpcRenderedPart.CLOTHING_EXTRA);
        if(!dressed && !state.simplified)
            draw(matrices, queue, light, state, layer, MiddleEarth.appendPrefix(CharacterClothesRegistryME.Base.THONG_BROWN, AtlasesME.CLOTHES_BASE_PREFIX));
        draw(matrices, queue, light, state, layer, NpcRenderedPart.CLOTHING_BASE);
        draw(matrices, queue, light, state, layer, NpcRenderedPart.CLOTHING_OVER);
        draw(matrices, queue, light, state, layer, NpcRenderedPart.CLOTHING_EXTRA);
        draw(matrices, queue, light, state, layer, NpcRenderedPart.HAIR);
        if(!state.blinking && state.emissiveEyes)
            draw(matrices, queue, light, state, TexturedRenderLayersME.getCharacterTexturesEmissiveRenderLayer(), NpcRenderedPart.EYE_EMISSIVE);
    }

    private void draw(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, NpcEntityRenderState state, RenderLayer layer, NpcRenderedPart part) {
        draw(matrices, queue, light, state, layer, state.id(part));
    }

    private void draw(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, NpcEntityRenderState state, RenderLayer layer, Identifier id) {
        if(id != null)
            RenderUtil.renderAtlasTexture(atlas, getContextModel(), state, matrices, queue, layer, id, light, LivingEntityRenderer.getOverlay(state, 0f));
    }
}
