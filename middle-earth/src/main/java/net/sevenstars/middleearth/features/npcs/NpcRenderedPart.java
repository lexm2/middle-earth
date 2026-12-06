package net.sevenstars.middleearth.features.npcs;

import com.mojang.serialization.Codec;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

public enum NpcRenderedPart implements StringIdentifiable {
    BODY(CharacterMaterialTypes.SKIN, "character/skins/"),
    HEAD(CharacterMaterialTypes.SKIN, "character/skins/"),
    FEET(CharacterMaterialTypes.SKIN, "character/skins/"),
    EAR(CharacterMaterialTypes.SKIN, "character/skins/"),
    NOSE(CharacterMaterialTypes.SKIN, "character/skins/"),
    SCAR(CharacterMaterialTypes.SKIN, "character/skins/"),
    EYE(CharacterMaterialTypes.EYE, "character/eyes/"),
    EYE_EMISSIVE(null, "character/eyes/"),
    HAIR(CharacterMaterialTypes.HAIR, "character/hairs/"),
    HAIR_ADDON(null, "character/hairs/"),
    EYEBROW(CharacterMaterialTypes.HAIR, "character/hairs/"),
    BEARD(CharacterMaterialTypes.HAIR, "character/hairs/"),
    BEARD_ADDON(null, "character/hairs/"),
    CLOTHING_BASE(null, "character/clothes/base/"),
    CLOTHING_OVER(null, "character/clothes/over/"),
    CLOTHING_EXTRA(null, "character/clothes/extra/"),
    SIMPLIFIED_SKIN(null, "character/simplified/"),
    SIMPLIFIED_EAR(null, "character/simplified/"),
    SIMPLIFIED_FEET(null, "character/simplified/"),
    SIMPLIFIED_HAIR(null, "character/simplified/");

    public static final Codec<NpcRenderedPart> CODEC = StringIdentifiable.createCodec(NpcRenderedPart::values);

    // What colours the pattern the preset rolls for the part, null for a part that has none (taken from another part, clothing, simplified)
    private final CharacterMaterialTypes material;
    // Where the sprites of the part are in the character atlas
    private final String prefix;

    NpcRenderedPart(CharacterMaterialTypes material, String prefix) {
        this.material = material;
        this.prefix = prefix;
    }

    public CharacterMaterialTypes material() {
        return material;
    }

    // The sprite id in the atlas of a texture id
    public Identifier sprite(Identifier id) {
        return id.withPrefixedPath(prefix);
    }

    // Drawn bright whatever the light, as the glowing eyes are
    public boolean emissive() {
        return this == EYE_EMISSIVE;
    }

    // What is drawn in its place when simplified, null if nothing is
    public NpcRenderedPart simplified() {
        return switch(this) {
            case BODY -> SIMPLIFIED_SKIN;
            case EAR -> SIMPLIFIED_EAR;
            case FEET -> SIMPLIFIED_FEET;
            case HAIR_ADDON -> SIMPLIFIED_HAIR;
            default -> null;
        };
    }

    @Override
    public String asString() {
        return name().toLowerCase();
    }
}
