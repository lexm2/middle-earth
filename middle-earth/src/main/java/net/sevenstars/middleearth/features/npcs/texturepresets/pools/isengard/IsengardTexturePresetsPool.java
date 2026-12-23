package net.sevenstars.middleearth.features.npcs.texturepresets.pools.isengard;

import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.CommonPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.GoblinPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.HumanPresets;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;

public final class IsengardTexturePresetsPool {
    private static final TexturePreset BASE = GoblinPresets.base(
            TexturePreset.even(Skin.RUST, Skin.RED, Skin.WINE),
            TexturePreset.even(CharacterMaterialsRegistryME.Eye.YELLOW),
            GoblinPresets.DARK_HAIR)
            .withClothes(CommonPresets.ROUGH_CLOTHES);
    private static final TexturePreset ORC = GoblinPresets.slim(2).withClothes(GoblinPresets.THONGS);
    private static final TexturePreset BLACK_NUMENOREAN = HumanPresets.blackNumenorean(
            TexturePreset.even(HumanPresets.NUMENOREAN_HAIR), 3);

    private IsengardTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.males(TexturePresetsRegistry.ISENGARD_ORC, BASE, GoblinPresets.smallVariants(ORC));
        registrar.males(TexturePresetsRegistry.ISENGARD_URUK_HAI, BASE, GoblinPresets.urukVariants(GoblinPresets.gilded(ORC)));
        registrar.males(TexturePresetsRegistry.ISENGARD_HUMAN, TexturePreset.BLANK, BLACK_NUMENOREAN);
    }
}
