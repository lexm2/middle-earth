package net.sevenstars.middleearth.features.npcs.texturepresets.pools.dale;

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
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Beard;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

public final class DaleTexturePresetsPool {
    private static final TexturePreset BASE = HumanPresets.BASE
            .withMaterials(CharacterMaterialTypes.SKIN, CommonPresets.FAIR_SKIN)
            .withMaterials(CharacterMaterialTypes.EYE, HumanPresets.EYE_COLOURS)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.GRAY_COPPER,
                    CharacterMaterialsRegistryME.Hair.GREASY_COPPER, CharacterMaterialsRegistryME.Hair.BROWN_COPPER,
                    CharacterMaterialsRegistryME.Hair.DARK_BROWN_COPPER)
            .withClothes(CommonPresets.DARK_PANTS,
                    TexturePreset.even(
                            Over.SHIRT_BEIGE, Over.SIMPLE_SHIRT, Over.SHORT_CHEMISE_RED, Over.SHIRT_BURGUNDY, Over.BROWN_TOWNSMAN_SHIRT),
                    TexturePreset.even(Extra.RED_HOUPPELANDE, Extra.PURPLE_HOUPPELANDE, Extra.RICH_HOUPPELANDE, TexturePreset.EMPTY));

    private static final TexturePreset MALE = HumanPresets.MALE
            .withPatterns(NpcRenderedPart.HAIR, TexturePreset.EMPTY, Hairs.Hair.SHORT, Hairs.Hair.SHARP, Hairs.Hair.BALD_SIDES,
                    Hairs.Hair.TOP_BALDING, Hairs.Hair.SIDE_BALDING, Hairs.Hair.BOWL)
            .withPatterns(NpcRenderedPart.BEARD, WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 8),
                    new Weighted<>(Beard.SHORT, 2),
                    new Weighted<>(Beard.FANCY_MUSTACHE_ORNAMENTED, 1),
                    new Weighted<>(Beard.SEMI_LONG, 2),
                    new Weighted<>(Beard.SINGLE, 1)));

    private static final TexturePreset LORD = CommonPresets.burly(MALE)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.BROWN_GOLD,
                    CharacterMaterialsRegistryME.Hair.DARK_BROWN_GOLD, CharacterMaterialsRegistryME.Hair.BLACK_GOLD,
                    CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD, CharacterMaterialsRegistryME.Hair.GRAY_GOLD)
            .withPatterns(NpcRenderedPart.HAIR, Hairs.Hair.SHORT, Hairs.Hair.SHARP, Hairs.Hair.SEMI_LONG, Hairs.Hair.BALD_SIDES,
                    Hairs.Hair.TOP_BALDING, Hairs.Hair.SIDE_BALDING)
            .withPatterns(NpcRenderedPart.SCAR, CommonPresets.eyeScars(18));

    private DaleTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.bothSexes(TexturePresetsRegistry.DALE_PEASANT, BASE, MALE, HumanPresets.FEMALE);
        registrar.males(TexturePresetsRegistry.DALE_SOLDIER, BASE, HumanPresets.blinded(MALE, 38));
        registrar.males(TexturePresetsRegistry.DALE_LORD, BASE, LORD);
    }
}
