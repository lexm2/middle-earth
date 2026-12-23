package net.sevenstars.middleearth.features.npcs.texturepresets;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.math.random.Random;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.NpcTextureData;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

// A type missing from a map is left to the shared presets, a type with an empty pool is cleared
public record TexturePreset(
        Map<NpcRenderedPart, WeightedPool<Identifier>> patterns,
        Map<CharacterMaterialTypes, WeightedPool<Identifier>> materials,
        WeightedPool<ClothingPreset> clothes,
        WeightedPool<Map<NpcRenderedPart, Identifier>> simplified,
        boolean emissiveEyes) {
    // Picked as "none"
    public static final Identifier EMPTY = Identifier.of("empty");

    // Every entry at weight 1
    public static WeightedPool<Identifier> even(Identifier... ids) {
        return WeightedPool.of(weightedOnce(ids).toList());
    }

    // "none" at its own weight, then every entry at weight 1
    public static WeightedPool<Identifier> orNone(int noneWeight, Identifier... ids) {
        return WeightedPool.of(Stream.concat(Stream.of(new Weighted<>(EMPTY, noneWeight)), weightedOnce(ids)).toList());
    }

    private static Stream<Weighted<Identifier>> weightedOnce(Identifier... ids) {
        return Arrays.stream(ids).map(id -> new Weighted<>(id, 1));
    }

    public static Optional<Identifier> pick(WeightedPool<Identifier> pool, Random random) {
        return pool.getOrEmpty(random).filter(id -> !id.equals(EMPTY));
    }

    public static final Codec<TexturePreset> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(NpcRenderedPart.CODEC, ClothingPreset.POOL_CODEC).fieldOf("patterns").forGetter(TexturePreset::patterns),
            Codec.unboundedMap(CharacterMaterialTypes.CODEC, ClothingPreset.POOL_CODEC).fieldOf("materials").forGetter(TexturePreset::materials),
            WeightedPool.createCodec(ClothingPreset.CODEC).fieldOf("clothes").forGetter(TexturePreset::clothes),
            WeightedPool.createCodec(NpcTextureData.PARTS_CODEC).fieldOf("simplified").forGetter(TexturePreset::simplified),
            Codec.BOOL.fieldOf("emissive_eyes").forGetter(TexturePreset::emissiveEyes)
    ).apply(instance, TexturePreset::new));

    public static final TexturePreset BLANK = new TexturePreset(Map.of(), Map.of(), WeightedPool.empty(), WeightedPool.empty(), false);

    // The with methods replace what the preset had for that type
    public TexturePreset withPatterns(NpcRenderedPart type, WeightedPool<Identifier> pool) {
        return new TexturePreset(overlaid(NpcRenderedPart.class, patterns, Map.of(type, pool)), materials, clothes, simplified, emissiveEyes);
    }

    public TexturePreset withPatterns(NpcRenderedPart type, Identifier... ids) {
        return withPatterns(type, even(ids));
    }

    public TexturePreset withMaterials(CharacterMaterialTypes type, WeightedPool<Identifier> pool) {
        return new TexturePreset(patterns, overlaid(CharacterMaterialTypes.class, materials, Map.of(type, pool)), clothes, simplified, emissiveEyes);
    }

    public TexturePreset withMaterials(CharacterMaterialTypes type, Identifier... ids) {
        return withMaterials(type, even(ids));
    }

    public TexturePreset withClothes(WeightedPool<ClothingPreset> clothes) {
        return new TexturePreset(patterns, materials, clothes, simplified, emissiveEyes);
    }

    public TexturePreset withClothes(ClothingPreset clothes) {
        return withClothes(WeightedPool.of(clothes));
    }

    public TexturePreset withClothes(WeightedPool<Identifier> bases, WeightedPool<Identifier> overs, WeightedPool<Identifier> extras) {
        return withClothes(new ClothingPreset(bases, overs, extras));
    }

    public TexturePreset withSimplified(WeightedPool<Map<NpcRenderedPart, Identifier>> simplified) {
        return new TexturePreset(patterns, materials, clothes, simplified, emissiveEyes);
    }

    public TexturePreset withEmissiveEyes(boolean emissiveEyes) {
        return new TexturePreset(patterns, materials, clothes, simplified, emissiveEyes);
    }

    // The shared preset only fills what this one leaves out
    public TexturePreset filledFrom(TexturePreset shared) {
        return new TexturePreset(
                overlaid(NpcRenderedPart.class, shared.patterns, patterns),
                overlaid(CharacterMaterialTypes.class, shared.materials, materials),
                clothes.isEmpty() ? shared.clothes : clothes,
                simplified.isEmpty() ? shared.simplified : simplified,
                emissiveEyes || shared.emissiveEyes);
    }

    private static <K extends Enum<K>> Map<K, WeightedPool<Identifier>> overlaid(
            Class<K> type, Map<K, WeightedPool<Identifier>> under, Map<K, WeightedPool<Identifier>> over) {
        Map<K, WeightedPool<Identifier>> merged = new EnumMap<>(type);
        merged.putAll(under);
        merged.putAll(over);
        return merged;
    }

    public Optional<Identifier> pattern(NpcRenderedPart type, Random random) {
        return pick(patterns.getOrDefault(type, WeightedPool.empty()), random);
    }

    public Optional<Identifier> material(CharacterMaterialTypes type, Random random) {
        return pick(materials.getOrDefault(type, WeightedPool.empty()), random);
    }
}
