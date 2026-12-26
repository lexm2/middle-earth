package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;

@Environment(EnvType.CLIENT)
public class FellBeastRenderState extends LivingEntityRenderState {
    // 0 to 1
    public float air, flare, flap, fold, slump, wingsUp;
    // -1 tipping over to 1 pulling up
    public float pull;
    // degrees
    public float bank, wingtips, lean;
    // ticks since each, large when long ago
    public float sinceTakeOff, sinceTouchDown;
    FellBeastMotion.Blow blow, blowBefore;
    // blocks
    public float walked;
}
