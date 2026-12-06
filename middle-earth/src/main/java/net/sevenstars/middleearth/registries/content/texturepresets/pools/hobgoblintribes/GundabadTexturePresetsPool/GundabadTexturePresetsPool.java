package net.sevenstars.middleearth.registries.content.texturepresets.pools.hobgoblintribes.GundabadTexturePresetsPool;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.registries.content.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePreset;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePresetDataPool;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;

import java.util.List;
import java.util.Map;

public class GundabadTexturePresetsPool {
    private final static TexturePreset BASE_PRESET;
    private final static TexturePreset GOBLIN_PRESET;
    private final static TexturePreset HOBGOBLIN_PRESET;

    public final static TexturePresetDataPool GOBLIN;
    public final static TexturePresetDataPool HOBGOBLIN;


    public static List<TexturePresetsRegistry.RegisterableNpcTextureData> fetchAll() {
        return List.of(
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.GUNDABAD_GOBLIN, GOBLIN),
                new TexturePresetsRegistry.RegisterableNpcTextureData(TexturePresetsRegistry.GUNDABAD_HOBGOBLIN, HOBGOBLIN)
        );
    }

    //region [PRESETS]
    static {
        BASE_PRESET = TexturePreset.BLANK
                .withMaterials(CharacterMaterialTypes.SKIN, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.PALE_WHITE, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Skin.LIGHT_GREY, 1)
                ))
                .withPatterns(CharacterPatternTypes.EAR, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.LARGE_POINTY, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.WIDE_POINTY, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Ear.SQUARE_POINTY, 1)
                ))
                .withMaterials(CharacterMaterialTypes.EYE, WeightedPool.of(CharacterMaterialsRegistryME.Eye.ICE))
                .withEmissiveEyes(true)
                .withMaterials(CharacterMaterialTypes.HAIR, WeightedPool.of(
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GREASY_COPPER, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_BEADS, 1),
                    new Weighted<>(CharacterMaterialsRegistryME.Hair.GRAY_COPPER, 1)
                ));

        GOBLIN_PRESET = TexturePreset.BLANK
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(CharacterPatternsRegistryME.Skins.Body.SLIM))
                .withPatterns(CharacterPatternTypes.HAIR, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 3),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Hairs.Hair.BALD_SMALL_DREADLOCKS, 1)
                ));

        HOBGOBLIN_PRESET = GOBLIN_PRESET
                .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.empty())
                .withPatterns(CharacterPatternTypes.EYE, WeightedPool.empty())
                .withPatterns(CharacterPatternTypes.BODY, WeightedPool.of(
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.MUSCULAR, 1),
                    new Weighted<>(CharacterPatternsRegistryME.Skins.Body.FAT, 1)
                ));
    }
    // endregion

    // region [DATAS]
    static {
        GOBLIN = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(
                    new Weighted<>(GOBLIN_PRESET
                            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(
                                new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_WISE, 1),
                                new Weighted<>(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_THICK_BROW, 1)
                            ))
                            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(
                                new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE, 1),
                                new Weighted<>(CharacterPatternsRegistryME.Eyes.Eye.COMMON, 1)
                            )), 1),
                    new Weighted<>(GOBLIN_PRESET
                            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL))
                            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL)), 1),
                    new Weighted<>(GOBLIN_PRESET
                            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.GOBLIN_SMALL_VERY_WIDE))
                            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL_WIDE)), 1)
            )
        ));

        HOBGOBLIN = TexturePresetDataPool.build(BASE_PRESET, Map.of(
            EntityCategories.MALE, WeightedPool.of(
                    new Weighted<>(HOBGOBLIN_PRESET
                            .withPatterns(CharacterPatternTypes.HEAD, WeightedPool.of(CharacterPatternsRegistryME.Skins.Head.URUK_TALL_DUMB))
                            .withPatterns(CharacterPatternTypes.EYE, WeightedPool.of(CharacterPatternsRegistryME.Eyes.Eye.SMALL_VERY_HIGH_WIDE)), 1),
                    new Weighted<>(HOBGOBLIN_PRESET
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
