package net.sevenstars.middleearth.features.npcs.texturepresets.pools.mordor;

import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.GoblinPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.HumanPresets;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;

public final class MordorTexturePresetsPool {
    private static final TexturePreset BASE = GoblinPresets.base(
            TexturePreset.even(Skin.BROWN, Skin.GREY, Skin.SLIGHT_BROWN),
            TexturePreset.even(CharacterMaterialsRegistryME.Eye.YELLOW, CharacterMaterialsRegistryME.Eye.RED),
            GoblinPresets.DARK_HAIR);
    private static final TexturePreset ORC = GoblinPresets.slim(2);
    private static final TexturePreset BLACK_NUMENOREAN = HumanPresets.blackNumenorean(
            TexturePreset.orNone(2, HumanPresets.NUMENOREAN_HAIR), 2);

    private MordorTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.males(TexturePresetsRegistry.MORDOR_BLACK_NUMENOREAN, TexturePreset.BLANK, BLACK_NUMENOREAN);
        registrar.males(TexturePresetsRegistry.MORDOR_ORC, BASE, GoblinPresets.smallVariants(ORC));
        registrar.males(TexturePresetsRegistry.MORDOR_BLACK_URUK, BASE, GoblinPresets.urukVariants(GoblinPresets.gilded(ORC)));
    }
}
