package net.sevenstars.middleearth.registries.content.texturepresets.pools.moria;

import net.minecraft.util.collection.Weighted;
import net.sevenstars.api.dtos.WeightedIdentifier;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePreset;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePresetDataPool;

import java.util.HashMap;
import java.util.List;

public class MoriaTexturePresetsPool {
    private final static TexturePreset.Builder BASE_PRESET;
    private final static TexturePreset.Builder GOBLIN_PRESET;

    public final static TexturePresetDataPool GOBLIN;


    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.MORIA_GOBLIN, GOBLIN)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.builder()
                .withMaterials(CharacterMaterialTypes.SKIN, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.SWAMPY_GREEN),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.PALE_GREEN),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.MURKY_GREEN),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.GREEN),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.DARK_GREEN)
                ))
                .withPatterns(CharacterPatternTypes.EAR, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.LARGE_POINTY),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.WIDE_POINTY),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.SQUARE_POINTY)
                ))
                .withMaterials(CharacterMaterialTypes.EYE, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.PALE),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.YELLOW)
                ))
                .withEmissiveEyes(true)
                .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GREASY_ALMANDINE),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_BEADS),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_ALMANDINE)
                ));

        GOBLIN_PRESET = TexturePreset.builder()
                .withPatterns(CharacterPatternTypes.BODY, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, List.of(
                    TexturePreset.empty().withWeight(3),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_SMALL_DREADLOCKS)
                ));
    }
    // endregion

    // region [DATAS]
    static {
        GOBLIN = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE,  List.of(
                    new Weighted<>(GOBLIN_PRESET.copy()
                            .clearPatterns(CharacterPatternTypes.EYE)
                            .clearPatterns(CharacterPatternTypes.HEAD)
                            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_WISE),
                                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_THICK_BROW)
                            ))
                            .withPatterns(CharacterPatternTypes.EYE, List.of(
                                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE),
                                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.COMMON)
                            )), 1),
                    new Weighted<>(GOBLIN_PRESET.copy()
                            .clearPatterns(CharacterPatternTypes.EYE)
                            .clearPatterns(CharacterPatternTypes.HEAD)
                            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL)
                            ))
                            .withPatterns(CharacterPatternTypes.EYE, List.of(
                                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL)
                            )), 1),
                    new Weighted<>(GOBLIN_PRESET.copy()
                            .clearPatterns(CharacterPatternTypes.EYE)
                            .clearPatterns(CharacterPatternTypes.HEAD)
                            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE)
                            ))
                            .withPatterns(CharacterPatternTypes.EYE, List.of(
                                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE)
                            )), 1)
            ));
        }});
    }
    // endregion
}
