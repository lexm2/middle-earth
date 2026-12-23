package net.sevenstars.middleearth.features.npcs.texturepresets.pools.shire;

import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.ClothingPreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.HumanPresets;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Base;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Extra;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Over;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Eyebrow;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Body;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Feet;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Head;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

import static net.sevenstars.middleearth.features.npcs.NpcRenderedPart.SIMPLIFIED_EAR;
import static net.sevenstars.middleearth.features.npcs.NpcRenderedPart.SIMPLIFIED_FEET;
import static net.sevenstars.middleearth.features.npcs.NpcRenderedPart.SIMPLIFIED_HAIR;
import static net.sevenstars.middleearth.features.npcs.NpcRenderedPart.SIMPLIFIED_SKIN;
import static net.sevenstars.middleearth.registries.SimplifiedTexturesME.simplified;

public final class ShireTexturePresetsPool {
    private static final TexturePreset BASE = HumanPresets.BASE
            .withPatterns(NpcRenderedPart.FEET, Feet.NORMAL)
            .withMaterials(CharacterMaterialTypes.SKIN, HumanPresets.TANNED_SKIN)
            .withMaterials(CharacterMaterialTypes.EYE, HumanPresets.EYE_COLOURS_NAVY_SECOND)
            .withMaterials(CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.BROWN_BEADS,
                    CharacterMaterialsRegistryME.Hair.DARK_BROWN_BEADS, CharacterMaterialsRegistryME.Hair.DIRTY_BROWN_BEADS,
                    CharacterMaterialsRegistryME.Hair.GREASY_BEADS, CharacterMaterialsRegistryME.Hair.DIRTY_BLONDE_BEADS,
                    CharacterMaterialsRegistryME.Hair.BLONDE_BEADS, CharacterMaterialsRegistryME.Hair.GRAY_BEADS);

    private static final ClothingPreset VILLAGE_CLOTHES = outfit(WeightedPool.of(
            new Weighted<>(Extra.OVERALLS_BROWN, 2),
            new Weighted<>(Extra.OVERALLS_TAN, 2),
            new Weighted<>(Extra.BROWN_TOWNSMAN_SHIRT_SHORT, 1),
            new Weighted<>(Extra.GREEN_TOWNSMAN_SHIRT_SHORT, 1),
            new Weighted<>(Extra.SHORT_RED_COTTE, 1),
            new Weighted<>(Extra.YELLOW_TOWNSMAN_SHIRT_SHORT, 1),
            new Weighted<>(Over.SHIRT_BEIGE, 3),
            new Weighted<>(TexturePreset.EMPTY, 1)));

    private static final TexturePreset MALE = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.HEAD, Head.MALE)
            .withPatterns(NpcRenderedPart.BODY, Body.FAT, Body.SLIM)
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.BASIC, Eyebrow.LONG, Eyebrow.THICK)
            .withPatterns(NpcRenderedPart.HAIR, WeightedPool.of(
                    new Weighted<>(Hairs.Hair.SHORT, 1),
                    new Weighted<>(Hairs.Hair.BOWL, 1),
                    new Weighted<>(Hairs.Hair.SHARP, 1),
                    new Weighted<>(Hairs.Hair.SHIRE_SHAG, 3)))
            .withClothes(VILLAGE_CLOTHES)
            .withSimplified(WeightedPool.of(
                    new Weighted<>(simplified("shire", "male", "ma", SIMPLIFIED_SKIN, SIMPLIFIED_EAR, SIMPLIFIED_FEET), 2),
                    new Weighted<>(simplified("shire", "male", "mb", SIMPLIFIED_SKIN, SIMPLIFIED_EAR, SIMPLIFIED_FEET), 1)));

    private static final TexturePreset FEMALE = TexturePreset.BLANK
            .withPatterns(NpcRenderedPart.HEAD, Head.FEMALE)
            .withPatterns(NpcRenderedPart.BODY, Body.FEMALE)
            .withPatterns(NpcRenderedPart.HAIR, Hairs.Hair.SHIRE_SHAG, Hairs.Hair.SEMI_LONG)
            .withClothes(VILLAGE_CLOTHES)
            .withSimplified(WeightedPool.of(
                    new Weighted<>(simplified("shire", "female", "fa", SIMPLIFIED_SKIN, SIMPLIFIED_EAR, SIMPLIFIED_FEET,
                            SIMPLIFIED_HAIR), 1),
                    new Weighted<>(simplified("shire", "female", "fb", SIMPLIFIED_SKIN, SIMPLIFIED_EAR, SIMPLIFIED_FEET,
                            SIMPLIFIED_HAIR), 2)));

    private static final TexturePreset SHIRRIFF = MALE
            .withClothes(outfit(TexturePreset.even(
                    Extra.BROWN_TOWNSMAN_SHIRT_SHORT, Extra.GREEN_TOWNSMAN_SHIRT_SHORT, Extra.YELLOW_TOWNSMAN_SHIRT_SHORT)))
            .withPatterns(NpcRenderedPart.BODY, Body.FAT);

    private ShireTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.bothSexes(TexturePresetsRegistry.SHIRE_PEASANT, BASE, MALE, FEMALE);
        registrar.males(TexturePresetsRegistry.SHIRE_MILITIA, BASE, MALE);
        registrar.males(TexturePresetsRegistry.SHIRE_SHIRRIFF, BASE, SHIRRIFF);
    }

    private static ClothingPreset outfit(WeightedPool<Identifier> extras) {
        return new ClothingPreset(
                TexturePreset.even(Base.SHORT_PANTS_BROWN, Base.SHORT_PANTS_TAN),
                TexturePreset.even(Over.SHORT_CHEMISE_WHITE, Over.SHORT_CHEMISE_BEIGE),
                extras);
    }
}
