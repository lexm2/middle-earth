package net.sevenstars.middleearth.features.npcs.texturepresets.pools;

import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.ClothingPreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Base;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Eyes;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Body;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Ear;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Head;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

// Goblins, orcs and uruks
public final class GoblinPresets {
    public static final WeightedPool<Identifier> DARK_HAIR = TexturePreset.even(
            CharacterMaterialsRegistryME.Hair.DARK_BROWN_ALMANDINE, CharacterMaterialsRegistryME.Hair.GREASY_ALMANDINE,
            CharacterMaterialsRegistryME.Hair.BLACK_ALMANDINE);
    public static final WeightedPool<ClothingPreset> THONGS = WeightedPool.of(new ClothingPreset(
            TexturePreset.even(Base.THONG_BROWN, Base.THONG_DARK_BROWN), WeightedPool.empty(), WeightedPool.empty()));

    public static final TexturePreset WEAK = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.BODY, Body.SKIN_TO_BONE)
            .withPatterns(NpcRenderedPart.HAIR, dreadlocks(4));

    private GoblinPresets() {
    }

    public static TexturePreset base(WeightedPool<Identifier> skins, WeightedPool<Identifier> eyes, WeightedPool<Identifier> hair) {
        return TexturePreset.BLANK
                .withPatterns(NpcRenderedPart.EAR, Ear.LARGE_POINTY, Ear.WIDE_POINTY, Ear.SQUARE_POINTY)
                .withMaterials(CharacterMaterialTypes.SKIN, skins)
                .withMaterials(CharacterMaterialTypes.EYE, eyes)
                .withMaterials(CharacterMaterialTypes.HAIR, hair)
                .withEmissiveEyes(true);
    }

    public static TexturePreset slim(int baldWeight) {
        return TexturePreset.BLANK
                .withPatterns(NpcRenderedPart.BODY, Body.SLIM)
                .withPatterns(NpcRenderedPart.HAIR, dreadlocks(baldWeight));
    }

    // The brutes and uruks with gold in their hair
    public static TexturePreset gilded(TexturePreset preset) {
        return CommonPresets.burly(preset)
                .withMaterials(
                        CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_GOLD,
                        CharacterMaterialsRegistryME.Hair.GREASY_GOLD, CharacterMaterialsRegistryME.Hair.BLACK_GOLD);
    }

    public static WeightedPool<TexturePreset> smallVariants(TexturePreset preset) {
        return smallVariants(preset
                .withPatterns(NpcRenderedPart.HEAD, Head.GOBLIN_SMALL_WISE, Head.GOBLIN_SMALL_THICK_BROW)
                .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.SMALL_WIDE, Eyes.Eye.COMMON), preset);
    }

    // For a first variant that differs from the usual one
    public static WeightedPool<TexturePreset> smallVariants(TexturePreset first, TexturePreset preset) {
        return WeightedPool.of(
                new Weighted<>(first, 1),
                new Weighted<>(preset
                        .withPatterns(NpcRenderedPart.HEAD, Head.GOBLIN_SMALL)
                        .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.SMALL), 1),
                new Weighted<>(preset
                        .withPatterns(NpcRenderedPart.HEAD, Head.GOBLIN_SMALL_VERY_WIDE)
                        .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.SMALL_WIDE), 1));
    }

    public static WeightedPool<TexturePreset> urukVariants(TexturePreset preset) {
        return WeightedPool.of(
                new Weighted<>(preset
                        .withPatterns(NpcRenderedPart.HEAD, Head.URUK_TALL_DUMB)
                        .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.SMALL_VERY_HIGH_WIDE), 1),
                new Weighted<>(preset
                        .withPatterns(NpcRenderedPart.HEAD, Head.URUK_DUMB)
                        .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.SMALL_HIGH_WIDE, Eyes.Eye.COMMON_HIGH), 1));
    }

    private static WeightedPool<Identifier> dreadlocks(int baldWeight) {
        return TexturePreset.orNone(baldWeight, Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED, Hairs.Hair.BALD_DREADLOCKS_ORNAMENTED,
                Hairs.Hair.BALD_SMALL_DREADLOCKS);
    }
}
