package net.sevenstars.middleearth.features.watchstone.client;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.sevenstars.middleearth.common.feature.ClientFeature;
import net.sevenstars.middleearth.features.watchstone.WatchStone;

public class WatchStoneClient implements ClientFeature {
    @Override
    public void registerClient() {
        EntityRendererRegistry.register(WatchStone.ENTITY, WatchStoneRenderer::new);
        BlockEntityRendererFactories.register(WatchStone.BLOCK_ENTITY, StatueRenderer::new);
    }
}
