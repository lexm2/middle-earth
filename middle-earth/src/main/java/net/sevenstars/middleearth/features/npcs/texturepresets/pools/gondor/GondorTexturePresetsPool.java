package net.sevenstars.middleearth.features.npcs.texturepresets.pools.gondor;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.CommonPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.HumanPresets;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Extra;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Over;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Beard;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

import static net.sevenstars.middleearth.features.npcs.NpcRenderedPart.SIMPLIFIED_HAIR;
import static net.sevenstars.middleearth.features.npcs.NpcRenderedPart.SIMPLIFIED_SKIN;
import static net.sevenstars.middleearth.registries.SimplifiedTexturesME.simplified;

public final class GondorTexturePresetsPool {
    private static final TexturePreset BASE = HumanPresets.BASE
            .withMaterials(CharacterMaterialTypes.SKIN, Skin.PALE, Skin.BEIGE, Skin.TAN, Skin.TAN_DESATURATED)
            .withMaterials(CharacterMaterialTypes.EYE, HumanPresets.EYE_COLOURS)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.GREASY_SILVER,
                    CharacterMaterialsRegistryME.Hair.GRAY_BEADS, CharacterMaterialsRegistryME.Hair.BLACK_SILVER,
                    CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER, CharacterMaterialsRegistryME.Hair.COLD_BLACK_SILVER)
            .withClothes(CommonPresets.DARK_PANTS,
                    WeightedPool.of(
                            new Weighted<>(Over.SHIRT_BEIGE, 1),
                            new Weighted<>(Over.SHORT_CHEMISE_GRAY, 2),
                            new Weighted<>(Over.SHORT_CHEMISE_RED, 1),
                            new Weighted<>(Over.SHIRT_BURGUNDY, 1),
                            new Weighted<>(Over.BROWN_TOWNSMAN_SHIRT, 1)),
                    TexturePreset.even(Extra.RED_HOUPPELANDE, Extra.GONDORIAN_TABBARD, Extra.GONDORIAN_TABBARD_OPEN, TexturePreset.EMPTY));

    private static final TexturePreset MALE = HumanPresets.MALE
            .withPatterns(NpcRenderedPart.HAIR, TexturePreset.EMPTY, Hairs.Hair.SHORT, Hairs.Hair.SHARP, Hairs.Hair.BOWL,
                    Hairs.Hair.SEMI_LONG, Hairs.Hair.TOP_BALDING, Hairs.Hair.FLAT_LONG)
            .withPatterns(NpcRenderedPart.BEARD, TexturePreset.orNone(7, Beard.SHORT))
            .withSimplified(WeightedPool.of(
                    new Weighted<>(simplified("gondor", "male", "ma", SIMPLIFIED_SKIN), 1),
                    new Weighted<>(simplified("gondor", "male", "mb", SIMPLIFIED_SKIN), 1)));

    private static final TexturePreset FEMALE = HumanPresets.FEMALE
            .withSimplified(WeightedPool.of(
                    new Weighted<>(simplified("gondor", "female", "fa", SIMPLIFIED_SKIN, SIMPLIFIED_HAIR), 1),
                    new Weighted<>(simplified("gondor", "female", "fb", SIMPLIFIED_SKIN, SIMPLIFIED_HAIR), 1)))
            .withClothes(CommonPresets.BEIGE_PANTS,
                    TexturePreset.even(
                            Over.SHIRT_BURGUNDY, Over.SHORT_CHEMISE_BEIGE, Over.SHORT_CHEMISE_RED, Over.DRESS_BURGUNDY_AND_WHITE),
                    WeightedPool.empty());

    private static final TexturePreset LORD = CommonPresets.burly(MALE)
            .withMaterials(
                    CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.WHITE_GOLD, CharacterMaterialsRegistryME.Hair.BLACK_GOLD,
                    CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD)
            .withPatterns(NpcRenderedPart.HAIR, TexturePreset.orNone(5, Hairs.Hair.SHORT, Hairs.Hair.SHARP, Hairs.Hair.SEMI_LONG,
                    Hairs.Hair.TOP_BALDING, Hairs.Hair.SIDE_BALDING))
            .withPatterns(NpcRenderedPart.SCAR, CommonPresets.eyeScars(18));

    private GondorTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.bothSexes(TexturePresetsRegistry.GONDOR_PEASANT, BASE, MALE, FEMALE);
        registrar.males(TexturePresetsRegistry.GONDOR_SOLDIER, BASE, MALE);
        registrar.males(TexturePresetsRegistry.GONDOR_LORD, BASE, LORD);
    }
}
