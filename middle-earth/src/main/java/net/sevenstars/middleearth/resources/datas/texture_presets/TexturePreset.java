package net.sevenstars.middleearth.resources.datas.texture_presets;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.math.random.Random;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.NpcTextureData;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

// A type missing from a map is left to the shared presets, a type with an empty pool is cleared
public record TexturePreset(
        Map<CharacterPatternTypes, WeightedPool<Identifier>> patterns,
        Map<CharacterMaterialTypes, WeightedPool<Identifier>> materials,
        WeightedPool<ClothingPreset> clothes,
        WeightedPool<Map<NpcRenderedPart, Identifier>> simplified,
        boolean emissiveEyes) {
    // Picked as "none"
    public static final Identifier EMPTY = Identifier.of("empty");

    public static Optional<Identifier> pick(WeightedPool<Identifier> pool, Random random) {
        return pool.getOrEmpty(random).filter(id -> !id.equals(EMPTY));
    }

    private static final Codec<WeightedPool<Identifier>> POOL_CODEC = WeightedPool.createCodec(Identifier.CODEC);

    public static final Codec<TexturePreset> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(CharacterPatternTypes.CODEC, POOL_CODEC).fieldOf("patterns").forGetter(TexturePreset::patterns),
            Codec.unboundedMap(CharacterMaterialTypes.CODEC, POOL_CODEC).fieldOf("materials").forGetter(TexturePreset::materials),
            WeightedPool.createCodec(ClothingPreset.CODEC).fieldOf("clothes").forGetter(TexturePreset::clothes),
            WeightedPool.createCodec(NpcTextureData.PARTS_CODEC).fieldOf("simplified").forGetter(TexturePreset::simplified),
            Codec.BOOL.fieldOf("emissive_eyes").forGetter(TexturePreset::emissiveEyes)
    ).apply(instance, TexturePreset::new));

    public static final TexturePreset BLANK = new TexturePreset(Map.of(), Map.of(), WeightedPool.empty(), WeightedPool.empty(), false);

    // The with methods replace what the preset had for that type
    public TexturePreset withPatterns(CharacterPatternTypes type, WeightedPool<Identifier> pool) {
        Map<CharacterPatternTypes, WeightedPool<Identifier>> replaced = new EnumMap<>(CharacterPatternTypes.class);
        replaced.putAll(patterns);
        replaced.put(type, pool);
        return new TexturePreset(replaced, materials, clothes, simplified, emissiveEyes);
    }

    public TexturePreset withMaterials(CharacterMaterialTypes type, WeightedPool<Identifier> pool) {
        Map<CharacterMaterialTypes, WeightedPool<Identifier>> replaced = new EnumMap<>(CharacterMaterialTypes.class);
        replaced.putAll(materials);
        replaced.put(type, pool);
        return new TexturePreset(patterns, replaced, clothes, simplified, emissiveEyes);
    }

    public TexturePreset withClothes(WeightedPool<ClothingPreset> clothes) {
        return new TexturePreset(patterns, materials, clothes, simplified, emissiveEyes);
    }

    public TexturePreset withSimplified(WeightedPool<Map<NpcRenderedPart, Identifier>> simplified) {
        return new TexturePreset(patterns, materials, clothes, simplified, emissiveEyes);
    }

    public TexturePreset withEmissiveEyes(boolean emissiveEyes) {
        return new TexturePreset(patterns, materials, clothes, simplified, emissiveEyes);
    }

    // The shared preset only fills what this one leaves out
    public TexturePreset filledFrom(TexturePreset shared) {
        Map<CharacterPatternTypes, WeightedPool<Identifier>> filledPatterns = new EnumMap<>(CharacterPatternTypes.class);
        filledPatterns.putAll(shared.patterns);
        filledPatterns.putAll(patterns);
        Map<CharacterMaterialTypes, WeightedPool<Identifier>> filledMaterials = new EnumMap<>(CharacterMaterialTypes.class);
        filledMaterials.putAll(shared.materials);
        filledMaterials.putAll(materials);
        return new TexturePreset(filledPatterns, filledMaterials,
                clothes.isEmpty() ? shared.clothes : clothes,
                simplified.isEmpty() ? shared.simplified : simplified,
                emissiveEyes || shared.emissiveEyes);
    }

    public Optional<Identifier> pattern(CharacterPatternTypes type, Random random) {
        return pick(patterns.getOrDefault(type, WeightedPool.empty()), random);
    }

    public Optional<Identifier> material(CharacterMaterialTypes type, Random random) {
        return pick(materials.getOrDefault(type, WeightedPool.empty()), random);
    }
}
