package net.sevenstars.middleearth.registries.content.texturepresets.pools.longbeards.erebor;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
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

public class EreborTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset MALE_PRESET;
    private final static TexturePreset FEMALE_PRESET;
    private final static TexturePreset MIGHTY_PRESET;

    public final static TexturePresetDataPool COMMON;
    public final static TexturePresetDataPool SOLDIER;
    public final static TexturePresetDataPool MIGHTY;

    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF, COMMON),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF_SOLDIER, SOLDIER),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.LONGBEARDS_EREBOR_MIGHTY_DWARF, MIGHTY)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.BLANK
            .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Skin.PALE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.BEIGE, 1)
            ))
            .withPatterns(CharacterPatternTypes.NOSE, WeightedPool.of(CharacterPatternsRegistryME.Skins.Nose.CUBE))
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
                new Weighted<>(CharacterMaterialsRegistryME.Hair.COLD_BLACK_COPPER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_COPPER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_COPPER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BROWN_COPPER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BROWN_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_COPPER, 1)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.SHORT, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.THICK, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.LONG, 1)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHARP, 1)
            ))
            .withPatterns(CharacterPatternTypes.BEARD, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.UNCLEAN_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.DUAL_LARGE_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.DUAL_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.LONG_SINGLE_ORNAMENTED, 1)
            ))
            .withClothes(WeightedPool.of(new ClothingPreset(
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN, 1),
                                new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1)
                        ),
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Over.BLUE_TUNIC, 1),
                                new Weighted<>(CharacterClothesRegistryME.Over.PALE_BLUE_TUNIC, 2),
                                new Weighted<>(CharacterClothesRegistryME.Over.SHORT_CHEMISE_RED, 1),
                                new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY, 1)
                        ), WeightedPool.empty()
                )));

        MALE_PRESET = TexturePreset.BLANK
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(CharacterPatternsRegistryME.Hairs.Eyebrow.UNI))
            .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                new Weighted<>(TexturePreset.EMPTY, 2),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHORT, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_SIDES, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.TOP_BALDING, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SIDE_BALDING, 1)
            ))
            .withPatterns(CharacterPatternTypes.BEARD, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.BROAD, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.LARGE, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.VERY_LARGE_MUSTACHE, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.VERY_LONG, 1)
            ));

        FEMALE_PRESET = TexturePreset.BLANK
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.FEMALE))
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FEMALE, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SLIM, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1)
            ));

        MIGHTY_PRESET = MALE_PRESET
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1)
            ))
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
            .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BROWN_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.WHITE_GOLD, 1)
            ))
            .withPatterns(CharacterPatternTypes.BEARD, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.CLEAN, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.VERY_LONG, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.VERY_BROAD, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.DUAL_LARGE_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.VERY_LARGE_MUSTACHE, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.FANCY_MUSTACHE_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.LONG_BRAIDS_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.CHUNKY_BRAIDS, 1)
            ))
            .withClothes(WeightedPool.of(
                new Weighted<>(new ClothingPreset(
                    WeightedPool.of(
                        new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1),
                        new Weighted<>(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN, 1)
                    ),
                    WeightedPool.of(
                        new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BEIGE, 1),
                        new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY, 1)
                    ), WeightedPool.empty()), 3),
                new Weighted<>(new ClothingPreset(
                    WeightedPool.of(
                        new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1),
                        new Weighted<>(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN, 1)
                    ), WeightedPool.empty(), WeightedPool.empty()
                ), 1)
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

        MIGHTY = TexturePresetDataPool.build(BASE_PRESET.withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.empty()), Map.of(
            EntityCategories.MALE, WeightedPool.of(MIGHTY_PRESET)
        ));
    }
    // endregion
}
