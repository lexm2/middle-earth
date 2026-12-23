package net.sevenstars.middleearth.features.npcs.texturepresets.pools.goblintown;

import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.GoblinPresets;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Eyes;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Head;

public final class GoblinTownTexturePresetsPool {
    private static final TexturePreset BASE = GoblinPresets.base(
            TexturePreset.even(Skin.BEIGE, Skin.PALE, Skin.DARK_BEIGE, Skin.PINK, Skin.TAN, Skin.TAN_DESATURATED),
            TexturePreset.even(CharacterMaterialsRegistryME.Eye.YELLOW),
            TexturePreset.even(
                    CharacterMaterialsRegistryME.Hair.GREASY_COPPER, CharacterMaterialsRegistryME.Hair.GRAY_COPPER,
                    CharacterMaterialsRegistryME.Hair.BLACK_COPPER))
            .withPatterns(NpcRenderedPart.HEAD, Head.GOBLIN, Head.GOBLIN_SMALL_WISE, Head.GOBLIN_SMALL_VERY_WIDE)
            .withClothes(GoblinPresets.THONGS);
    private static final TexturePreset WARRIOR = GoblinPresets.slim(4);

    private GoblinTownTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.males(TexturePresetsRegistry.GOBLIN_TOWN_GOBLIN, BASE, GoblinPresets.smallVariants(
                GoblinPresets.WEAK.withPatterns(NpcRenderedPart.EYE, Eyes.Eye.SMALL_WIDE, Eyes.Eye.SMALL, Eyes.Eye.COMMON),
                GoblinPresets.WEAK));
        registrar.males(TexturePresetsRegistry.GOBLIN_TOWN_WARRIOR, BASE, GoblinPresets.smallVariants(WARRIOR));
        registrar.males(TexturePresetsRegistry.GOBLIN_TOWN_BRUTE, BASE, GoblinPresets.urukVariants(GoblinPresets.gilded(WARRIOR)));
    }
}
