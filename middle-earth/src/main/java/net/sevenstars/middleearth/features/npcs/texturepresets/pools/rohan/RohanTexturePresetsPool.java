package net.sevenstars.middleearth.features.npcs.texturepresets.pools.rohan;

import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.ClothingPreset;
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
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Eyebrow;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

public final class RohanTexturePresetsPool {
    private static final TexturePreset BASE = HumanPresets.BASE
            .withMaterials(CharacterMaterialTypes.SKIN, HumanPresets.TANNED_SKIN)
            .withMaterials(CharacterMaterialTypes.EYE, HumanPresets.EYE_COLOURS_NAVY_SECOND)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.STRAW_ALMANDINE,
                    CharacterMaterialsRegistryME.Hair.STRAW_COPPER, CharacterMaterialsRegistryME.Hair.BLONDE_ALMANDINE,
                    CharacterMaterialsRegistryME.Hair.BLONDE_COPPER, CharacterMaterialsRegistryME.Hair.DIRTY_BLONDE_ALMANDINE,
                    CharacterMaterialsRegistryME.Hair.DIRTY_BLONDE_COPPER, CharacterMaterialsRegistryME.Hair.GINGER_ALMANDINE,
                    CharacterMaterialsRegistryME.Hair.GINGER_COPPER)
            .withClothes(WeightedPool.of(
                    new Weighted<>(new ClothingPreset(CommonPresets.BEIGE_PANTS,
                            TexturePreset.even(
                                    Over.SHIRT_BEIGE, Over.SHORT_CHEMISE_BEIGE, Over.SIMPLE_SHIRT, Over.SHIRT_BURGUNDY,
                                    Over.BROWN_TOWNSMAN_SHIRT),
                            WeightedPool.of(
                                    new Weighted<>(Extra.RED_HOUPPELANDE, 1),
                                    new Weighted<>(TexturePreset.EMPTY, 4))), 2),
                    new Weighted<>(new ClothingPreset(CommonPresets.BEIGE_PANTS,
                            TexturePreset.even(Over.SHIRT_BEIGE, Over.SIMPLE_SHIRT, Over.SHIRT_BURGUNDY),
                            TexturePreset.even(Extra.GREEN_COTTE, TexturePreset.EMPTY)), 1)));

    private static final TexturePreset MALE = HumanPresets.MALE
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.UNI, Eyebrow.BASIC, Eyebrow.LONG, Eyebrow.THICK)
            .withPatterns(NpcRenderedPart.HAIR, Hairs.Hair.SHORT, Hairs.Hair.LONG, Hairs.Hair.UNCUT)
            .withPatterns(NpcRenderedPart.BEARD, TexturePreset.orNone(2, Beard.SHORT, Beard.SINGLE));

    private static final TexturePreset LORD = CommonPresets.burly(MALE)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.STRAW_SILVER,
                    CharacterMaterialsRegistryME.Hair.STRAW_GOLD, CharacterMaterialsRegistryME.Hair.BLONDE_SILVER,
                    CharacterMaterialsRegistryME.Hair.BLONDE_GOLD, CharacterMaterialsRegistryME.Hair.DIRTY_BLONDE_SILVER,
                    CharacterMaterialsRegistryME.Hair.DIRTY_BLONDE_GOLD, CharacterMaterialsRegistryME.Hair.GINGER_SILVER,
                    CharacterMaterialsRegistryME.Hair.GINGER_GOLD)
            .withPatterns(NpcRenderedPart.SCAR, CommonPresets.eyeScars(2));

    private RohanTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.bothSexes(TexturePresetsRegistry.ROHAN_PEASANT, BASE, MALE, HumanPresets.FEMALE);
        registrar.males(TexturePresetsRegistry.ROHAN_SOLDIER, BASE, HumanPresets.blinded(MALE, 18));
        registrar.males(TexturePresetsRegistry.ROHAN_LORD, BASE, LORD);
    }
}
