package net.sevenstars.middleearth.features.npcs.texturepresets.pools.brigand;

import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.CommonPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.HumanPresets;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Beard;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Eyebrow;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Scar;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

public final class BrigandTexturePresetsPool {
    private static final TexturePreset BASE = HumanPresets.BASE
            .withMaterials(CharacterMaterialTypes.SKIN, Skin.PALE, Skin.BEIGE, Skin.TAN_DESATURATED, Skin.DARK_BEIGE)
            .withMaterials(
                    CharacterMaterialTypes.EYE, CharacterMaterialsRegistryME.Eye.GREEN, CharacterMaterialsRegistryME.Eye.DARK_GREEN,
                    CharacterMaterialsRegistryME.Eye.BLACK, CharacterMaterialsRegistryME.Eye.BROWN)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_SILVER,
                    CharacterMaterialsRegistryME.Hair.GREASY_SILVER, CharacterMaterialsRegistryME.Hair.GRAY_BEADS,
                    CharacterMaterialsRegistryME.Hair.BROWN_SILVER, CharacterMaterialsRegistryME.Hair.BROWN_BEADS,
                    CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER, CharacterMaterialsRegistryME.Hair.BLACK_SILVER,
                    CharacterMaterialsRegistryME.Hair.COLD_BLACK_SILVER)
            .withClothes(CommonPresets.ROUGH_CLOTHES);

    private static final TexturePreset MALE = HumanPresets.MALE
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.UNI, Eyebrow.LONG, Eyebrow.THICK)
            .withPatterns(NpcRenderedPart.HAIR, TexturePreset.EMPTY, Hairs.Hair.SHORT, Hairs.Hair.BALD_SIDES, Hairs.Hair.TOP_BALDING,
                    Hairs.Hair.SIDE_BALDING, Hairs.Hair.BOWL)
            .withPatterns(NpcRenderedPart.BEARD, TexturePreset.orNone(3, Beard.SHORT));

    private static final TexturePreset CHIEF = CommonPresets.burly(MALE)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_GOLD,
                    CharacterMaterialsRegistryME.Hair.GREASY_GOLD, CharacterMaterialsRegistryME.Hair.GRAY_GOLD,
                    CharacterMaterialsRegistryME.Hair.BROWN_GOLD, CharacterMaterialsRegistryME.Hair.DARK_BROWN_GOLD,
                    CharacterMaterialsRegistryME.Hair.BLACK_GOLD, CharacterMaterialsRegistryME.Hair.COLD_BLACK_GOLD,
                    CharacterMaterialsRegistryME.Hair.WHITE_GOLD)
            .withPatterns(NpcRenderedPart.HAIR, TexturePreset.orNone(5, Hairs.Hair.SHORT, Hairs.Hair.BALD_SIDES, Hairs.Hair.TOP_BALDING,
                    Hairs.Hair.SIDE_BALDING))
            .withPatterns(NpcRenderedPart.SCAR, CommonPresets.eyeScars(2));

    private BrigandTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.bothSexes(TexturePresetsRegistry.BRIGAND_THUG, BASE, MALE, HumanPresets.FEMALE);
        registrar.bothSexes(TexturePresetsRegistry.BRIGAND_MERCENARY, BASE, MALE, HumanPresets.FEMALE);
        registrar.males(TexturePresetsRegistry.BRIGAND_CHIEF, BASE, HumanPresets.blinded(CHIEF, 1, chiefScars(2, 1), chiefScars(1, 2)));
    }

    private static WeightedPool<Identifier> chiefScars(int leftWeight, int rightWeight) {
        return WeightedPool.of(
                new Weighted<>(TexturePreset.EMPTY, 2),
                new Weighted<>(Scar.EYE_LEFT, leftWeight),
                new Weighted<>(Scar.EYE_RIGHT, rightWeight));
    }
}
