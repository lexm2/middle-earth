package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

@Environment(EnvType.CLIENT)
public class WaterfowlRenderState extends LivingEntityRenderState {
    public final AnimationState eatState = new AnimationState(), dabbleState = new AnimationState(), preenState = new AnimationState(),
            ruffleState = new AnimationState(), attackState = new AnimationState();
    public float afloat, calm, looking;
    public WaterfowlVariant variant;
}
