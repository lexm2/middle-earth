package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

@Environment(EnvType.CLIENT)
public class WaterfowlRenderState extends LivingEntityRenderState {
    public final AnimationState swimState = new AnimationState(), idleState = new AnimationState(), attackState = new AnimationState();
    public WaterfowlEntity.IdleAction idleAction = WaterfowlEntity.IdleAction.EAT;
    public WaterfowlVariant variant;
    public float raise;
}
