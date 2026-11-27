package net.sevenstars.middleearth.resources.datas.texture_presets;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.api.dtos.WeightedIdentifier;

import java.util.List;

public record ClothingPreset(WeightedPool<Identifier> bases, WeightedPool<Identifier> overs, WeightedPool<Identifier> extras) {
    private static final Codec<WeightedPool<Identifier>> POOL_CODEC = WeightedPool.createCodec(Identifier.CODEC);

    public static final Codec<ClothingPreset> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            POOL_CODEC.fieldOf("bases").forGetter(ClothingPreset::bases),
            POOL_CODEC.fieldOf("overs").forGetter(ClothingPreset::overs),
            POOL_CODEC.fieldOf("extras").forGetter(ClothingPreset::extras)
    ).apply(instance, ClothingPreset::new));

    public static ClothingPreset of(List<WeightedIdentifier> bases, List<WeightedIdentifier> overs, List<WeightedIdentifier> extras) {
        return new ClothingPreset(TexturePreset.pool(bases), TexturePreset.pool(overs), TexturePreset.pool(extras));
    }
}
