package net.sevenstars.middleearth.registries.content.texturepresets.pools.woodlandrealm;

import net.minecraft.util.collection.Weighted;
import net.sevenstars.api.dtos.WeightedIdentifier;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePreset;
import net.sevenstars.middleearth.resources.datas.texture_presets.ClothingPreset;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePresetDataPool;

import java.util.HashMap;
import java.util.List;

public class WoodlandRealmTexturePresetsPool {
    private final static TexturePreset.Builder BASE_PRESET;
    private final static TexturePreset.Builder MALE_PRESET;
    private final static TexturePreset.Builder FEMALE_PRESET;
    private final static TexturePreset.Builder ELITE_PRESET;

    public final static TexturePresetDataPool COMMON;
    public final static TexturePresetDataPool SENTINEL;
    public final static TexturePresetDataPool NIGHTSHADE;
    public final static TexturePresetDataPool COMMANDER;
    public final static TexturePresetDataPool WARDEN_OF_THE_GLADE;

    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.WOODLAND_REALM_ELF, COMMON),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.WOODLAND_REALM_SENTINEL, SENTINEL),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.WOODLAND_REALM_NIGHTSHADE, NIGHTSHADE),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.WOODLAND_REALM_COMMANDER, COMMANDER),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.WOODLAND_REALM_WARDEN_OF_THE_GLADE, WARDEN_OF_THE_GLADE)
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
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Ear.SMALL)
                ))
                .withPatterns(CharacterPatternTypes.EYE, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Eyes.Eye.COMMON)
                ))
                .withMaterials(CharacterMaterialTypes.EYE, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.BROWN),
                        WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Eye.GREEN)
                ))
                .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.RED_SILVER),
                        WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER),
                        WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_SILVER)
                ))
                .withPatterns(CharacterPatternTypes.EYEBROW, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC),
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Hairs.Eyebrow.SHORT)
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
                ))
                .withClothes(List.of(
                        
                                new Weighted<>(ClothingPreset.of(
                                        List.of(
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN)
                                        ),
                                        List.of(
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BEIGE),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SILVER_TUNIC),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.TAN_TUNIC),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY)
                                        ), List.of()
                                ), 1)
                        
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
                ))
                .withClothes(List.of(
                        
                                new Weighted<>(ClothingPreset.of(
                                        List.of(
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN)
                                        ),
                                        List.of(
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BEIGE),
                                                WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY)
                                        ), List.of()
                                ), 1)
                        
                ));

        ELITE_PRESET = MALE_PRESET.copy()
                .clearPatterns(CharacterPatternTypes.BODY)
                .clearMaterials(CharacterMaterialTypes.HAIR)
                .withPatterns(CharacterPatternTypes.HEAD, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Head.MALE)
                ))
                .withPatterns(CharacterPatternTypes.BODY, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Body.MUSCULAR)
                ))
                .withMaterials(CharacterMaterialTypes.HAIR, List.of(
                        WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.RED_SILVER),
                        WeightedIdentifier.fromIdentifier(CharacterMaterialsRegistryME.Hair.BLACK_SILVER)
                ));
    }
    // endregion

    // region [DATAS]
    static {
        COMMON = TexturePresetDataPool.build(List.of(BASE_PRESET), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(MALE_PRESET, 1)));
            put(EntityCategories.FEMALE, List.of(new Weighted<>(FEMALE_PRESET, 1)));
        }});

        SENTINEL = TexturePresetDataPool.build(List.of(BASE_PRESET.copy().clearClothes().withClothes(List.of(
                    
                            new Weighted<>(ClothingPreset.of(
                                    List.of(
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN),
                                        WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_BROWN)
                                    ),
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY)
                                    ),
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.SCARF_DARK_BROWN),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.SCARF_BROWN)
                                    )
                            ), 1)
                    ))), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(MALE_PRESET.copy().clearClothes(), 1)));
            put(EntityCategories.FEMALE, List.of(new Weighted<>(FEMALE_PRESET.copy().clearClothes(), 1)));
        }});

        NIGHTSHADE = TexturePresetDataPool.build(List.of(BASE_PRESET.copy().clearClothes().withClothes(List.of(
                    
                            new Weighted<>(ClothingPreset.of(
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Base.PANTS_NIGHTSHADE)
                                    ),
                                    List.of(
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Over.SHIRT_NIGHTSHADE)
                                    ),
                                    List.of(
                                            TexturePreset.empty().withWeight(2),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.SCARF_NIGHTSHADE).withWeight(2),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.SCARF_TEAL),
                                            WeightedIdentifier.fromIdentifier(CharacterClothesRegistryME.Extra.SCARF_RED)
                                    )
                            ), 1)
                    ))), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(new Weighted<>(MALE_PRESET.copy().clearClothes(), 1)));
            put(EntityCategories.FEMALE, List.of(new Weighted<>(FEMALE_PRESET.copy().clearClothes(), 1)));
        }});

        COMMANDER = TexturePresetDataPool.build(List.of(BASE_PRESET.copy()
                               .clearMaterials(CharacterMaterialTypes.HAIR)), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(
                    new Weighted<>(ELITE_PRESET.copy().withPatterns(CharacterPatternTypes.SCAR, List.of(
                            TexturePreset.empty().withWeight(30),
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT),
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT)
                    )), 1)
            ));
        }});

        WARDEN_OF_THE_GLADE = TexturePresetDataPool.build(List.of(BASE_PRESET.copy().clearMaterials(CharacterMaterialTypes.HAIR)), new HashMap<>(){{
            put(EntityCategories.MALE, List.of(
                    new Weighted<>(ELITE_PRESET.copy().withPatterns(CharacterPatternTypes.SCAR, List.of(
                            TexturePreset.empty().withWeight(30),
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT),
                            WeightedIdentifier.fromIdentifier(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT)
                    )), 1)
            ));
        }});
    }
    // endregion
}
