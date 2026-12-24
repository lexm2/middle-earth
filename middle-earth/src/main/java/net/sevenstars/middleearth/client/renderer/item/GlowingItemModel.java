package net.sevenstars.middleearth.client.renderer.item;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.render.item.model.BasicItemModel;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.BakedSimpleModel;
import net.minecraft.client.render.model.Baker;
import net.minecraft.client.render.model.ModelRotation;
import net.minecraft.client.render.model.ModelSettings;
import net.minecraft.client.render.model.ModelTextures;
import net.minecraft.util.Identifier;

import java.util.List;

// A basic item model that stays bright in the dark
public record GlowingItemModel(Identifier model) implements ItemModel.Unbaked {
    public static final MapCodec<GlowingItemModel> CODEC = Identifier.CODEC.fieldOf("model").xmap(GlowingItemModel::new, GlowingItemModel::model);

    // Out of 15, the whole item is lit so the hilt looks lit by the blade
    private static final int LIGHT = 13;

    @Override
    public MapCodec<GlowingItemModel> getCodec() {
        return CODEC;
    }

    @Override
    public void resolve(Resolver resolver) {
        resolver.markDependency(model);
    }

    @Override
    public ItemModel bake(ItemModel.BakeContext context) {
        Baker baker = context.blockModelBaker();
        BakedSimpleModel simpleModel = baker.getModel(model);
        ModelTextures textures = simpleModel.getTextures();
        List<BakedQuad> quads = simpleModel.bakeGeometry(textures, baker, ModelRotation.IDENTITY).getAllQuads().stream()
                .map(GlowingItemModel::lightUp).toList();
        return new BasicItemModel(List.of(), quads, ModelSettings.resolveSettings(baker, simpleModel, textures), BasicItemModel.findRenderLayerGetter(quads));
    }

    private static BakedQuad lightUp(BakedQuad quad) {
        return new BakedQuad(quad.position0(), quad.position1(), quad.position2(), quad.position3(),
                quad.packedUV0(), quad.packedUV1(), quad.packedUV2(), quad.packedUV3(),
                quad.tintIndex(), quad.face(), quad.sprite(), quad.shade(), LIGHT);
    }
}
