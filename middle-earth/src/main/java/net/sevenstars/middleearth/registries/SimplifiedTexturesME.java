package net.sevenstars.middleearth.registries;

import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class SimplifiedTexturesME {
    private SimplifiedTexturesME() {
    }

    // The textures of one simplified look, e.g. shire/female/fa and shire/female/fa_hair
    public static Map<NpcRenderedPart, Identifier> simplified(String folk, String sex, String name, NpcRenderedPart... parts) {
        return Arrays.stream(parts).collect(Collectors.toUnmodifiableMap(
                Function.identity(), part -> MiddleEarth.idFilePath(folk, sex, name + suffix(part))));
    }

    private static String suffix(NpcRenderedPart part) {
        return switch(part) {
            case SIMPLIFIED_SKIN -> "";
            case SIMPLIFIED_EAR -> "_ear";
            case SIMPLIFIED_FEET -> "_feet";
            case SIMPLIFIED_HAIR -> "_hair";
            default -> throw new IllegalArgumentException(part + " has no simplified texture");
        };
    }
}
