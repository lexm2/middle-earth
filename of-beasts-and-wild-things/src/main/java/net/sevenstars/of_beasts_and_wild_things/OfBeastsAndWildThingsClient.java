package net.sevenstars.of_beasts_and_wild_things;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.world.biome.DryFoliageColors;
import net.sevenstars.of_beasts_and_wild_things.block.BlocksWT;
import net.sevenstars.of_beasts_and_wild_things.entity.EntitiesWT;
import net.sevenstars.of_beasts_and_wild_things.entity.deer.DeerEntityRenderer;
import net.sevenstars.of_beasts_and_wild_things.entity.model.EntityModelLayersWT;
import net.sevenstars.of_beasts_and_wild_things.entity.pheasant.PheasantEntityRenderer;
import net.sevenstars.of_beasts_and_wild_things.entity.snail.SnailEntityRenderer;
import net.sevenstars.of_beasts_and_wild_things.entity.swan.SwanEntityRenderer;
import net.sevenstars.of_beasts_and_wild_things.entity.waterfowl.WaterfowlRenderer;
import net.sevenstars.of_beasts_and_wild_things.entity.heron.HeronRenderer;
import net.sevenstars.of_beasts_and_wild_things.entity.raven.RavenRenderer;

public class OfBeastsAndWildThingsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayersWT.register();

        EntityRendererRegistry.register(EntitiesWT.SNAIL, SnailEntityRenderer::new);
        EntityRendererRegistry.register(EntitiesWT.PHEASANT, PheasantEntityRenderer::new);
        EntityRendererRegistry.register(EntitiesWT.SWAN, SwanEntityRenderer::new);
        EntityRendererRegistry.register(EntitiesWT.DEER, DeerEntityRenderer::new);
        EntityRendererRegistry.register(EntitiesWT.DUCK, WaterfowlRenderer::duck);
        EntityRendererRegistry.register(EntitiesWT.GOOSE, WaterfowlRenderer::goose);
        EntityRendererRegistry.register(EntitiesWT.RAVEN, RavenRenderer::raven);
        EntityRendererRegistry.register(EntitiesWT.THRUSH, RavenRenderer::thrush);
        EntityRendererRegistry.register(EntitiesWT.HERON, HeronRenderer::new);

        EntityRendererRegistry.register(EntitiesWT.SWAN_EGG, FlyingItemEntityRenderer::new);

        BlockRenderLayerMap.putBlock(BlocksWT.BIRD_NEST, BlockRenderLayer.CUTOUT);

        ColorProviderRegistry.BLOCK.register((state, view, pos, tintIndex) -> {
                    if (view == null || pos == null) {
                        return DryFoliageColors.DEFAULT;
                    }
                    return BiomeColors.getDryFoliageColor(view, pos);
                }, BlocksWT.BIRD_NEST);
    }
}
