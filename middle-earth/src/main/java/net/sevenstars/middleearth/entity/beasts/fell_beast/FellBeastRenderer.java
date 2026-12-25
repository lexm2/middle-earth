package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.entity.EntityModelLayersME;
import org.joml.Quaternionf;

public class FellBeastRenderer extends MobEntityRenderer<FellBeastEntity, FellBeastRenderState, FellBeastModel> {
    public static final RenderStateDataKey<Quaternionf> RIDER_TILT = RenderStateDataKey.create(() -> "fell beast rider tilt");
    private static final Identifier TEXTURE = MiddleEarth.id("textures/entities/fell_beast/fell_beast.png");

    public FellBeastRenderer(EntityRendererFactory.Context context) {
        super(context, new FellBeastModel(context.getPart(EntityModelLayersME.FELL_BEAST)), 2.0F);
    }

    @Override
    public Identifier getTexture(FellBeastRenderState state) {
        return TEXTURE;
    }

    // wings, neck and tail reach about ten blocks past the hitbox
    @Override
    protected Box getBoundingBox(FellBeastEntity beast) {
        return super.getBoundingBox(beast).expand(10.0, 8.0, 10.0);
    }

    @Override
    public FellBeastRenderState createRenderState() {
        return new FellBeastRenderState();
    }

    public static Quaternionf riderTilt(FellBeastEntity beast, float tickProgress) {
        FellBeastMotion motion = beast.motion;
        float flying = MathHelper.RADIANS_PER_DEGREE * FellBeastModel.smooth(motion.air.get(tickProgress)) * (1.0F - FellBeastModel.smooth(motion.flare.get(tickProgress)));
        float yaw = MathHelper.lerpAngleDegrees(tickProgress, beast.lastBodyYaw, beast.bodyYaw) * MathHelper.RADIANS_PER_DEGREE;
        return new Quaternionf().rotateY(-yaw).rotateX(-motion.lean.get(tickProgress) * flying).rotateZ(motion.bank.get(tickProgress) * flying).rotateY(yaw);
    }

    // in the pose at the end of this tick, which is where the rider is moving to
    static Vec3d findSeat(FellBeastEntity beast) {
        FellBeastRenderer renderer = (FellBeastRenderer) MinecraftClient.getInstance().getEntityRenderDispatcher().getRenderer(beast);
        FellBeastRenderState state = renderer.createRenderState();
        renderer.updateRenderState(beast, state, 1.0F);
        return renderer.model.seat(state);
    }

    @Override
    public void updateRenderState(FellBeastEntity beast, FellBeastRenderState state, float tickProgress) {
        super.updateRenderState(beast, state, tickProgress);
        FellBeastMotion motion = beast.motion;
        state.air = motion.air.get(tickProgress);
        state.flare = motion.flare.get(tickProgress);
        // rears up and beats its wings as if hovering
        float blast = motion.blast.get(tickProgress);
        state.air = Math.max(state.air, blast);
        state.flare = Math.max(state.flare, blast);
        state.slump = motion.slump.get(tickProgress);
        state.flap = motion.flap.get(tickProgress);
        state.fold = motion.fold.get(tickProgress);
        state.bank = motion.bank.get(tickProgress);
        state.wingtips = motion.wingtips.get(tickProgress);
        state.lean = motion.lean.get(tickProgress);
        state.pull = motion.pull.get(tickProgress);
        state.sinceTakeOff = state.age - motion.tookOff;
        state.sinceTouchDown = state.age - motion.touchedDown;
        state.sinceAttack = state.age - motion.attacked;
        state.attack = motion.attack;
    }
}
