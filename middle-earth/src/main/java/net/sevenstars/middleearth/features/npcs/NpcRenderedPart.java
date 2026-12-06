package net.sevenstars.middleearth.features.npcs;

import com.mojang.serialization.Codec;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;

public enum NpcRenderedPart implements StringIdentifiable {
    BODY("character/skins/"),
    HEAD("character/skins/"),
    FEET("character/skins/"),
    EAR("character/skins/"),
    NOSE("character/skins/"),
    SCAR("character/skins/"),
    EYE("character/eyes/"),
    EYE_EMISSIVE("character/eyes/"),
    HAIR("character/hairs/"),
    HAIR_ADDON("character/hairs/"),
    EYEBROW("character/hairs/"),
    BEARD("character/hairs/"),
    BEARD_ADDON("character/hairs/"),
    CLOTHING_BASE("character/clothes/base/"),
    CLOTHING_OVER("character/clothes/over/"),
    CLOTHING_EXTRA("character/clothes/extra/"),
    SIMPLIFIED_SKIN("character/simplified/"),
    SIMPLIFIED_EAR("character/simplified/"),
    SIMPLIFIED_FEET("character/simplified/"),
    SIMPLIFIED_HAIR("character/simplified/"),
    SIMPLIFIED_NOSE("character/simplified/");

    public static final Codec<NpcRenderedPart> CODEC = StringIdentifiable.createCodec(NpcRenderedPart::values);

    // Where the sprites of the part are in the character atlas
    private final String prefix;

    NpcRenderedPart(String prefix) {
        this.prefix = prefix;
    }

    // The sprite id in the atlas of a texture id
    public Identifier sprite(Identifier id) {
        return id.withPrefixedPath(prefix);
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
