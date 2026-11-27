package net.sevenstars.middleearth.resources.datas.texture_presets;

import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;

import java.util.EnumMap;
import java.util.Map;

// Build-time form: the simplified parts of a look
public class SimplifiedTexturePreset {
    final Map<NpcRenderedPart, Identifier> parts = new EnumMap<>(NpcRenderedPart.class);

    public static SimplifiedTexturePreset create(Identifier skin) {
        return new SimplifiedTexturePreset().with(NpcRenderedPart.SIMPLIFIED_SKIN, skin);
    }

    public SimplifiedTexturePreset withHair(Identifier hair) {
        return with(NpcRenderedPart.SIMPLIFIED_HAIR, hair);
    }

    public SimplifiedTexturePreset withFeet(Identifier feet) {
        return with(NpcRenderedPart.SIMPLIFIED_FEET, feet);
    }

    public SimplifiedTexturePreset withNose(Identifier nose) {
        return with(NpcRenderedPart.SIMPLIFIED_NOSE, nose);
    }

    public SimplifiedTexturePreset withEar(Identifier ear) {
        return with(NpcRenderedPart.SIMPLIFIED_EAR, ear);
    }

    private SimplifiedTexturePreset with(NpcRenderedPart part, Identifier id) {
        parts.put(part, id);
        return this;
    }
}
