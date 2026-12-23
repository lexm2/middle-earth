package net.sevenstars.middleearth.features.npcs.texturepresets.pools;

import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Eyes;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Body;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Head;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

public final class ElfPresets {
    public static final TexturePreset BASE = TexturePreset.BLANK
            .withMaterials(CharacterMaterialTypes.SKIN, CommonPresets.FAIR_SKIN)
            .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.COMMON);

    public static final TexturePreset MALE = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.HEAD, Head.MALE)
            .withPatterns(NpcRenderedPart.BODY, Body.MUSCULAR, Body.SLIM)
            .withPatterns(NpcRenderedPart.HAIR, Hairs.Hair.UNCUT, Hairs.Hair.SEMI_LONG);

    public static final TexturePreset FEMALE = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.HEAD, Head.FEMALE)
            .withPatterns(NpcRenderedPart.BODY, Body.SLIM, Body.FEMALE)
            .withPatterns(NpcRenderedPart.HAIR, Hairs.Hair.LONG, Hairs.Hair.FLAT_LONG, Hairs.Hair.VERY_LONG);

    private ElfPresets() {
    }

    public static TexturePreset lord(TexturePreset male, Identifier... hairColours) {
        return male.withPatterns(NpcRenderedPart.BODY, Body.MUSCULAR)
                .withMaterials(CharacterMaterialTypes.HAIR, hairColours)
                .withPatterns(NpcRenderedPart.SCAR, CommonPresets.eyeScars(30));
    }
}
