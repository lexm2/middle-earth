package net.sevenstars.middleearth.registries.content.texturepresets.pools.lothlorien;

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

public class LothlorienTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset MALE_PRESET;
    private final static TexturePreset FEMALE_PRESET;
    private final static TexturePreset LORD_PRESET;

    public final static TexturePresetDataPool COMMON;
    public final static TexturePresetDataPool LORD;

    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.LOTHLORIEN_ELF, COMMON),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.LOTHLORIEN_LORD, LORD)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.BLANK
            .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Skin.PALE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Skin.BEIGE, 1)
            ))
            .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.POINTY, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.SMALL_POINTY, 1)
            ))
            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.COMMON))
            .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Eye.DEEP_BLUE, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Eye.BLACK, 1)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_SILVER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BLONDE_SILVER, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_BEADS, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.STRAW_SILVER, 1)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC))
            .withClothes(WeightedPool.of(new ClothingPreset(
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BEIGE, 1),
                                new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1)
                        ),
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Over.SILVER_TUNIC, 1),
                                new Weighted<>(CharacterClothesRegistryME.Over.TAN_TUNIC, 2)
                        ),
                        WeightedPool.of(
                                new Weighted<>(CharacterClothesRegistryME.Extra.RED_HOUPPELANDE, 1),
                                new Weighted<>(CharacterClothesRegistryME.Extra.EMPTY, 1)
                        )
                )));

        MALE_PRESET = TexturePreset.BLANK
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SLIM, 1)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.UNCUT, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG, 1)
            ));

        FEMALE_PRESET = TexturePreset.BLANK
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.FEMALE))
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SLIM, 1),
                new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FEMALE, 1)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.LONG, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.FLAT_LONG, 1),
                new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.VERY_LONG, 1)
            ));

        LORD_PRESET = MALE_PRESET
            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
            .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(CharacterPatternsRegistryME.Skins.Body.MUSCULAR))
            .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                new Weighted<>(CharacterMaterialsRegistryME.Hair.BLONDE_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_GOLD, 1),
                new Weighted<>(CharacterMaterialsRegistryME.Hair.STRAW_GOLD, 1)
            ));
    }
    // endregion

    // region [DATAS]
    static {
        COMMON = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(MALE_PRESET),
            EntityCategories.FEMALE, WeightedPool.of(FEMALE_PRESET)
        ));

        LORD = TexturePresetDataPool.build(BASE_PRESET
                               .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.empty()), Map.of(
            EntityCategories.MALE, WeightedPool.of(LORD_PRESET.withPatterns(CharacterPatternTypes.SCAR, WeightedPool.of(
                            new Weighted<>(TexturePreset.EMPTY, 30),
                            new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT, 1),
                            new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT, 1)
                    )))
        ));
    }
    // endregion
}
