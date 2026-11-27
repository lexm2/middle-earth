package net.sevenstars.middleearth.resources.datas.common;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum CharacterPatternTypes implements StringIdentifiable {
    BODY,
    HEAD,
    SCAR,
    FEET,
    EAR,
    NOSE,
    EYE,
    HAIR,
    EYEBROW,
    BEARD;

    public static final Codec<CharacterPatternTypes> CODEC = StringIdentifiable.createCodec(CharacterPatternTypes::values);

    @Override
    public String asString() {
        return name().toLowerCase();
    }
}
