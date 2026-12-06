package net.sevenstars.middleearth.registries.content.texturepresets.pools.brigand;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePreset;
import net.sevenstars.middleearth.resources.datas.texture_presets.ClothingPreset;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePresetDataPool;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;

import java.util.List;
import java.util.Map;

public class BrigandTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset MALE_PRESET;
    private final static TexturePreset FEMALE_PRESET;
    private final static TexturePreset CHIEF_PRESET;

    public final static TexturePresetDataPool THUG;
    public final static TexturePresetDataPool MERCENARY;
    public final static TexturePresetDataPool CHIEF;

    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.BRIGAND_THUG, THUG),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.BRIGAND_MERCENARY, MERCENARY),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.BRIGAND_CHIEF, CHIEF)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.BLANK
                .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.PALE, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.BEIGE, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.TAN_DESATURATED, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.DARK_BEIGE, 1)
                ))
                .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.SQUARE, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.NORMAL, 1)
                ))
                .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.COMMON))
                .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.GREEN, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.DARK_GREEN, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.BLACK, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Eye.BROWN, 1)
                ))
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_SILVER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_SILVER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_BEADS, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BROWN_SILVER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BROWN_BEADS, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_SILVER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.COLD_BLACK_SILVER, 1)
                ))
                .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC))
                .withClothes(WeightedPool.of(new ClothingPreset(
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BEIGE, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BEIGE, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Extra.SCARF_DARK_BROWN, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Extra.SCARF_BROWN, 1)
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
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.UNI, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.LONG, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.THICK, 1)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHORT, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_SIDES, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.TOP_BALDING, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SIDE_BALDING, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BOWL, 1)
                ))
                .withPatterns(CharacterPatternTypes.BEARD, WeightedPool.of(
                        new Weighted<>(TexturePreset.EMPTY, 3),
                        new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.SHORT, 1)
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
                ));

        CHIEF_PRESET = MALE_PRESET
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1)
                ))
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BROWN_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.WHITE_GOLD, 1)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 5),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHORT, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_SIDES, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.TOP_BALDING, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SIDE_BALDING, 1)
                ))
                .withPatterns(CharacterPatternTypes.SCAR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 2),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT, 1)
                ));
    }
    // endregion

    // region [DATAS]
    static {
        THUG = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(MALE_PRESET),
            EntityCategories.FEMALE, WeightedPool.of(FEMALE_PRESET)
        ));

        MERCENARY = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(MALE_PRESET),
            EntityCategories.FEMALE, WeightedPool.of(FEMALE_PRESET)
        ));

        CHIEF = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(
                    new Weighted<>(CHIEF_PRESET, 1),
                    new Weighted<>(CHIEF_PRESET
                            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.BLIND_LEFT))
                            .withPatterns(CharacterPatternTypes.SCAR, WeightedPool.of(
                                    new Weighted<>(TexturePreset.EMPTY, 2),
                                    new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT, 2),
                                    new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT, 1))), 1),
                    new Weighted<>(CHIEF_PRESET
                            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.BLIND_RIGHT))
                            .withPatterns(CharacterPatternTypes.SCAR, WeightedPool.of(
                                    new Weighted<>(TexturePreset.EMPTY, 2),
                                    new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT, 1),
                                    new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT, 2))), 1)
            )
        ));
    }
    // endregion
}
