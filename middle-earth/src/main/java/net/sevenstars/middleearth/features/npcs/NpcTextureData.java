package net.sevenstars.middleearth.features.npcs;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.registries.CharacterClothesRegistryME;
import net.sevenstars.middleearth.resources.datas.common.CharacterMaterialTypes;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePreset;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public record NpcTextureData(Map<NpcRenderedPart, Identifier> parts, boolean emissiveEyes) {
    public static final Codec<Map<NpcRenderedPart, Identifier>> PARTS_CODEC = Codec.unboundedMap(NpcRenderedPart.CODEC, Identifier.CODEC);

    public static final Codec<NpcTextureData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            PARTS_CODEC.fieldOf("parts").forGetter(NpcTextureData::parts),
            Codec.BOOL.fieldOf("emissive_eyes").forGetter(NpcTextureData::emissiveEyes)
    ).apply(instance, NpcTextureData::new));

    public static final PacketCodec<RegistryByteBuf, NpcTextureData> PACKET_CODEC = PacketCodecs.registryCodec(CODEC);

    public static NpcTextureData roll(TexturePreset preset, Random random) {
        Map<NpcRenderedPart, Identifier> parts = new EnumMap<>(NpcRenderedPart.class);
        Map<CharacterMaterialTypes, Optional<Identifier>> materials = new EnumMap<>(CharacterMaterialTypes.class);
        for(CharacterMaterialTypes type : CharacterMaterialTypes.values())
            materials.put(type, preset.material(type, random));
        Map<NpcRenderedPart, Optional<Identifier>> patterns = new EnumMap<>(NpcRenderedPart.class);
        for(NpcRenderedPart part : NpcRenderedPart.values()) {
            if(part.material() != null) {
                Optional<Identifier> pattern = preset.pattern(part, random);
                patterns.put(part, pattern);
                put(parts, part, id(pattern, materials.get(part.material())));
            }
        }
        preset.simplified().getOrEmpty(random).ifPresent(parts::putAll);

        // Only some hairs and beards have an addon sprite, the renderer skips missing ids
        Optional<Identifier> eyeMaterial = materials.get(NpcRenderedPart.EYE.material());
        Optional<Identifier> hairMaterial = materials.get(NpcRenderedPart.HAIR.material());
        putVariant(parts, NpcRenderedPart.EYE_EMISSIVE, patterns.get(NpcRenderedPart.EYE), "_emissive", eyeMaterial);
        putVariant(parts, NpcRenderedPart.HAIR_ADDON, patterns.get(NpcRenderedPart.HAIR), "_addon", hairMaterial);
        putVariant(parts, NpcRenderedPart.BEARD_ADDON, patterns.get(NpcRenderedPart.BEARD), "_addon", hairMaterial);

        preset.clothes().getOrEmpty(random).ifPresent(clothing -> {
            put(parts, NpcRenderedPart.CLOTHING_BASE, TexturePreset.pick(clothing.bases(), random));
            put(parts, NpcRenderedPart.CLOTHING_OVER, TexturePreset.pick(clothing.overs(), random));
            put(parts, NpcRenderedPart.CLOTHING_EXTRA, TexturePreset.pick(clothing.extras(), random));
        });
        // Nothing worn is the brown thong
        if(!parts.containsKey(NpcRenderedPart.CLOTHING_BASE) && !parts.containsKey(NpcRenderedPart.CLOTHING_OVER) && !parts.containsKey(NpcRenderedPart.CLOTHING_EXTRA))
            parts.put(NpcRenderedPart.CLOTHING_BASE, CharacterClothesRegistryME.Base.THONG_BROWN);
        return new NpcTextureData(parts, preset.emissiveEyes());
    }

    // Each part's sprite id in the character atlas
    public Map<NpcRenderedPart, Identifier> sprites() {
        Map<NpcRenderedPart, Identifier> sprites = new EnumMap<>(NpcRenderedPart.class);
        parts.forEach((part, id) -> sprites.put(part, part.sprite(id)));
        return sprites;
    }

    private static Optional<Identifier> id(Optional<Identifier> pattern, Optional<Identifier> material) {
        return pattern.flatMap(p -> material.map(m -> MiddleEarth.id(p.getPath() + "_" + m.getPath())));
    }

    private static void putVariant(Map<NpcRenderedPart, Identifier> parts, NpcRenderedPart part, Optional<Identifier> pattern, String suffix, Optional<Identifier> material) {
        put(parts, part, id(pattern.map(p -> MiddleEarth.appendSuffix(p, suffix)), material));
    }

    private static void put(Map<NpcRenderedPart, Identifier> parts, NpcRenderedPart part, Optional<Identifier> id) {
        id.ifPresent(value -> parts.put(part, value));
    }
}
