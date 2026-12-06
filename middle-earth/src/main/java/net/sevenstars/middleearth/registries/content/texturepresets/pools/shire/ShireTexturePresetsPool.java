package net.sevenstars.middleearth.registries.content.texturepresets.pools.shire;

import net.minecraft.util.collection.Weighted;
import net.sevenstars.middleearth.registries.SimplifiedTexturesME;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.*;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;
import net.sevenstars.api.dtos.WeightedIdentifier;

import java.util.HashMap;
import java.util.List;

public class ShireTexturePresetsPool {
    private final static TexturePreset.Builder BASE_PRESET;
    private final static TexturePreset.Builder MALE_PRESET;
    private final static TexturePreset.Builder FEMALE_PRESET;
    private final static TexturePreset.Builder SHIRRIFF_PRESET;

    public final static TexturePresetDataPool COMMON;
    public final static TexturePresetDataPool SOLDIER;
    public final static TexturePresetDataPool SHIRRIFF;

    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.SHIRE_PEASANT, COMMON),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.SHIRE_MILITIA, SOLDIER),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.SHIRE_SHIRRIFF, SHIRRIFF)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.builder()
            .withMaterials(CharacterMaterialTypes.SKIN, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.PALE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.BEIGE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.TAN)
            ))
            .withPatterns(CharacterPatternTypes.EAR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.SQUARE),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.NORMAL)
            ))
            .withPatterns(CharacterPatternTypes.FEET, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Feet.NORMAL)
            ))
            .withPatterns(CharacterPatternTypes.EYE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.COMMON)
            ))
            .withMaterials(CharacterMaterialTypes.EYE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BLUE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.NAVY),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.GREEN),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.DARK_GREEN),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BLACK),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BROWN)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BROWN_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DARK_BROWN_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GREASY_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DIRTY_BLONDE_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLONDE_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_BEADS)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC)
            ));

        MALE_PRESET = TexturePreset.builder()
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.MALE)
            ))
            .withPatterns(CharacterPatternTypes.FEET, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Feet.NORMAL)
            ))
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FAT),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.LONG),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.THICK)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHORT),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BOWL),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHARP),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHIRE_SHAG).withWeight(3)
            ))
            .withClothes(List.of(
                new Weighted<>(ClothingPreset.of(
                        List.of(
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.SHORT_PANTS_BROWN),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.SHORT_PANTS_TAN)
                        ),
                        List.of(
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_WHITE),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_BEIGE)
                        ),
                        List.of(
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.OVERALLS_BROWN).withWeight(2),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.OVERALLS_TAN).withWeight(2),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.BROWN_TOWNSMAN_SHIRT_SHORT),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.GREEN_TOWNSMAN_SHIRT_SHORT),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.SHORT_RED_COTTE),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.YELLOW_TOWNSMAN_SHIRT_SHORT),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BEIGE).withWeight(3),
                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.EMPTY)
                        )), 1)
            ))
            .withSimplifiedTextures(List.of(
                    
                            new Weighted<>(SimplifiedTexturePreset.create(SimplifiedTexturesME.Shire.MALE_A)
                                    .withEar(SimplifiedTexturesME.Shire.MALE_A_EAR)
                                    .withFeet(SimplifiedTexturesME.Shire.MALE_A_FEET), 2),
                    
                            new Weighted<>(SimplifiedTexturePreset.create(SimplifiedTexturesME.Shire.MALE_B)
                                    .withEar(SimplifiedTexturesME.Shire.MALE_B_EAR)
                                    .withFeet(SimplifiedTexturesME.Shire.MALE_B_FEET), 1)
            ));

        FEMALE_PRESET = TexturePreset.builder()
                .withPatterns(CharacterPatternTypes.HEAD, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.FEMALE)
                ))
                .withPatterns(CharacterPatternTypes.FEET, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Feet.NORMAL)
                ))
                .withPatterns(CharacterPatternTypes.BODY, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FEMALE)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHIRE_SHAG),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG)
                ))
                .withClothes(List.of(
                    new Weighted<>(ClothingPreset.of(
                            List.of(
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.SHORT_PANTS_BROWN),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.SHORT_PANTS_TAN)
                            ),
                            List.of(
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_WHITE),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_BEIGE)
                            ),
                            List.of(
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.OVERALLS_BROWN).withWeight(2),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.OVERALLS_TAN).withWeight(2),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.BROWN_TOWNSMAN_SHIRT_SHORT),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.GREEN_TOWNSMAN_SHIRT_SHORT),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.SHORT_RED_COTTE),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.YELLOW_TOWNSMAN_SHIRT_SHORT),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BEIGE).withWeight(3),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.EMPTY)
                            )), 1)
                ))
                .withSimplifiedTextures(List.of(
                        
                                new Weighted<>(SimplifiedTexturePreset.create(SimplifiedTexturesME.Shire.FEMALE_A)
                                        .withEar(SimplifiedTexturesME.Shire.FEMALE_A_EAR)
                                        .withFeet(SimplifiedTexturesME.Shire.FEMALE_A_FEET)
                                        .withHair(SimplifiedTexturesME.Shire.FEMALE_A_HAIR), 1),
                        
                                new Weighted<>(SimplifiedTexturePreset.create(SimplifiedTexturesME.Shire.FEMALE_B)
                                        .withEar(SimplifiedTexturesME.Shire.FEMALE_B_EAR)
                                        .withFeet(SimplifiedTexturesME.Shire.FEMALE_B_FEET)
                                        .withHair(SimplifiedTexturesME.Shire.FEMALE_B_HAIR), 2)
                ));

        SHIRRIFF_PRESET = MALE_PRESET.copy()
            .clearClothes()
            .withClothes(List.of(
                    new Weighted<>(ClothingPreset.of(
                            List.of(
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.SHORT_PANTS_BROWN),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.SHORT_PANTS_TAN)
                            ),
                            List.of(
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_WHITE),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_BEIGE)
                            ),
                            List.of(
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.BROWN_TOWNSMAN_SHIRT_SHORT),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.GREEN_TOWNSMAN_SHIRT_SHORT),
                                    WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.YELLOW_TOWNSMAN_SHIRT_SHORT)
                            )), 1)
            ))
            .clearPatterns(CharacterPatternTypes.BODY)
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FAT)
            ));
    }
    // endregion

    // region [DATAS]
    static {
        COMMON = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(MALE_PRESET, 1)));
            put(EntityCategories.FEMALE, List.of(new Weighted<>(FEMALE_PRESET, 1)));
        }});

        SOLDIER = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(MALE_PRESET, 1)));
        }});

        SHIRRIFF = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(SHIRRIFF_PRESET, 1)));
        }});
    }
    // endregion
}
