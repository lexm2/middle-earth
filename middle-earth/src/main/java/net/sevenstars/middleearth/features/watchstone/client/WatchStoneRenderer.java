package net.sevenstars.middleearth.features.watchstone.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.entity.EntityModelLayersME;
import net.sevenstars.middleearth.features.watchstone.WatchStoneEntity;
import net.sevenstars.middleearth.features.watchstone.client.WatchStoneRenderState.Stance;

public class WatchStoneRenderer extends MobEntityRenderer<WatchStoneEntity, WatchStoneRenderState, WatchStoneModel> {
    // As the player's renderer does
    private static final float SCALE = 0.9375f;

    public WatchStoneRenderer(EntityRendererFactory.Context context) {
        super(context, new WatchStoneModel(context.getPart(EntityModelLayersME.WATCH_STONE)), 0.5f);
        addFeature(new HeldItemFeatureRenderer<>(this));
        addFeature(new WatchStoneDetails(this, new WatchStoneModel(context.getPart(EntityModelLayersME.WATCH_STONE_FACE))));
    }

    @Override
    public WatchStoneRenderState createRenderState() {
        return new WatchStoneRenderState();
    }

    @Override
    public void updateRenderState(WatchStoneEntity entity, WatchStoneRenderState state, float tickProgress) {
        super.updateRenderState(entity, state, tickProgress);
        // Not by mood, a lingering one keeps the pose it ended in
        state.stance = entity.settling.isRunning() ? Stance.SETTLING : entity.collapsing.isRunning() ? Stance.COLLAPSING : Stance.AWAKE;
        state.openEyes = state.stance == Stance.AWAKE;
        state.hasFace = true;
        state.pose = entity.getStatuePose();
        state.wear = 1 - entity.getHealth() / entity.getMaxHealth();
        state.setStone(entity.getStone(), true);
        state.waking.copyFrom(entity.waking);
        state.settling.copyFrom(entity.settling);
        state.collapsing.copyFrom(entity.collapsing);
        state.striking.copyFrom(entity.striking);
        ArmedEntityRenderState.updateRenderState(entity, state, itemModelResolver, tickProgress);
        // Vanilla adds a thrust of its own for spears
        state.handSwingProgress = 0;
        state.stamping.copyFrom(entity.stamping);
    }

    @Override
    protected void scale(WatchStoneRenderState state, MatrixStack matrices) {
        matrices.scale(SCALE, SCALE, SCALE);
    }

    @Override
    public Identifier getTexture(WatchStoneRenderState state) {
        return state.texture;
    }
}
