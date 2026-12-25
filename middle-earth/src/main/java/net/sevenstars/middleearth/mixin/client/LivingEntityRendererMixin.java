package net.sevenstars.middleearth.mixin.client;

import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.sevenstars.middleearth.entity.beasts.fell_beast.FellBeastEntity;
import net.sevenstars.middleearth.entity.beasts.fell_beast.FellBeastRenderer;
import net.sevenstars.middleearth.entity.spider.EnwebbedFeatureRenderer;
import net.sevenstars.middleearth.statusEffects.StatusEffectRegistryME;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {
    @Unique
    private static final float RIDER_HIPS = 0.7F;

    @Inject(at = @At("TAIL"), method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V")
    private <T extends LivingEntity, S extends LivingEntityRenderState>
    void updateRenderState(T livingEntity, S livingEntityRenderState, float f, CallbackInfo ci) {
        livingEntityRenderState.setData(EnwebbedFeatureRenderer.RESTRAINED, livingEntity.hasStatusEffect(StatusEffectRegistryME.RESTRAINED));
        livingEntityRenderState.setData(FellBeastRenderer.RIDER_TILT, livingEntity.getVehicle() instanceof FellBeastEntity beast ? FellBeastRenderer.riderTilt(beast, f) : null);
    }

    // leans the rider over with it, about their hips
    @Inject(at = @At("HEAD"), method = "setupTransforms")
    private void tiltFellBeastRider(LivingEntityRenderState state, MatrixStack matrices, float bodyYaw, float baseHeight, CallbackInfo ci) {
        Quaternionf tilt = state.getData(FellBeastRenderer.RIDER_TILT);
        if (tilt != null) matrices.multiply(tilt, 0.0F, RIDER_HIPS, 0.0F);
    }
}
