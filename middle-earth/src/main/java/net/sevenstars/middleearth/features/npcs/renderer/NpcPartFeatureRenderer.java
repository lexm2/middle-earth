package net.sevenstars.middleearth.features.npcs.renderer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.client.RenderUtil;
import net.sevenstars.middleearth.client.TexturedRenderLayersME;
import net.sevenstars.middleearth.config.ClientConfigME;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.registries.AtlasesME;

import java.util.function.Predicate;

@Environment(EnvType.CLIENT)
public class NpcPartFeatureRenderer extends FeatureRenderer<NpcEntityRenderState, BipedEntityModel<NpcEntityRenderState>> {
    private final BipedEntityModel<NpcEntityRenderState> model;
    private final SpriteAtlasTexture atlas = AtlasesME.getAtlasFromPath(TexturedRenderLayersME.CHARACTER_ATLAS_TEXTURES);
    private final NpcRenderedPart part;
    private final Predicate<NpcEntityRenderState> visible;

    public NpcPartFeatureRenderer(FeatureRendererContext<NpcEntityRenderState, BipedEntityModel<NpcEntityRenderState>> context, LoadedEntityModels models,
                                  EntityModelLayer layer, NpcRenderedPart part, Predicate<NpcEntityRenderState> visible) {
        super(context);
        this.model = new BipedEntityModel<>(models.getModelPart(layer));
        this.part = part;
        this.visible = visible;
    }

    @Override
    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, NpcEntityRenderState state, float limbAngle, float limbDistance) {
        if(!visible.test(state) || !state.within(ClientConfigME.LOD_NPC_FEATURES_DISTANCE))
            return;
        Identifier id = state.id(part);
        if(id != null)
            RenderUtil.renderAtlasTexture(atlas, model, state, matrices, queue, TexturedRenderLayersME.getCharacterTexturesRenderLayer(), id, light, LivingEntityRenderer.getOverlay(state, 0f));
    }
}
