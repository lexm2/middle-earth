package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class RavenRenderState extends LivingEntityRenderState {
    public Identifier texture;
    public boolean flying;
    public final AnimationState hopState = new AnimationState();
}
