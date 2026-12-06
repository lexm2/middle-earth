package net.sevenstars.middleearth.registries.content.texturepresets.pools.goblintown;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.*;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;

import java.util.List;
import java.util.Map;

public class GoblinTownTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset WEAK_PRESET;
    private final static TexturePreset WARRIOR_PRESET;
    private final static TexturePreset BRUTE_PRESET;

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
        BASE_PRESET = TexturePreset.BLANK
            .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Skin.BEIGE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.PALE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.DARK_BEIGE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.PINK, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.TAN, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.TAN_DESATURATED, 1)
            ))
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_WISE, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE, 1)
            ))
            .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.LARGE_POINTY, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.WIDE_POINTY, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.SQUARE_POINTY, 1)
            ))
            .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(CharacterMaterialsRegistryME.Eye.YELLOW))
            .withEmissiveEyes(true)
            .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_COPPER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_COPPER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_COPPER, 1)
            ))
            .withClothes(WeightedPool.of(new ClothingPreset(WeightedPool.of(
                        new Weighted<>(CharacterClothesRegistryME.Base.THONG_BROWN, 1),
                        new Weighted<>(CharacterClothesRegistryME.Base.THONG_DARK_BROWN, 1)
                ), WeightedPool.empty(), WeightedPool.empty())));

        WEAK_PRESET = TexturePreset.BLANK
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(CharacterPatternsRegistryME.Skins.Body.SKIN_TO_BONE))
            .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 4),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_SMALL_DREADLOCKS, 1)
            ))
            .withClothes(WeightedPool.of(new ClothingPreset(WeightedPool.of(
                        new Weighted<>(CharacterClothesRegistryME.Base.THONG_BROWN, 1),
                        new Weighted<>(CharacterClothesRegistryME.Base.THONG_DARK_BROWN, 1)
                ), WeightedPool.empty(), WeightedPool.empty())));

        WARRIOR_PRESET = TexturePreset.BLANK
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_WISE, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_THICK_BROW, 1)
            ))
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(CharacterPatternsRegistryME.Skins.Body.SLIM))
            .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                new Weighted<>(TexturePreset.EMPTY, 4),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_SMALL_DREADLOCKS, 1)
            ))
            .withClothes(WeightedPool.of(new ClothingPreset(WeightedPool.of(
                        new Weighted<>(CharacterClothesRegistryME.Base.THONG_BROWN, 1),
                        new Weighted<>(CharacterClothesRegistryME.Base.THONG_DARK_BROWN, 1)
                ), WeightedPool.empty(), WeightedPool.empty())));

        BRUTE_PRESET = WARRIOR_PRESET
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.empty())
            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.empty())
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_GOLD, 1)
            ));
    }
    // endregion

    // region [DATAS]
    static {
        WEAK = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(
                new Weighted<>(WEAK_PRESET
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(
                            new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE, 1),
                            new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.SMALL, 1),
                            new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.COMMON, 1)
                    )), 1),
                new Weighted<>(WEAK_PRESET
                    .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL))
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL)), 1),
                new Weighted<>(WEAK_PRESET
                    .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE))
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE)), 1)
            )
        ));

        WARRIOR = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(
                new Weighted<>(WARRIOR_PRESET
                    .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(
                        new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_WISE, 1),
                        new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_THICK_BROW, 1)
                    ))
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(
                        new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE, 1),
                        new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.COMMON, 1)
                    )), 1),
                new Weighted<>(WARRIOR_PRESET
                    .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL))
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL)), 1),
                new Weighted<>(WARRIOR_PRESET
                    .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE))
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE)), 1)
            )
        ));

        BRUTE = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(
                new Weighted<>(BRUTE_PRESET
                    .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.URUK_TALL_DUMB))
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL_VERY_HIGH_WIDE)), 1),
                new Weighted<>(BRUTE_PRESET
                    .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.URUK_DUMB))
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(
                        new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.SMALL_HIGH_WIDE, 1),
                        new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.COMMON_HIGH, 1)
                    )), 1)
            )
        ));
    }
    // endregion
}
