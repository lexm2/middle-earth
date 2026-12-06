package net.sevenstars.middleearth.registries.content.texturepresets.pools.mordor;

import net.minecraft.util.collection.Weighted;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePreset;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePresetDataPool;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;
import net.sevenstars.api.dtos.WeightedIdentifier;

import java.util.HashMap;
import java.util.List;

public class MordorTexturePresetsPool {
    private final static TexturePreset.Builder BASE_PRESET;
    private final static TexturePreset.Builder BLACK_NUMENOREAN_PRESET;
    private final static TexturePreset.Builder ORC_PRESET;
    private final static TexturePreset.Builder BLACK_URUK_PRESET;

    public final static TexturePresetDataPool BLACK_NUMENOREAN;
    public final static TexturePresetDataPool ORC;
    public final static TexturePresetDataPool BLACK_URUK;


    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.MORDOR_BLACK_NUMENOREAN, BLACK_NUMENOREAN),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.MORDOR_ORC, ORC),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.MORDOR_BLACK_URUK, BLACK_URUK)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.builder()
            .withMaterials(CharacterMaterialTypes.SKIN, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.BROWN),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.GREY),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.SLIGHT_BROWN)
            ))
            .withPatterns(CharacterPatternTypes.EAR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.LARGE_POINTY),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.WIDE_POINTY),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.SQUARE_POINTY)
            ))
            .withMaterials(CharacterMaterialTypes.EYE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.YELLOW),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.RED)
            ))
            .withEmissiveEyes(true)
            .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DARK_BROWN_ALMANDINE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GREASY_ALMANDINE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_ALMANDINE)
            ));

        BLACK_NUMENOREAN_PRESET = TexturePreset.builder()
            .withMaterials(CharacterMaterialTypes.EYE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BROWN)
            ))
            .withPatterns(CharacterPatternTypes.EYE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.COMMON)
            ))
            .withMaterials(CharacterMaterialTypes.SKIN, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.TAN),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.TAN_DESATURATED)
            ))
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.MUSCULAR),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM)
            ))
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.MALE)
            ))
            .withPatterns(CharacterPatternTypes.EAR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.POINTY)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, List.of(
               WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GREASY_GOLD),
               WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_GOLD)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, List.of(
                TexturePreset.empty().withWeight(2),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SHARP),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BOWL),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.LONG),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.SHORT)
            ))
            .withPatterns(CharacterPatternTypes.BEARD, List.of(
                TexturePreset.empty().withWeight(2),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Beard.SHORT)
            ));


        ORC_PRESET = TexturePreset.builder()
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, List.of(
                TexturePreset.empty().withWeight(2),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.BALD_SMALL_DREADLOCKS)
            ));

        BLACK_URUK_PRESET = ORC_PRESET.copy()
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
        BLACK_NUMENOREAN  = TexturePresetDataPool.build(List.of(BLACK_NUMENOREAN_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(BLACK_NUMENOREAN_PRESET, 1)));
        }});

        ORC = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(
            new Weighted<>(ORC_PRESET.copy()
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
            new Weighted<>(ORC_PRESET.copy()
                .clearPatterns(CharacterPatternTypes.EYE)
                .clearPatterns(CharacterPatternTypes.HEAD)
                .withPatterns(CharacterPatternTypes.HEAD, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL)
                ))
                .withPatterns(CharacterPatternTypes.EYE, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL)
                )), 1),
            new Weighted<>(ORC_PRESET.copy()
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

        BLACK_URUK = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(
            new Weighted<>(BLACK_URUK_PRESET.copy()
                .clearPatterns(CharacterPatternTypes.EYE)
                .clearPatterns(CharacterPatternTypes.HEAD)
                .withPatterns(CharacterPatternTypes.HEAD, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.URUK_TALL_DUMB)
                ))
                .withPatterns(CharacterPatternTypes.EYE, List.of(
                    WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.SMALL_VERY_HIGH_WIDE)
                )), 1),
            new Weighted<>(BLACK_URUK_PRESET.copy()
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
