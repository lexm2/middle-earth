package net.sevenstars.middleearth.features.npcs.renderer;

import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;

import java.util.Map;

public class NpcEntityRenderState extends BipedEntityRenderState {
    public Map<NpcRenderedPart, Identifier> parts = Map.of();
    public boolean simplified;
    public boolean emissiveEyes;
    public boolean blinking;
    public boolean canShowEars;
    public boolean canShowFeet;
    public boolean canShowHair;
    public boolean canShowBeard;

    // The sprite to draw for the part, null if there is none
    public Identifier id(NpcRenderedPart part) {
        NpcRenderedPart drawn = simplified ? part.simplified() : part;
        Identifier id = drawn == null ? null : parts.get(drawn);
        return id == null ? null : drawn.sprite(id);
    }

    public boolean within(int blocks) {
        return squaredDistanceToCamera <= (double) blocks * blocks;
    }
}
