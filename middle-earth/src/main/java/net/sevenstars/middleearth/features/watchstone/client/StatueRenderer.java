package net.sevenstars.middleearth.features.watchstone.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.features.watchstone.WatchStone;
import net.sevenstars.middleearth.features.watchstone.WatchStoneBlockEntity;
import net.sevenstars.middleearth.features.watchstone.WatchStoneEntity;
import net.sevenstars.middleearth.features.watchstone.WatchStonePhase;
import net.sevenstars.middleearth.features.watchstone.client.WatchStoneRenderState.Stance;
import org.jetbrains.annotations.Nullable;

// The statue as a block, drawn by the renderer of the creature it can become
class StatueRenderer implements BlockEntityRenderer<WatchStoneBlockEntity, StatueRenderer.State> {
    private final EntityRenderManager entityRenderer;
    private final ItemModelManager itemModels;

    static class State extends BlockEntityRenderState {
        final WatchStoneRenderState figure = new WatchStoneRenderState();
        WatchStonePhase phase = WatchStonePhase.BOULDER;
    }

    StatueRenderer(BlockEntityRendererFactory.Context context) {
        entityRenderer = context.entityRenderDispatcher();
        itemModels = context.itemModelManager();
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void updateRenderState(WatchStoneBlockEntity statue, State state, float tickProgress, Vec3d cameraPos, @Nullable ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay) {
        BlockEntityRenderer.super.updateRenderState(statue, state, tickProgress, cameraPos, crumblingOverlay);
        state.phase = statue.getPhase();
        WatchStoneRenderState figure = state.figure;
        figure.entityType = WatchStone.ENTITY;
        figure.light = state.lightmapCoordinates;
        figure.bodyYaw = statue.getYaw();
        figure.baseScale = statue.getScale();
        figure.age = statue.getAge() + tickProgress;
        figure.rising.copyFrom(statue.rising);
        figure.stance = stanceOf(statue);
        figure.hasFace = !state.phase.isUnfinished();
        figure.openEyes = statue.hasOpenEyes();
        figure.pose = statue.getPose();
        figure.rightHandItem = statue.getWeapon();
        itemModels.clearAndUpdate(figure.rightHandItemState, figure.rightHandItem, ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, statue.getWorld(), null, 0);
        figure.wear = state.phase.hasHearts() ? 1 - statue.getHealth() / WatchStoneEntity.MAX_HEALTH : 0;
        figure.setStone(statue.getStone(), figure.hasFace);
        figure.crumblingOverlay = crumblingOverlay;
    }

    private static Stance stanceOf(WatchStoneBlockEntity statue) {
        if(statue.getPhase().standsInBlock())
            return Stance.IN_BLOCK;
        if(statue.getPhase() == WatchStonePhase.BROKEN)
            return Stance.KNEELING;
        return statue.rising.isRunning() ? Stance.RISING : Stance.STILL;
    }

    @Override
    public void render(State state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState camera) {
        if(state.phase.standsInBlock())
            queue.submitBlock(matrices, state.figure.stone, state.lightmapCoordinates, OverlayTexture.DEFAULT_UV, 0);
        if(state.phase != WatchStonePhase.BOULDER) {
            entityRenderer.render(state.figure, camera, 0.5, 0, 0.5, matrices, queue);
            return;
        }
        matrices.push();
        matrices.translate(0, 1, 0);
        queue.submitBlock(matrices, state.figure.stone, state.lightmapCoordinates, OverlayTexture.DEFAULT_UV, 0);
        matrices.pop();
    }

    // As far as the blocks around it
    @Override
    public int getRenderDistance() {
        return MinecraftClient.getInstance().options.getClampedViewDistance() * 16;
    }
}
