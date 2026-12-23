package net.sevenstars.middleearth.features.npcs.texturepresets.pools.longbeards.erebor;

import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.ClothingPreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.CommonPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.HumanPresets;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Base;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Over;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Beard;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Eyebrow;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Body;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Head;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Nose;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

public final class EreborTexturePresetsPool {
    private static final TexturePreset BASE = HumanPresets.BASE
            .withMaterials(CharacterMaterialTypes.SKIN, CommonPresets.FAIR_SKIN)
            .withPatterns(NpcRenderedPart.NOSE, Nose.CUBE)
            .withMaterials(CharacterMaterialTypes.EYE, HumanPresets.EYE_COLOURS)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.COLD_BLACK_COPPER,
                    CharacterMaterialsRegistryME.Hair.BLACK_COPPER, CharacterMaterialsRegistryME.Hair.DARK_BROWN_COPPER,
                    CharacterMaterialsRegistryME.Hair.BROWN_COPPER, CharacterMaterialsRegistryME.Hair.BROWN_BEADS,
                    CharacterMaterialsRegistryME.Hair.GRAY_BEADS, CharacterMaterialsRegistryME.Hair.GRAY_COPPER)
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.BASIC, Eyebrow.SHORT, Eyebrow.THICK, Eyebrow.LONG)
            .withPatterns(NpcRenderedPart.HAIR, Hairs.Hair.PONYTAIL_SHORT_ORNAMENTED, Hairs.Hair.SHARP)
            .withPatterns(NpcRenderedPart.BEARD, Beard.UNCLEAN_ORNAMENTED, Beard.DUAL_LARGE_ORNAMENTED, Beard.DUAL_ORNAMENTED,
                    Beard.LONG_SINGLE_ORNAMENTED)
            .withClothes(CommonPresets.DARK_PANTS,
                    WeightedPool.of(
                            new Weighted<>(Over.BLUE_TUNIC, 1),
                            new Weighted<>(Over.PALE_BLUE_TUNIC, 2),
                            new Weighted<>(Over.SHORT_CHEMISE_RED, 1),
                            new Weighted<>(Over.SHIRT_BURGUNDY, 1)),
                    WeightedPool.empty());

    private static final TexturePreset MALE = CommonPresets.burly(TexturePreset.BLANK)
            .withPatterns(NpcRenderedPart.HEAD, Head.MALE)
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.UNI)
            .withPatterns(NpcRenderedPart.HAIR, TexturePreset.orNone(2, Hairs.Hair.SHORT, Hairs.Hair.BALD_SIDES, Hairs.Hair.TOP_BALDING,
                    Hairs.Hair.SIDE_BALDING))
            .withPatterns(NpcRenderedPart.BEARD, Beard.BROAD, Beard.LARGE, Beard.VERY_LARGE_MUSTACHE, Beard.VERY_LONG);

    private static final TexturePreset FEMALE = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.HEAD, Head.FEMALE)
            .withPatterns(NpcRenderedPart.BODY, Body.FEMALE, Body.SLIM, Body.FAT);

    private static final WeightedPool<Identifier> MIGHTY_PANTS = TexturePreset.even(Base.PANTS_BROWN, Base.PANTS_DARK_BROWN);

    private static final TexturePreset MIGHTY = MALE
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD,
                    CharacterMaterialsRegistryME.Hair.BLACK_GOLD, CharacterMaterialsRegistryME.Hair.DARK_BROWN_GOLD,
                    CharacterMaterialsRegistryME.Hair.BROWN_GOLD, CharacterMaterialsRegistryME.Hair.GRAY_GOLD,
                    CharacterMaterialsRegistryME.Hair.WHITE_GOLD)
            .withPatterns(NpcRenderedPart.BEARD, Beard.CLEAN, Beard.VERY_LONG, Beard.VERY_BROAD, Beard.DUAL_LARGE_ORNAMENTED,
                    Beard.VERY_LARGE_MUSTACHE, Beard.FANCY_MUSTACHE_ORNAMENTED, Beard.LONG_BRAIDS_ORNAMENTED, Beard.CHUNKY_BRAIDS)
            .withClothes(WeightedPool.of(
                    new Weighted<>(new ClothingPreset(
                            MIGHTY_PANTS, TexturePreset.even(Over.SHIRT_BEIGE, Over.SHIRT_BURGUNDY), WeightedPool.empty()), 3),
                    new Weighted<>(new ClothingPreset(MIGHTY_PANTS, WeightedPool.empty(), WeightedPool.empty()), 1)));

    private EreborTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.bothSexes(TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF, BASE, MALE, FEMALE);
        registrar.males(TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF_SOLDIER, BASE, MALE);
        registrar.males(TexturePresetsRegistry.LONGBEARDS_EREBOR_MIGHTY_DWARF, BASE, MIGHTY);
    }
}
