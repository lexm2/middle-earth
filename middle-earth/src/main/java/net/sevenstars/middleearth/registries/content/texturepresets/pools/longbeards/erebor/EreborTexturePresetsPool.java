package net.sevenstars.middleearth.registries.content.texturepresets.pools.longbeards.erebor;

import net.minecraft.util.collection.Weighted;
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
import net.sevenstars.api.dtos.WeightedIdentifier;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

public class EreborTexturePresetsPool {
    private final static TexturePreset.Builder BASE_PRESET;
    private final static TexturePreset.Builder MALE_PRESET;
    private final static TexturePreset.Builder FEMALE_PRESET;
    private final static TexturePreset.Builder MIGHTY_PRESET;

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
        BASE_PRESET = TexturePreset.builder()
            .withMaterials(CharacterMaterialTypes.SKIN, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.PALE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.BEIGE)
            ))
            .withPatterns(CharacterPatternTypes.NOSE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Nose.CUBE)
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
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.COLD_BLACK_COPPER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_COPPER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DARK_BROWN_COPPER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BROWN_COPPER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BROWN_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_COPPER)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.SHORT),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.THICK),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.LONG)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, Stream.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHARP)
            ).toList()
            ).withPatterns(CharacterPatternTypes.BEARD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.UNCLEAN_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.DUAL_LARGE_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.DUAL_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.LONG_SINGLE_ORNAMENTED)
            ))
            .withClothes(List.of(
                    
                            new Weighted<>(ClothingPreset.of(
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN)
                                    ),
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.BLUE_TUNIC),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.PALE_BLUE_TUNIC).withWeight(2),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHORT_CHEMISE_RED),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY)
                                    ), List.of()
                            ), 1)
                    
            ));

        MALE_PRESET = TexturePreset.builder()
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.MALE)
            ))
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.MUSCULAR),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FAT)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.UNI)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, List.of(
                TexturePreset.empty().withWeight(2),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHORT),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_SIDES),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.TOP_BALDING),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SIDE_BALDING)
            ))
            .withPatterns(CharacterPatternTypes.BEARD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.BROAD),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.LARGE),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.VERY_LARGE_MUSTACHE),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.VERY_LONG)
            ));

        FEMALE_PRESET = TexturePreset.builder()
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.FEMALE)
            ))
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FEMALE),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FAT)
            ));

        MIGHTY_PRESET = MALE_PRESET.copy()
            .clearMaterials(CharacterMaterialTypes.HAIR)
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.MUSCULAR),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FAT)
            ))
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.MALE)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DARK_BROWN_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BROWN_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.WHITE_GOLD)
            ))
            .clearPatterns(CharacterPatternTypes.BEARD)
            .withPatterns(CharacterPatternTypes.BEARD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.CLEAN),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.VERY_LONG),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.VERY_BROAD),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.DUAL_LARGE_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.VERY_LARGE_MUSTACHE),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.FANCY_MUSTACHE_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.LONG_BRAIDS_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.CHUNKY_BRAIDS)
            ))
            .withClothes(List.of(
                new Weighted<>(ClothingPreset.of(
                    List.of(
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN),
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN)
                    ),
                    List.of(
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BEIGE),
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY)
                    ), List.of()), 3),
                new Weighted<>(ClothingPreset.of(
                    List.of(
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN),
                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN)
                    ), List.of(), List.of()
                ), 1)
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

        MIGHTY = TexturePresetDataPool.build(List.of(BASE_PRESET.copy().clearMaterials(CharacterMaterialTypes.HAIR)), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(MIGHTY_PRESET, 1)));
        }});
    }
    // endregion
}
