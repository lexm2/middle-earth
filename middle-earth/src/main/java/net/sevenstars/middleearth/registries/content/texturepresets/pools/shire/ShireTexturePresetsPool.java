package net.sevenstars.middleearth.registries.content.texturepresets.pools.shire;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.registries.SimplifiedTexturesME;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.*;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;

import java.util.List;
import java.util.Map;

public class ShireTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset MALE_PRESET;
    private final static TexturePreset FEMALE_PRESET;
    private final static TexturePreset SHIRRIFF_PRESET;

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
        BASE_PRESET = TexturePreset.BLANK
            .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Skin.PALE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.BEIGE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.TAN, 1)
            ))
            .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.SQUARE, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.NORMAL, 1)
            ))
            .withPatterns(CharacterPatternTypes.FEET, WeightedPool.of(CharacterPatternsRegistryME.Skins.Feet.NORMAL))
            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.COMMON))
            .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Eye.BLUE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Eye.NAVY, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Eye.GREEN, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Eye.DARK_GREEN, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Eye.BLACK, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Eye.BROWN, 1)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BROWN_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.DIRTY_BLONDE_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BLONDE_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_BEADS, 1)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC));

        MALE_PRESET = TexturePreset.BLANK
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
            .withPatterns(CharacterPatternTypes.FEET, WeightedPool.of(CharacterPatternsRegistryME.Skins.Feet.NORMAL))
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SLIM, 1)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.LONG, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.THICK, 1)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHORT, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BOWL, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHARP, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHIRE_SHAG, 3)
            ))
            .withClothes(WeightedPool.of(new ClothingPreset(
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Base.SHORT_PANTS_BROWN, 1),
                                new Weighted<>(CharacterClothesRegistryME.Base.SHORT_PANTS_TAN, 1)
                        ),
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_WHITE, 1),
                                new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_BEIGE, 1)
                        ),
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Extra.OVERALLS_BROWN, 2),
                                new Weighted<>(CharacterClothesRegistryME.Extra.OVERALLS_TAN, 2),
                                new Weighted<>(CharacterClothesRegistryME.Extra.BROWN_TOWNSMAN_SHIRT_SHORT, 1),
                                new Weighted<>(CharacterClothesRegistryME.Extra.GREEN_TOWNSMAN_SHIRT_SHORT, 1),
                                new Weighted<>(CharacterClothesRegistryME.Extra.SHORT_RED_COTTE, 1),
                                new Weighted<>(CharacterClothesRegistryME.Extra.YELLOW_TOWNSMAN_SHIRT_SHORT, 1),
                                new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BEIGE, 3),
                                new Weighted<>(CharacterClothesRegistryME.Extra.EMPTY, 1)
                        ))))
            .withSimplified(WeightedPool.of(
                    
                            new Weighted<>(Map.of(
                                    NpcRenderedPart.SIMPLIFIED_SKIN, SimplifiedTexturesME.Shire.MALE_A,
                                    NpcRenderedPart.SIMPLIFIED_EAR, SimplifiedTexturesME.Shire.MALE_A_EAR,
                                    NpcRenderedPart.SIMPLIFIED_FEET, SimplifiedTexturesME.Shire.MALE_A_FEET
                            ), 2),
                    
                            new Weighted<>(Map.of(
                                    NpcRenderedPart.SIMPLIFIED_SKIN, SimplifiedTexturesME.Shire.MALE_B,
                                    NpcRenderedPart.SIMPLIFIED_EAR, SimplifiedTexturesME.Shire.MALE_B_EAR,
                                    NpcRenderedPart.SIMPLIFIED_FEET, SimplifiedTexturesME.Shire.MALE_B_FEET
                            ), 1)
            ));

        FEMALE_PRESET = TexturePreset.BLANK
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.FEMALE))
                .withPatterns(CharacterPatternTypes.FEET, WeightedPool.of(CharacterPatternsRegistryME.Skins.Feet.NORMAL))
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(CharacterPatternsRegistryME.Skins.Body.FEMALE))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHIRE_SHAG, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG, 1)
                ))
                .withClothes(WeightedPool.of(new ClothingPreset(
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Base.SHORT_PANTS_BROWN, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Base.SHORT_PANTS_TAN, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_WHITE, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_BEIGE, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Extra.OVERALLS_BROWN, 2),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.OVERALLS_TAN, 2),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.BROWN_TOWNSMAN_SHIRT_SHORT, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.GREEN_TOWNSMAN_SHIRT_SHORT, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.SHORT_RED_COTTE, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.YELLOW_TOWNSMAN_SHIRT_SHORT, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BEIGE, 3),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.EMPTY, 1)
                            ))))
                .withSimplified(WeightedPool.of(
                        
                                new Weighted<>(Map.of(
                                        NpcRenderedPart.SIMPLIFIED_SKIN, SimplifiedTexturesME.Shire.FEMALE_A,
                                        NpcRenderedPart.SIMPLIFIED_EAR, SimplifiedTexturesME.Shire.FEMALE_A_EAR,
                                        NpcRenderedPart.SIMPLIFIED_FEET, SimplifiedTexturesME.Shire.FEMALE_A_FEET,
                                        NpcRenderedPart.SIMPLIFIED_HAIR, SimplifiedTexturesME.Shire.FEMALE_A_HAIR
                                ), 1),
                        
                                new Weighted<>(Map.of(
                                        NpcRenderedPart.SIMPLIFIED_SKIN, SimplifiedTexturesME.Shire.FEMALE_B,
                                        NpcRenderedPart.SIMPLIFIED_EAR, SimplifiedTexturesME.Shire.FEMALE_B_EAR,
                                        NpcRenderedPart.SIMPLIFIED_FEET, SimplifiedTexturesME.Shire.FEMALE_B_FEET,
                                        NpcRenderedPart.SIMPLIFIED_HAIR, SimplifiedTexturesME.Shire.FEMALE_B_HAIR
                                ), 2)
                ));

        SHIRRIFF_PRESET = MALE_PRESET
            .withClothes(WeightedPool.of(new ClothingPreset(
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Base.SHORT_PANTS_BROWN, 1),
                                new Weighted<>(CharacterClothesRegistryME.Base.SHORT_PANTS_TAN, 1)
                        ),
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_WHITE, 1),
                                new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_BEIGE, 1)
                        ),
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Extra.BROWN_TOWNSMAN_SHIRT_SHORT, 1),
                                new Weighted<>(CharacterClothesRegistryME.Extra.GREEN_TOWNSMAN_SHIRT_SHORT, 1),
                                new Weighted<>(CharacterClothesRegistryME.Extra.YELLOW_TOWNSMAN_SHIRT_SHORT, 1)
                        ))))
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(CharacterPatternsRegistryME.Skins.Body.FAT));
    }
    // endregion

    // region [DATAS]
    static {
        COMMON = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(MALE_PRESET),
            EntityCategories.FEMALE, WeightedPool.of(FEMALE_PRESET)
        ));

        SOLDIER = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(MALE_PRESET)
        ));

        SHIRRIFF = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(SHIRRIFF_PRESET)
        ));
    }
    // endregion
}
