package net.sevenstars.middleearth.features.npcs.texturepresets.pools.moria;

import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.GoblinPresets;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;

public final class MoriaTexturePresetsPool {
    private static final TexturePreset BASE = GoblinPresets.base(
            TexturePreset.even(Skin.SWAMPY_GREEN, Skin.PALE_GREEN, Skin.MURKY_GREEN, Skin.GREEN, Skin.DARK_GREEN),
            TexturePreset.even(CharacterMaterialsRegistryME.Eye.PALE, CharacterMaterialsRegistryME.Eye.YELLOW),
            TexturePreset.even(
                    CharacterMaterialsRegistryME.Hair.GREASY_ALMANDINE, CharacterMaterialsRegistryME.Hair.GRAY_BEADS,
                    CharacterMaterialsRegistryME.Hair.BLACK_ALMANDINE));

    private MoriaTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.males(TexturePresetsRegistry.MORIA_GOBLIN, BASE, GoblinPresets.smallVariants(GoblinPresets.slim(3)));
    }
}
