package net.sevenstars.middleearth.registries.content.texturepresets.pools.goblintown;

import net.minecraft.util.collection.Weighted;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.*;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;
import net.sevenstars.api.dtos.WeightedIdentifier;

import java.util.HashMap;
import java.util.List;

public class GoblinTownTexturePresetsPool {
    private final static TexturePreset.Builder BASE_PRESET;
    private final static TexturePreset.Builder WEAK_PRESET;
    private final static TexturePreset.Builder WARRIOR_PRESET;
    private final static TexturePreset.Builder BRUTE_PRESET;

    public final static TexturePresetDataPool WEAK;
    public final static TexturePresetDataPool WARRIOR;
    public final static TexturePresetDataPool BRUTE;

    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.GOBLIN_TOWN_GOBLIN, WEAK),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.GOBLIN_TOWN_WARRIOR, WARRIOR),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.GOBLIN_TOWN_BRUTE, BRUTE)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.builder()
            .withMaterials(CharacterMaterialTypes.SKIN, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.BEIGE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.PALE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.DARK_BEIGE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.PINK),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.TAN),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.TAN_DESATURATED)
            ))
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_WISE),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE)
            ))
            .withPatterns(CharacterPatternTypes.EAR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.LARGE_POINTY),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.WIDE_POINTY),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.SQUARE_POINTY)
            ))
            .withMaterials(CharacterMaterialTypes.EYE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.YELLOW)
            ))
            .withEmissiveEyes(true)
            .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GREASY_COPPER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_COPPER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_COPPER)
            ))
            .withClothes(List.of(
                new Weighted<>(ClothingPreset.of(List.of(
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.THONG_BROWN),
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.THONG_DARK_BROWN)
                ), List.of(), List.of()), 1)
            ));

        WEAK_PRESET = TexturePreset.builder()
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SKIN_TO_BONE)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, List.of(
                    TexturePreset.empty().withWeight(4),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_SMALL_DREADLOCKS)
            ))
            .withClothes(List.of(
                new Weighted<>(ClothingPreset.of(List.of(
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.THONG_BROWN),
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.THONG_DARK_BROWN)
                ), List.of(), List.of()), 1)
            ));

        WARRIOR_PRESET = TexturePreset.builder()
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_WISE),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_THICK_BROW)
            ))
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, List.of(
                TexturePreset.empty().withWeight(4),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_SMALL_DREADLOCKS)
            ))
            .withClothes(List.of(
                    new Weighted<>(ClothingPreset.of(List.of(
                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.THONG_BROWN),
                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.THONG_DARK_BROWN)
                    ), List.of(), List.of()), 1)
            ));

        BRUTE_PRESET = WARRIOR_PRESET.copy()
            .clearPatterns(CharacterPatternTypes.BODY)
            .clearPatterns(CharacterPatternTypes.HEAD)
            .clearPatterns(CharacterPatternTypes.EYE)
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.MUSCULAR),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FAT)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GREASY_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_GOLD)
            ));
    }
    // endregion

    // region [DATAS]
    static {
        WEAK = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(
                new Weighted<>(WEAK_PRESET.copy()
                    .clearPatterns(CharacterPatternTypes.EYE)
                    .withPatterns(CharacterPatternTypes.EYE, List.of(
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE),
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL),
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.COMMON)
                    )), 1),
                new Weighted<>(WEAK_PRESET.copy()
                    .clearPatterns(CharacterPatternTypes.EYE)
                    .clearPatterns(CharacterPatternTypes.HEAD)
                    .withPatterns(CharacterPatternTypes.HEAD, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL)
                    ))
                    .withPatterns(CharacterPatternTypes.EYE, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL)
                    )), 1),
                new Weighted<>(WEAK_PRESET.copy()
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

        WARRIOR = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(
                new Weighted<>(WARRIOR_PRESET.copy()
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
                new Weighted<>(WARRIOR_PRESET.copy()
                    .clearPatterns(CharacterPatternTypes.EYE)
                    .clearPatterns(CharacterPatternTypes.HEAD)
                    .withPatterns(CharacterPatternTypes.HEAD, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL)
                    ))
                    .withPatterns(CharacterPatternTypes.EYE, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL)
                    )), 1),
                new Weighted<>(WARRIOR_PRESET.copy()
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

        BRUTE = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(
                new Weighted<>(BRUTE_PRESET.copy()
                    .clearPatterns(CharacterPatternTypes.EYE)
                    .clearPatterns(CharacterPatternTypes.HEAD)
                    .withPatterns(CharacterPatternTypes.HEAD, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.URUK_TALL_DUMB)
                    ))
                    .withPatterns(CharacterPatternTypes.EYE, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL_VERY_HIGH_WIDE)
                    )), 1),
                new Weighted<>(BRUTE_PRESET.copy()
                    .clearPatterns(CharacterPatternTypes.EYE)
                    .clearPatterns(CharacterPatternTypes.HEAD)
                    .withPatterns(CharacterPatternTypes.HEAD, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.URUK_DUMB)
                    ))
                    .withPatterns(CharacterPatternTypes.EYE, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL_HIGH_WIDE),
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.COMMON_HIGH)
                    )), 1)
            ));
        }});
    }
    // endregion
}
