package net.sevenstars.middleearth.item.items.weapons.artefacts;

import net.minecraft.util.StringIdentifiable;

// When an artefact switches to its bright model, tested in ArtefactGlowProperty
public enum ArtefactGlow implements StringIdentifiable {
    NEAR_ORCS("near_orcs", "_glowing"),
    AFTER_BLOOD("after_blood", "_flaming"),
    IN_DARK("in_dark", "_glowing"),
    UNDER_CLEAR_SKY("under_clear_sky", "_shining");

    public static final StringIdentifiable.EnumCodec<ArtefactGlow> CODEC = StringIdentifiable.createCodec(ArtefactGlow::values);

    public final String modelSuffix;
    private final String name;

    ArtefactGlow(String name, String modelSuffix) {
        this.name = name;
        this.modelSuffix = modelSuffix;
    }

    @Override
    public String asString() {
        return name;
    }
}
