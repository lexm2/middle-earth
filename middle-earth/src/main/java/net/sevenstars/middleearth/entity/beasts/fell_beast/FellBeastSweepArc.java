package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.animation.Keyframe;
import net.minecraft.client.render.entity.animation.Transformation;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Vector3f;

import java.util.Arrays;

// one crescent drawn behind the wing as it sweeps, as vanilla's sweep particle always faces the camera
class FellBeastSweepArc {
    // only their order counts, not their times
    private static final Keyframe[] PATH = Arrays.stream(FellBeastMarkers.SWEEP).map(spot -> new Keyframe(0.0F, spot.toVector3f(), Transformation.Interpolations.CUBIC)).toArray(Keyframe[]::new);
    private static final int PIECES = 24, FADE = 5;
    // of the way out to the middle of the wing
    private static final float OUTER = FellBeastStrikes.SWEEP_REACH, THICKNESS = 0.45F, ALPHA = 0.7F;

    static void render(FellBeastRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue) {
        // beaten, so the blow never lands
        if (state.slump > 0.0F) return;
        render(state.blow, state, matrices, queue);
        // may still be fading when the next one begins
        render(state.blowBefore, state, matrices, queue);
    }

    private static void render(FellBeastMotion.Blow blow, FellBeastRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue) {
        FellBeastAttack attack = blow.attack();
        if (!attack.sweeps()) return;
        float ticks = blow.since(state.age) - attack.strike, last = PATH.length - 1;
        if (ticks <= 0.0F || ticks >= last + FADE) return;
        float head = Math.min(ticks, last);
        float alpha = ALPHA * MathHelper.clampedMap(ticks, last, last + FADE, 1.0F, 0.0F);
        // with its nose to +z its right is -x
        float side = -attack.side;
        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-state.bodyYaw));
        queue.submitCustom(matrices, RenderLayers.lightning(), (entry, consumer) -> {
            for (int i = 0; i < PIECES; i++) piece(entry, consumer, (float) i / PIECES, (float) (i + 1) / PIECES, head, side, alpha);
        });
        matrices.pop();
    }

    private static void piece(MatrixStack.Entry entry, VertexConsumer consumer, float from, float to, float head, float side, float alpha) {
        Vector3f[] corners = {corner(from, head, side, false), corner(to, head, side, false), corner(to, head, side, true), corner(from, head, side, true)};
        float[] alphas = {alpha * from, alpha * to, 0.0F, 0.0F};
        // seen from above and from below
        for (int i = 0; i < 4; i++) consumer.vertex(entry, corners[i]).color(1.0F, 1.0F, 1.0F, alphas[i]);
        for (int i = 3; i >= 0; i--) consumer.vertex(entry, corners[i]).color(1.0F, 1.0F, 1.0F, alphas[i]);
    }

    // pointed at both ends
    private static Vector3f corner(float share, float head, float side, boolean inner) {
        float ticks = share * head, out = inner ? OUTER - THICKNESS * MathHelper.sin(share * MathHelper.PI) : OUTER;
        int at = Math.min((int) ticks, PATH.length - 2);
        return Transformation.Interpolations.CUBIC.apply(new Vector3f(), ticks - at, PATH, at, at + 1, 1.0F).mul(out * side, 1.0F, out);
    }
}
