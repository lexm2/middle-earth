package net.sevenstars.middleearth.features.watchstone.client;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.entity.AnimationState;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.features.building.StoneBlockSetRegistryME;
import net.sevenstars.middleearth.features.building.sets.builders.StoneBlockSetBuilder;
import net.sevenstars.middleearth.features.watchstone.StatuePose;
import org.jetbrains.annotations.Nullable;

public class WatchStoneRenderState extends ArmedEntityRenderState {
    // In block: the head and body stand out of the lower of the two blocks, still uncarved
    enum Stance {
        IN_BLOCK, STILL, RISING, AWAKE, SETTLING, COLLAPSING, KNEELING
    }

    Stance stance = Stance.STILL;
    final AnimationState waking = new AnimationState();
    final AnimationState settling = new AnimationState();
    final AnimationState collapsing = new AnimationState();
    final AnimationState rising = new AnimationState();
    final AnimationState striking = new AnimationState();
    final AnimationState stamping = new AnimationState();
    boolean hasFace;
    boolean openEyes;
    BlockState stone = Blocks.BLACKSTONE.getDefaultState();
    Identifier texture;
    StatuePose pose = StatuePose.FOLDED;
    // 0 whole, 1 broken
    float wear;
    // Only on a statue that is being mined
    @Nullable
    ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay;

    // The block's own texture file. Rough until it is finished, and cracked when it is badly hurt
    void setStone(BlockState stone, boolean finished) {
        this.stone = stone;
        BlockState look = finished ? smooth(stone, wear > 0.5f) : stone;
        texture = MinecraftClient.getInstance().getBlockRenderManager().getModels().getModelParticleSprite(look)
                .getContents().getId().withPath(path -> "textures/" + path + ".png");
    }

    private static BlockState smooth(BlockState stone, boolean cracked) {
        for(StoneBlockSetBuilder set : StoneBlockSetRegistryME.stoneSetsList) {
            if(set.baseBlocks == null || set.smoothBlocks == null || !stone.isOf(set.baseBlocks.base()))
                continue;
            return (cracked && set.crackedSmoothBlocks != null ? set.crackedSmoothBlocks : set.smoothBlocks).base().getDefaultState();
        }
        return stone;
    }
}
