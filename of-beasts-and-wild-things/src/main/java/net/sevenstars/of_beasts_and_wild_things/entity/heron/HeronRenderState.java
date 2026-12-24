package net.sevenstars.of_beasts_and_wild_things.entity.heron;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;

@Environment(EnvType.CLIENT)
public class HeronRenderState extends LivingEntityRenderState {
    public float wingOpen;
    public int seed;
}
