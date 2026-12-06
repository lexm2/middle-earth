package net.sevenstars.middleearth.registries.content.texturepresets.pools.gondor;

import net.minecraft.util.collection.Weighted;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.registries.SimplifiedTexturesME;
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

public class GondorTexturePresetsPool {
    private final static TexturePreset.Builder BASE_PRESET;
    private final static TexturePreset.Builder MALE_PRESET;
    private final static TexturePreset.Builder FEMALE_PRESET;
    private final static TexturePreset.Builder LORD_PRESET;

    public final static TexturePresetDataPool COMMON;
    public final static TexturePresetDataPool SOLDIER;
    public final static TexturePresetDataPool LORD;

    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.GONDOR_PEASANT, COMMON),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.GONDOR_SOLDIER, SOLDIER),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.GONDOR_LORD, LORD)
        );
    }
    // region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.builder()
                .withMaterials(CharacterMaterialTypes.SKIN, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.PALE),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.BEIGE),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.TAN),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.TAN_DESATURATED)
                ))
                .withPatterns(CharacterPatternTypes.EAR, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.SQUARE),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.NORMAL)
                ))
                .withPatterns(CharacterPatternTypes.EYE, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.COMMON)
                ))
                .withMaterials(CharacterMaterialTypes.EYE, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BLUE),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.GREEN),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.DARK_GREEN),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BLACK),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.NAVY),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BROWN)
                ))
                .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GREASY_SILVER),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_BEADS),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_SILVER),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.COLD_BLACK_SILVER)
                ))
                .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC)
                ))
                .withClothes(List.of(
                    
                        new Weighted<>(ClothingPreset.of(
                                List.of(
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN)
                                ),
                                List.of(
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BEIGE),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_GRAY).withWeight(2),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_RED),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.BROWN_TOWNSMAN_SHIRT)
                                ),
                                List.of(
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.RED_HOUPPELANDE),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.GONDORIAN_TABBARD),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.GONDORIAN_TABBARD_OPEN),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.EMPTY).withWeight(1)
                                )
                        ), 1)
                    
                ));

        MALE_PRESET = TexturePreset.builder()
                .withPatterns(CharacterPatternTypes.HEAD, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.MALE)
                ))
                .withPatterns(CharacterPatternTypes.BODY, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.MUSCULAR),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FAT),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SKIN_TO_BONE)
                ))
                .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                   WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC),
                   WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.LONG),
                   WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.THICK)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, List.of(
                    TexturePreset.empty(),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHORT),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHARP),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BOWL),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.TOP_BALDING),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.FLAT_LONG)
                ))
                .withPatterns(CharacterPatternTypes.BEARD, List.of(
                    TexturePreset.empty().withWeight(7),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.SHORT)
                ))
                .withSimplifiedTextures(List.of(
                        
                                new Weighted<>(SimplifiedTexturePreset.create(SimplifiedTexturesME.Gondor.MALE_A), 1),
                        
                                new Weighted<>(SimplifiedTexturePreset.create(SimplifiedTexturesME.Gondor.MALE_B), 1)
                ));

        FEMALE_PRESET = TexturePreset.builder()
                .withPatterns(CharacterPatternTypes.HEAD, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.FEMALE)
                ))
                .withPatterns(CharacterPatternTypes.BODY, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SKIN_TO_BONE)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.LONG),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.UNCUT),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG)
                ))
                .withSimplifiedTextures(List.of(
                        
                                new Weighted<>(SimplifiedTexturePreset.create(SimplifiedTexturesME.Gondor.FEMALE_A)
                                        .withHair(SimplifiedTexturesME.Gondor.FEMALE_A_HAIR), 1),
                        
                                new Weighted<>(SimplifiedTexturePreset.create(SimplifiedTexturesME.Gondor.FEMALE_B)
                                        .withHair(SimplifiedTexturesME.Gondor.FEMALE_B_HAIR), 1)
                ))
                .withClothes(List.of(
                        
                                new Weighted<>(ClothingPreset.of(
                                        List.of(
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BEIGE),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN)
                                        ),
                                        List.of(
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_BEIGE),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_RED),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.DRESS_BURGUNDY_AND_WHITE)
                                        ), List.of()
                                ), 1)
                        
                ))
        ;

        LORD_PRESET = MALE_PRESET.copy()
                .clearPatterns(CharacterPatternTypes.BODY)
                .withPatterns(CharacterPatternTypes.BODY, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.MUSCULAR),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FAT)
                ))
                .withPatterns(CharacterPatternTypes.HEAD, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.MALE)
                ))
                .clearMaterials(CharacterMaterialTypes.HAIR)
                .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.WHITE_GOLD),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_GOLD),
                    WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD)
                ))
                .clearPatterns(CharacterPatternTypes.HAIR)
                .withPatterns(CharacterPatternTypes.HAIR, List.of(
                    TexturePreset.empty().withWeight(5),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHORT),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHARP),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.TOP_BALDING),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SIDE_BALDING)
                ))
                .withPatterns(CharacterPatternTypes.SCAR, List.of(
                    TexturePreset.empty().withWeight(18),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT),
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT)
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

        LORD = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(LORD_PRESET, 1)));
        }});
    }
    // endregion
}
