package net.sevenstars.middleearth.resources.datas.texture_presets;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.math.random.Random;
import net.sevenstars.api.dtos.WeightedIdentifier;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.NpcTextureData;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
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

    public static WeightedIdentifier empty() {
        return new WeightedIdentifier(EMPTY);
    }

    static WeightedPool<Identifier> pool(List<WeightedIdentifier> entries) {
        WeightedPool.Builder<Identifier> pool = WeightedPool.builder();
        entries.forEach(entry -> pool.add(entry.getItem(), entry.getWeight()));
        return pool.build();
    }

    public Optional<Identifier> pattern(CharacterPatternTypes type, Random random) {
        return pick(patterns.getOrDefault(type, WeightedPool.empty()), random);
    }

    public Optional<Identifier> material(CharacterMaterialTypes type, Random random) {
        return pick(materials.getOrDefault(type, WeightedPool.empty()), random);
    }

    public static Builder builder() {
        return new Builder();
    }

    // Build-time form with the fluent verbs the pool files use
    public static class Builder {
        private final Map<CharacterPatternTypes, List<WeightedIdentifier>> patterns = new EnumMap<>(CharacterPatternTypes.class);
        private final Map<CharacterMaterialTypes, List<WeightedIdentifier>> materials = new EnumMap<>(CharacterMaterialTypes.class);
        private final List<Weighted<ClothingPreset>> clothes = new ArrayList<>();
        private final List<Weighted<SimplifiedTexturePreset>> simplified = new ArrayList<>();
        private boolean emissiveEyes;

        public Builder withPatterns(CharacterPatternTypes type, List<WeightedIdentifier> entries) {
            List<WeightedIdentifier> list = patterns.computeIfAbsent(type, key -> new ArrayList<>());
            // null stands for none
            entries.forEach(entry -> list.add(entry == null ? empty() : entry));
            return this;
        }

        public Builder clearPatterns(CharacterPatternTypes type) {
            patterns.put(type, new ArrayList<>());
            return this;
        }

        public Builder withMaterials(CharacterMaterialTypes type, List<WeightedIdentifier> entries) {
            materials.computeIfAbsent(type, key -> new ArrayList<>()).addAll(entries);
            return this;
        }

        public Builder clearMaterials(CharacterMaterialTypes type) {
            materials.put(type, new ArrayList<>());
            return this;
        }

        public Builder withClothes(List<Weighted<ClothingPreset>> entries) {
            clothes.addAll(entries);
            return this;
        }

        public Builder clearClothes() {
            clothes.clear();
            return this;
        }

        public Builder withSimplifiedTextures(List<Weighted<SimplifiedTexturePreset>> entries) {
            simplified.addAll(entries);
            return this;
        }

        public Builder withEmissiveEyes(boolean emissiveEyes) {
            this.emissiveEyes = emissiveEyes;
            return this;
        }

        public Builder copy() {
            Builder copy = new Builder();
            patterns.forEach((type, entries) -> copy.patterns.put(type, new ArrayList<>(entries)));
            materials.forEach((type, entries) -> copy.materials.put(type, new ArrayList<>(entries)));
            copy.clothes.addAll(clothes);
            copy.simplified.addAll(simplified);
            copy.emissiveEyes = emissiveEyes;
            return copy;
        }

        // Shared presets only fill what this one leaves out
        public TexturePreset build(List<Builder> shared) {
            Builder merged = copy();
            for(Builder other : shared) {
                other.patterns.forEach(merged.patterns::putIfAbsent);
                other.materials.forEach(merged.materials::putIfAbsent);
                if(merged.clothes.isEmpty())
                    merged.clothes.addAll(other.clothes);
                if(merged.simplified.isEmpty())
                    merged.simplified.addAll(other.simplified);
                merged.emissiveEyes |= other.emissiveEyes;
            }
            Map<CharacterPatternTypes, WeightedPool<Identifier>> patternPools = new EnumMap<>(CharacterPatternTypes.class);
            merged.patterns.forEach((type, entries) -> patternPools.put(type, pool(entries)));
            Map<CharacterMaterialTypes, WeightedPool<Identifier>> materialPools = new EnumMap<>(CharacterMaterialTypes.class);
            merged.materials.forEach((type, entries) -> materialPools.put(type, pool(entries)));
            WeightedPool<Map<NpcRenderedPart, Identifier>> simplifiedPool = WeightedPool.of(merged.simplified.stream().map(look -> look.transform(preset -> preset.parts)).toList());
            return new TexturePreset(patternPools, materialPools, WeightedPool.of(merged.clothes), simplifiedPool, merged.emissiveEyes);
        }
    }
}
