package net.sevenstars.middleearth.features.npcs;

import com.mojang.serialization.Codec;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.sevenstars.middleearth.registries.AtlasesME;

public enum NpcRenderedPart implements StringIdentifiable {
    BODY(AtlasesME.SKIN_PREFIX),
    HEAD(AtlasesME.SKIN_PREFIX),
    FEET(AtlasesME.SKIN_PREFIX),
    EAR(AtlasesME.SKIN_PREFIX),
    NOSE(AtlasesME.SKIN_PREFIX),
    SCAR(AtlasesME.SKIN_PREFIX),
    EYE(AtlasesME.EYE_PREFIX),
    EYE_EMISSIVE(AtlasesME.EYE_PREFIX),
    HAIR(AtlasesME.HAIR_PREFIX),
    HAIR_ADDON(AtlasesME.HAIR_PREFIX),
    EYEBROW(AtlasesME.HAIR_PREFIX),
    BEARD(AtlasesME.HAIR_PREFIX),
    BEARD_ADDON(AtlasesME.HAIR_PREFIX),
    CLOTHING_BASE(AtlasesME.CLOTHES_BASE_PREFIX),
    CLOTHING_OVER(AtlasesME.CLOTHES_OVER_PREFIX),
    CLOTHING_EXTRA(AtlasesME.CLOTHES_EXTRA_PREFIX),
    // simplified ids are already full
    SIMPLIFIED_SKIN(null),
    SIMPLIFIED_EAR(null),
    SIMPLIFIED_FEET(null),
    SIMPLIFIED_HAIR(null),
    SIMPLIFIED_NOSE(null);

    public static final Codec<NpcRenderedPart> CODEC = StringIdentifiable.createCodec(NpcRenderedPart::values);

    public final Identifier prefix;

    NpcRenderedPart(Identifier prefix) {
        this.prefix = prefix;
    }

    // What is drawn in its place when simplified, null if nothing is
    public NpcRenderedPart simplified() {
        return switch(this) {
            case BODY -> SIMPLIFIED_SKIN;
            case EAR -> SIMPLIFIED_EAR;
            case FEET -> SIMPLIFIED_FEET;
            case HAIR_ADDON -> SIMPLIFIED_HAIR;
            case NOSE -> SIMPLIFIED_NOSE;
            default -> null;
        };
    }

    @Override
    public String asString() {
        return name().toLowerCase();
    }
}
