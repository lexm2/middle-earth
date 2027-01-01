package net.sevenstars.of_beasts_and_wild_things.entity.swan;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

@Environment(EnvType.CLIENT)
public class SwanEntityRenderState extends LivingEntityRenderState {
    public SwanEntityVariant variant;
    public AnimationState eatAnimationState;
    public AnimationState swimIdleAnimationState;
    public float swimming, sleeping, intimidating, flapping;

    public SwanEntityRenderState() {
        variant = SwanEntityVariant.WHITE;
    }
}
