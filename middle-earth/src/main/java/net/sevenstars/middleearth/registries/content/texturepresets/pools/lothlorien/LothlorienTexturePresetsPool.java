package net.sevenstars.middleearth.registries.content.texturepresets.pools.lothlorien;

import net.minecraft.util.collection.Weighted;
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
import net.sevenstars.api.dtos.WeightedIdentifier;

import java.util.HashMap;
import java.util.List;

public class LothlorienTexturePresetsPool {
    private final static TexturePreset.Builder BASE_PRESET;
    private final static TexturePreset.Builder MALE_PRESET;
    private final static TexturePreset.Builder FEMALE_PRESET;
    private final static TexturePreset.Builder LORD_PRESET;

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
        BASE_PRESET = TexturePreset.builder()
            .withMaterials(CharacterMaterialTypes.SKIN, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.PALE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Skin.BEIGE)
            ))
            .withPatterns(CharacterPatternTypes.EAR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.POINTY),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.SMALL_POINTY)
            ))
            .withPatterns(CharacterPatternTypes.EYE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.COMMON)
            ))
            .withMaterials(CharacterMaterialTypes.EYE, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.DEEP_BLUE),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BLACK)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_SILVER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLONDE_SILVER),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_BEADS),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.STRAW_SILVER)
            ))
            .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC)
            ))
            .withClothes(List.of(
                    
                            new Weighted<>(ClothingPreset.of(
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BEIGE),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN)
                                    ),
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SILVER_TUNIC),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.TAN_TUNIC).withWeight(2)
                                    ),
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.RED_HOUPPELANDE),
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
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.UNCUT),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG)
            ));

        FEMALE_PRESET = TexturePreset.builder()
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.FEMALE)
            ))
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.SLIM),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.FEMALE)
            ))
            .withPatterns(CharacterPatternTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.LONG),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.FLAT_LONG),
                WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Hair.VERY_LONG)
            ));

        LORD_PRESET = MALE_PRESET.copy()
            .clearPatterns(CharacterPatternTypes.BODY)
            .clearMaterials(CharacterMaterialTypes.HAIR)
            .withPatterns(CharacterPatternTypes.HEAD, List.of(
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.MALE)
            ))
            .withPatterns(CharacterPatternTypes.BODY, List.of(
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.MUSCULAR)
            ))
            .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLONDE_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.GRAY_GOLD),
                WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.STRAW_GOLD)
            ));
    }
    // endregion

    // region [DATAS]
    static {
        COMMON = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(MALE_PRESET, 1)));
            put(EntityCategories.FEMALE, List.of(new Weighted<>(FEMALE_PRESET, 1)));
        }});

        LORD = TexturePresetDataPool.build(List.of(BASE_PRESET.copy()
                               .clearMaterials(CharacterMaterialTypes.HAIR)), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(
                    new Weighted<>(LORD_PRESET.copy().withPatterns(CharacterPatternTypes.SCAR, List.of(
                            TexturePreset.empty().withWeight(30),
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT),
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT)
                    )), 1)
            ));
        }});
    }
    // endregion
}
