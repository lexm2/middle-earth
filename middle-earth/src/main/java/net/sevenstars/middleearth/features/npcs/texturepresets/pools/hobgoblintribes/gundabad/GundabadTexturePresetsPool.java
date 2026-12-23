package net.sevenstars.middleearth.features.npcs.texturepresets.pools.hobgoblintribes.gundabad;

import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.CommonPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.GoblinPresets;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;

public final class GundabadTexturePresetsPool {
    private static final TexturePreset BASE = GoblinPresets.base(
            TexturePreset.even(Skin.PALE_WHITE, Skin.LIGHT_GREY),
            TexturePreset.even(CharacterMaterialsRegistryME.Eye.ICE),
            TexturePreset.even(
                    CharacterMaterialsRegistryME.Hair.GREASY_COPPER, CharacterMaterialsRegistryME.Hair.GRAY_BEADS,
                    CharacterMaterialsRegistryME.Hair.GRAY_COPPER));
    private static final TexturePreset GOBLIN = GoblinPresets.slim(3);

    private GundabadTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.males(TexturePresetsRegistry.GUNDABAD_GOBLIN, BASE, GoblinPresets.smallVariants(GOBLIN));
        registrar.males(TexturePresetsRegistry.GUNDABAD_HOBGOBLIN, BASE, GoblinPresets.urukVariants(CommonPresets.burly(GOBLIN)));
    }
}
