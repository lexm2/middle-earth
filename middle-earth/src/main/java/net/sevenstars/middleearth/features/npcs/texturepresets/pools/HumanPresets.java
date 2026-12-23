package net.sevenstars.middleearth.features.npcs.texturepresets.pools;

import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Eyes;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Beard;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Eyebrow;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Body;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Ear;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Head;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Scar;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

// Men, and the dwarves and hobbits who share their base
public final class HumanPresets {
    public static final WeightedPool<Identifier> TANNED_SKIN = TexturePreset.even(Skin.PALE, Skin.BEIGE, Skin.TAN);
    // Two orders of the same colours, kept apart so the generated data does not change
    public static final WeightedPool<Identifier> EYE_COLOURS = TexturePreset.even(
            CharacterMaterialsRegistryME.Eye.BLUE, CharacterMaterialsRegistryME.Eye.GREEN, CharacterMaterialsRegistryME.Eye.DARK_GREEN,
            CharacterMaterialsRegistryME.Eye.BLACK, CharacterMaterialsRegistryME.Eye.NAVY, CharacterMaterialsRegistryME.Eye.BROWN);
    public static final WeightedPool<Identifier> EYE_COLOURS_NAVY_SECOND = TexturePreset.even(
            CharacterMaterialsRegistryME.Eye.BLUE, CharacterMaterialsRegistryME.Eye.NAVY, CharacterMaterialsRegistryME.Eye.GREEN,
            CharacterMaterialsRegistryME.Eye.DARK_GREEN, CharacterMaterialsRegistryME.Eye.BLACK, CharacterMaterialsRegistryME.Eye.BROWN);

    public static final TexturePreset BASE = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.EAR, Ear.SQUARE, Ear.NORMAL)
            .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.COMMON)
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.BASIC);

    public static final TexturePreset MALE = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.HEAD, Head.MALE)
            .withPatterns(NpcRenderedPart.BODY, Body.MUSCULAR, Body.FAT, Body.SKIN_TO_BONE)
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.BASIC, Eyebrow.LONG, Eyebrow.THICK);

    public static final TexturePreset FEMALE = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.HEAD, Head.FEMALE)
            .withPatterns(NpcRenderedPart.BODY, Body.SLIM, Body.SKIN_TO_BONE)
            .withPatterns(NpcRenderedPart.HAIR, Hairs.Hair.LONG, Hairs.Hair.UNCUT, Hairs.Hair.SEMI_LONG);

    public static final Identifier[] NUMENOREAN_HAIR = {
            Hairs.Hair.SHARP, Hairs.Hair.BOWL, Hairs.Hair.LONG, Hairs.Hair.SEMI_LONG};

    private HumanPresets() {
    }

    // Scarred on the blind side
    public static WeightedPool<TexturePreset> blinded(TexturePreset preset, int sightedWeight) {
        return blinded(preset, sightedWeight, TexturePreset.even(Scar.EYE_LEFT), TexturePreset.even(Scar.EYE_RIGHT));
    }

    // The preset as it is, or blind in either eye at weight 1 each
    public static WeightedPool<TexturePreset> blinded(
            TexturePreset preset, int sightedWeight, WeightedPool<Identifier> leftScars, WeightedPool<Identifier> rightScars) {
        return WeightedPool.of(
                new Weighted<>(preset, sightedWeight),
                new Weighted<>(preset
                        .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.BLIND_LEFT)
                        .withPatterns(NpcRenderedPart.SCAR, leftScars), 1),
                new Weighted<>(preset
                        .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.BLIND_RIGHT)
                        .withPatterns(NpcRenderedPart.SCAR, rightScars), 1));
    }

    public static TexturePreset blackNumenorean(WeightedPool<Identifier> hair, int beardlessWeight) {
        return TexturePreset.BLANK
                .withMaterials(CharacterMaterialTypes.EYE, CharacterMaterialsRegistryME.Eye.BROWN)
                .withPatterns(NpcRenderedPart.EYE, Eyes.Eye.COMMON)
                .withMaterials(CharacterMaterialTypes.SKIN, Skin.TAN, Skin.TAN_DESATURATED)
                .withPatterns(NpcRenderedPart.BODY, Body.MUSCULAR, Body.SLIM)
                .withPatterns(NpcRenderedPart.HEAD, Head.MALE)
                .withPatterns(NpcRenderedPart.EAR, Ear.POINTY)
                .withMaterials(
                        CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.GREASY_GOLD,
                        CharacterMaterialsRegistryME.Hair.BLACK_GOLD)
                .withPatterns(NpcRenderedPart.HAIR, hair)
                .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.BASIC, Eyebrow.SHORT)
                .withPatterns(NpcRenderedPart.BEARD, TexturePreset.orNone(beardlessWeight, Beard.SHORT));
    }
}
