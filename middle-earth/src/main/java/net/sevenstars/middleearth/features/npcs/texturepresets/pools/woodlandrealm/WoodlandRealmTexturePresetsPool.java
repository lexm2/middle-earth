package net.sevenstars.middleearth.features.npcs.texturepresets.pools.woodlandrealm;

import net.minecraft.registry.RegistryKey;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.ClothingPreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.PresetRegistrar;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetDataPool;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.CommonPresets;
import net.sevenstars.middleearth.features.npcs.texturepresets.pools.ElfPresets;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Base;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Extra;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Over;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Hairs.Eyebrow;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Ear;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

public final class WoodlandRealmTexturePresetsPool {
    private static final TexturePreset BASE = ElfPresets.BASE
            .withPatterns(NpcRenderedPart.EAR, Ear.SMALL)
            .withMaterials(CharacterMaterialTypes.EYE, CharacterMaterialsRegistryME.Eye.BROWN, CharacterMaterialsRegistryME.Eye.GREEN)
            .withMaterials(
                    CharacterMaterialTypes.HAIR, CharacterMaterialsRegistryME.Hair.RED_SILVER,
                    CharacterMaterialsRegistryME.Hair.DARK_BROWN_SILVER, CharacterMaterialsRegistryME.Hair.BLACK_SILVER)
            .withPatterns(NpcRenderedPart.EYEBROW, Eyebrow.BASIC, Eyebrow.SHORT);

    private static final TexturePreset MALE = ElfPresets.MALE
            .withClothes(CommonPresets.DARK_PANTS,
                    TexturePreset.even(Over.SHIRT_BEIGE, Over.SILVER_TUNIC, Over.TAN_TUNIC, Over.SHIRT_BURGUNDY),
                    WeightedPool.empty());

    private static final TexturePreset FEMALE = ElfPresets.FEMALE
            .withClothes(CommonPresets.DARK_PANTS,
                    TexturePreset.even(Over.SHIRT_BEIGE, Over.SHIRT_BURGUNDY),
                    WeightedPool.empty());

    private static final TexturePreset ELITE = ElfPresets.lord(MALE, CharacterMaterialsRegistryME.Hair.RED_SILVER,
            CharacterMaterialsRegistryME.Hair.BLACK_SILVER);

    private static final ClothingPreset SENTINEL_UNIFORM = new ClothingPreset(
            CommonPresets.DARK_PANTS, WeightedPool.of(Over.SHIRT_BURGUNDY), CommonPresets.SCARVES);

    private static final ClothingPreset NIGHTSHADE_UNIFORM = new ClothingPreset(
            WeightedPool.of(Base.PANTS_NIGHTSHADE),
            WeightedPool.of(Over.SHIRT_NIGHTSHADE),
            WeightedPool.of(
                    new Weighted<>(TexturePreset.EMPTY, 2),
                    new Weighted<>(Extra.SCARF_NIGHTSHADE, 2),
                    new Weighted<>(Extra.SCARF_TEAL, 1),
                    new Weighted<>(Extra.SCARF_RED, 1)));

    private WoodlandRealmTexturePresetsPool() {
    }

    public static void register(PresetRegistrar registrar) {
        registrar.bothSexes(TexturePresetsRegistry.WOODLAND_REALM_ELF, BASE, MALE, FEMALE);
        uniformed(registrar, TexturePresetsRegistry.WOODLAND_REALM_SENTINEL, SENTINEL_UNIFORM);
        uniformed(registrar, TexturePresetsRegistry.WOODLAND_REALM_NIGHTSHADE, NIGHTSHADE_UNIFORM);
        registrar.males(TexturePresetsRegistry.WOODLAND_REALM_COMMANDER, BASE, ELITE);
        registrar.males(TexturePresetsRegistry.WOODLAND_REALM_WARDEN_OF_THE_GLADE, BASE, ELITE);
    }

    private static void uniformed(PresetRegistrar registrar, RegistryKey<TexturePresetDataPool> key, ClothingPreset uniform) {
        registrar.bothSexes(key, BASE, MALE.withClothes(uniform), FEMALE.withClothes(uniform));
    }
}
