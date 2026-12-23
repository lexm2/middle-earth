package net.sevenstars.middleearth.features.npcs.texturepresets.pools.lothlorien;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.CommonPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.ElfPresets;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Extra;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Over;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Eyebrow;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Ear;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

public final class LothlorienTexturePresetsPool {
    private static final TexturePreset BASE = ElfPresets.BASE
            .withPatterns(NpcRenderedPart.EAR, Ear.POINTY, Ear.SMALL_POINTY)
            .withMaterials(CharacterMaterialTypes.EYE, CharacterMaterialsRegistryME.Eye.DEEP_BLUE, CharacterMaterialsRegistryME.Eye.BLACK)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.BLACK_SILVER,
                    CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER, CharacterMaterialsRegistryME.Hair.BLONDE_SILVER,
                    CharacterMaterialsRegistryME.Hair.GRAY_BEADS, CharacterMaterialsRegistryME.Hair.STRAW_SILVER)
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.BASIC)
            .withClothes(CommonPresets.BEIGE_PANTS,
                    WeightedPool.of(
                            new Weighted<>(Over.SILVER_TUNIC, 1),
                            new Weighted<>(Over.TAN_TUNIC, 2)),
                    TexturePreset.even(Extra.RED_HOUPPELANDE, TexturePreset.EMPTY));
    private static final TexturePreset LORD = ElfPresets.lord(ElfPresets.MALE, CharacterMaterialsRegistryME.Hair.BLONDE_GOLD,
            CharacterMaterialsRegistryME.Hair.GRAY_GOLD, CharacterMaterialsRegistryME.Hair.STRAW_GOLD);

    private LothlorienTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.bothSexes(TexturePresetsRegistry.LOTHLORIEN_ELF, BASE, ElfPresets.MALE, ElfPresets.FEMALE);
        registrar.males(TexturePresetsRegistry.LOTHLORIEN_LORD, BASE, LORD);
    }
}
