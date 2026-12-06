package net.sevenstars.middleearth.registries.content.texturepresets.pools.woodlandrealm;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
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

import java.util.List;
import java.util.Map;

public class WoodlandRealmTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset MALE_PRESET;
    private final static TexturePreset FEMALE_PRESET;
    private final static TexturePreset ELITE_PRESET;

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
        BASE_PRESET = TexturePreset.BLANK
                .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                        new Weighted<>(CharacterMaterialsRegistryME.Skin.PALE, 1),
                        new Weighted<>(CharacterMaterialsRegistryME.Skin.BEIGE, 1)
                ))
                .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(CharacterPatternsRegistryME.Skins.Ear.SMALL))
                .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.COMMON))
                .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(
                        new Weighted<>(CharacterMaterialsRegistryME.Eye.BROWN, 1),
                        new Weighted<>(CharacterMaterialsRegistryME.Eye.GREEN, 1)
                ))
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                        new Weighted<>(CharacterMaterialsRegistryME.Hair.RED_SILVER, 1),
                        new Weighted<>(CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER, 1),
                        new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_SILVER, 1)
                ))
                .withPatterns(CharacterPatternTypes.EYEBROW, WeightedPool.of(
                        new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.BASIC, 1),
                        new Weighted<>(CharacterPatternsRegistryME.Hairs.Eyebrow.SHORT, 1)
                ));

        MALE_PRESET = TexturePreset.BLANK
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                        new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                        new Weighted<>(CharacterPatternsRegistryME.Skins.Body.SLIM, 1)
                ))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                        new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.UNCUT, 1),
                        new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.SEMI_LONG, 1)
                ))
                .withClothes(WeightedPool.of(new ClothingPreset(
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BEIGE, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SILVER_TUNIC, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.TAN_TUNIC, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY, 1)
                            ), WeightedPool.empty()
                    )));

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
                ))
                .withClothes(WeightedPool.of(new ClothingPreset(
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1)
                            ),
                            WeightedPool.of(
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BEIGE, 1),
                                    new Weighted<>(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY, 1)
                            ), WeightedPool.empty()
                    )));

        ELITE_PRESET = MALE_PRESET
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.MALE))
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(CharacterPatternsRegistryME.Skins.Body.MUSCULAR))
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                        new Weighted<>(CharacterMaterialsRegistryME.Hair.RED_SILVER, 1),
                        new Weighted<>(CharacterMaterialsRegistryME.Hair.BLACK_SILVER, 1)
                ));
    }
    // endregion

    // region [DATAS]
    static {
        COMMON = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(MALE_PRESET),
            EntityCategories.FEMALE, WeightedPool.of(FEMALE_PRESET)
        ));

        SENTINEL = TexturePresetDataPool.build(BASE_PRESET.withClothes(WeightedPool.of(new ClothingPreset(
                                 WeightedPool.of(
                                        new Weighted<>(CharacterClothesRegistryME.Base.PANTS_DARK_BROWN, 1),
                                        new Weighted<>(CharacterClothesRegistryME.Base.PANTS_BROWN, 1)
                                    ),
                                    WeightedPool.of(CharacterClothesRegistryME.Over.SHIRT_BURGUNDY),
                                 WeightedPool.of(
                                            new Weighted<>(CharacterClothesRegistryME.Extra.SCARF_DARK_BROWN, 1),
                                            new Weighted<>(CharacterClothesRegistryME.Extra.SCARF_BROWN, 1)
                                    )
                            ))), Map.of(
            EntityCategories.MALE, WeightedPool.of(MALE_PRESET.withClothes(WeightedPool.empty())),
            EntityCategories.FEMALE, WeightedPool.of(FEMALE_PRESET.withClothes(WeightedPool.empty()))
        ));

        NIGHTSHADE = TexturePresetDataPool.build(BASE_PRESET.withClothes(WeightedPool.of(new ClothingPreset(
                                    WeightedPool.of(CharacterClothesRegistryME.Base.PANTS_NIGHTSHADE),
                                    WeightedPool.of(CharacterClothesRegistryME.Over.SHIRT_NIGHTSHADE),
                                   WeightedPool.of(
            new Weighted<>(TexturePreset.EMPTY, 2),
                                            new Weighted<>(CharacterClothesRegistryME.Extra.SCARF_NIGHTSHADE, 2),
                                            new Weighted<>(CharacterClothesRegistryME.Extra.SCARF_TEAL, 1),
                                            new Weighted<>(CharacterClothesRegistryME.Extra.SCARF_RED, 1)
                                    )
                            ))), Map.of(
            EntityCategories.MALE, WeightedPool.of(MALE_PRESET.withClothes(WeightedPool.empty())),
            EntityCategories.FEMALE, WeightedPool.of(FEMALE_PRESET.withClothes(WeightedPool.empty()))
        ));

        COMMANDER = TexturePresetDataPool.build(BASE_PRESET
                               .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.empty()), Map.of(
            EntityCategories.MALE, WeightedPool.of(ELITE_PRESET.withPatterns(CharacterPatternTypes.SCAR, WeightedPool.of(
                            new Weighted<>(TexturePreset.EMPTY, 30),
                            new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT, 1),
                            new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT, 1)
                    )))
        ));

        WARDEN_OF_THE_GLADE = TexturePresetDataPool.build(BASE_PRESET.withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.empty()), Map.of(
            EntityCategories.MALE, WeightedPool.of(ELITE_PRESET.withPatterns(CharacterPatternTypes.SCAR, WeightedPool.of(
                            new Weighted<>(TexturePreset.EMPTY, 30),
                            new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_LEFT, 1),
                            new Weighted<>(CharacterPatternsRegistryME.Skins.Scar.EYE_RIGHT, 1)
                    )))
        ));
    }
    // endregion
}
