package net.sevenstars.middleearth.features.npcs.texturepresets.pools;

import net.minecraft.util.Identifier;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.texturepresets.ClothingPreset;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Base;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Extra;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME.Over;
import net.sevenstars.middleearth.registries.CharacterMaterialsRegistryME.Skin;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Body;
import net.sevenstars.middleearth.registries.CharacterPatternsRegistryME.Skins.Scar;

// Pieces more than one kind of folk uses
public final class CommonPresets {
    public static final WeightedPool<Identifier> FAIR_SKIN = TexturePreset.even(Skin.PALE, Skin.BEIGE);
    public static final WeightedPool<Identifier> DARK_PANTS = TexturePreset.even(Base.PANTS_DARK_BROWN, Base.PANTS_BROWN);
    public static final WeightedPool<Identifier> BEIGE_PANTS = TexturePreset.even(Base.PANTS_BEIGE, Base.PANTS_BROWN);
    public static final WeightedPool<Identifier> SCARVES = TexturePreset.even(Extra.SCARF_DARK_BROWN, Extra.SCARF_BROWN);
    public static final ClothingPreset ROUGH_CLOTHES = new ClothingPreset(
            TexturePreset.even(Base.PANTS_DARK_BROWN, Base.PANTS_BROWN, Base.PANTS_BEIGE),
            TexturePreset.even(Over.SHIRT_BURGUNDY, Over.SHIRT_BEIGE),
            SCARVES);

    private CommonPresets() {
    }

    public static TexturePreset burly(TexturePreset preset) {
        return preset.withPatterns(NpcRenderedPart.BODY, Body.MUSCULAR, Body.FAT);
    }

    public static WeightedPool<Identifier> eyeScars(int noneWeight) {
        return TexturePreset.orNone(noneWeight, Scar.EYE_LEFT, Scar.EYE_RIGHT);
    }
}
