package net.sevenstars.middleearth.registries.content.texturepresets.pools.isengard;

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

public class IsengardTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset BLACK_NUMENOREAN_PRESET;
    private final static TexturePreset ORC_PRESET;
    private final static TexturePreset BLACK_URUK_PRESET;

    public final static TexturePresetDataPool HUMAN;
    public final static TexturePresetDataPool ORC;
    public final static TexturePresetDataPool URUK_HAI;


    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.ISENGARD_ORC, ORC),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.ISENGARD_URUK_HAI, URUK_HAI),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.ISENGARD_HUMAN, HUMAN)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.BLANK
                .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.RUST, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.RED, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.WINE, 1)
                ))
                .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.LARGE_POINTY, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.WIDE_POINTY, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.SQUARE_POINTY, 1)
                ))
                .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(CharacterMaterialsRegistryME.Eye.YELLOW))
                .withEmissiveEyes(true)
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_ALMANDINE, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_ALMANDINE, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_ALMANDINE, 1)
                ))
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


        BLACK_NUMENOREAN_PRESET = TexturePreset.BLANK
                .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(CharacterMaterialsRegistryME.Eye.BROWN))
                .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.COMMON))
                .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.TAN, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.TAN_DESATURATED, 1)
                ))
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SLIM, 1)
                ))
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
                .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(CharacterPatternsRegistryME.Skins.Ear.POINTY))
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_GOLD, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_GOLD, 1)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SHARP, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BOWL, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.LONG, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG, 1)
                ))
                .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.SHORT, 1)
                ))
                .withPatterns(CharacterPatternTypes.BEARD, WeightedPool.of(
                        new Weighted<>(TexturePreset.EMPTY, 3),
                        new Weighted<>(CharacterPatternsRegistryME.Hairs.Beard.SHORT, 1)
                ));

        ORC_PRESET = TexturePreset.BLANK
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(CharacterPatternsRegistryME.Skins.Body.SLIM))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 2),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_SMALL_DREADLOCKS, 1)
                ))
                .withClothes(WeightedPool.of(new ClothingPreset(WeightedPool.of(
                        new Weighted<>(CharacterClothesRegistryME.Base.THONG_BROWN, 1),
                        new Weighted<>(CharacterClothesRegistryME.Base.THONG_DARK_BROWN, 1)
                    ), WeightedPool.empty(), WeightedPool.empty())));

        BLACK_URUK_PRESET = ORC_PRESET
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
        HUMAN  = TexturePresetDataPool.build(BLACK_NUMENOREAN_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(BLACK_NUMENOREAN_PRESET)
        ));

        ORC = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(
                new Weighted<>(ORC_PRESET
                    .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(
                        new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_WISE, 1),
                        new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_THICK_BROW, 1)
                    ))
                    .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(
                        new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE, 1),
                        new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.COMMON, 1)
                    )), 1),
            new Weighted<>(ORC_PRESET
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL))
                .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL)), 1),
            new Weighted<>(ORC_PRESET
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE))
                .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE)), 1)
            )
        ));

        URUK_HAI = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(
            new Weighted<>(BLACK_URUK_PRESET
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.URUK_TALL_DUMB))
                .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL_VERY_HIGH_WIDE)), 1),

            new Weighted<>(BLACK_URUK_PRESET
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
