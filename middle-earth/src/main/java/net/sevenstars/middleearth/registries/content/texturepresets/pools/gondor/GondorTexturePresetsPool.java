package net.sevenstars.middleearth.registries.content.texturepresets.pools.gondor;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.registries.SimplifiedTexturesME;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.*;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;

import java.util.List;
import java.util.Map;

public class GondorTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset MALE_PRESET;
    private final static TexturePreset FEMALE_PRESET;
    private final static TexturePreset LORD_PRESET;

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
        BASE_PRESET = TexturePreset.BLANK
                .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.PALE, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.BEIGE, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.TAN, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.TAN_DESATURATED, 1)
                ))
                .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.SQUARE, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.NORMAL, 1)
                ))
                .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.COMMON))
                .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.BLUE, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.GREEN, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.DARK_GREEN, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.BLACK, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.NAVY, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.BROWN, 1)
                ))
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_SILVER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_BEADS, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_SILVER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.COLD_BLACK_SILVER, 1)
                ))
                .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC))
                .withClothes(WeightedPool.of(new ClothingPreset(
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BEIGE, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_GRAY, 2),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_RED, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.BROWN_TOWNSMAN_SHIRT, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Extra.RED_HOUPPELANDE, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.GONDORIAN_TABBARD, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.GONDORIAN_TABBARD_OPEN, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.EMPTY, 1)
                            )
                    )));

        MALE_PRESET = TexturePreset.BLANK
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SKIN_TO_BONE, 1)
                ))
                .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(
                   new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC, 1),
                   new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.LONG, 1),
                   new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.THICK, 1)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHORT, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHARP, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BOWL, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.TOP_BALDING, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.FLAT_LONG, 1)
                ))
                .withPatterns(CharacterPatternTypes.BEARD, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 7),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.SHORT, 1)
                ))
                .withSimplified(WeightedPool.of(
                        
                                new Weighted<>(Map.of(
                                        NpcRenderedPart.SIMPLIFIED_SKIN, SimplifiedTexturesME.Gondor.MALE_A
                                ), 1),
                        
                                new Weighted<>(Map.of(
                                        NpcRenderedPart.SIMPLIFIED_SKIN, SimplifiedTexturesME.Gondor.MALE_B
                                ), 1)
                ));

        FEMALE_PRESET = TexturePreset.BLANK
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.FEMALE))
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SLIM, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SKIN_TO_BONE, 1)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.LONG, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.UNCUT, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG, 1)
                ))
                .withSimplified(WeightedPool.of(
                        
                                new Weighted<>(Map.of(
                                        NpcRenderedPart.SIMPLIFIED_SKIN, SimplifiedTexturesME.Gondor.FEMALE_A,
                                        NpcRenderedPart.SIMPLIFIED_HAIR, SimplifiedTexturesME.Gondor.FEMALE_A_HAIR
                                ), 1),
                        
                                new Weighted<>(Map.of(
                                        NpcRenderedPart.SIMPLIFIED_SKIN, SimplifiedTexturesME.Gondor.FEMALE_B,
                                        NpcRenderedPart.SIMPLIFIED_HAIR, SimplifiedTexturesME.Gondor.FEMALE_B_HAIR
                                ), 1)
                ))
                .withClothes(WeightedPool.of(new ClothingPreset(
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BEIGE, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_BEIGE, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_RED, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.DRESS_BURGUNDY_AND_WHITE, 1)
                            ), WeightedPool.empty()
                    )))
        ;

        LORD_PRESET = MALE_PRESET
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1)
                ))
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.WHITE_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD, 1)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 5),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHORT, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHARP, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.TOP_BALDING, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SIDE_BALDING, 1)
                ))
                .withPatterns(CharacterPatternTypes.SCAR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 18),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT, 1)
                ));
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

        LORD = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(LORD_PRESET)
        ));
    }
    // endregion
}
