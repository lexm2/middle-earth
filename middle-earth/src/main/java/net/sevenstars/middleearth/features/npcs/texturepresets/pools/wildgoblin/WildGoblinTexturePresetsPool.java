package net.sevenstars.middleearth.features.npcs.texturepresets.pools.wildgoblin;

import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.GoblinPresets;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;

public final class WildGoblinTexturePresetsPool {
    private static final TexturePreset BASE = GoblinPresets.base(
            TexturePreset.even(Skin.PALE_WHITE, Skin.PINK),
            TexturePreset.even(CharacterMaterialsRegistryME.Eye.RED),
            TexturePreset.even(
                    CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_ALMANDINE, CharacterMaterialsRegistryME.Hair.GREASY_ALMANDINE,
                    CharacterMaterialsRegistryME.Hair.BLACK_ALMANDINE))
            .withClothes(GoblinPresets.THONGS);
    private static final TexturePreset WARRIOR = GoblinPresets.slim(4);

    private WildGoblinTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.males(TexturePresetsRegistry.WILD_GOBLIN_WEAK, BASE, GoblinPresets.smallVariants(GoblinPresets.WEAK));
        registrar.males(TexturePresetsRegistry.WILD_GOBLIN_WARRIOR, BASE, GoblinPresets.smallVariants(WARRIOR));
        registrar.males(TexturePresetsRegistry.WILD_GOBLIN_BRUTE, BASE, GoblinPresets.urukVariants(GoblinPresets.gilded(WARRIOR)));
    }
}
