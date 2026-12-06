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
import net.sevenstars.middleearth.resources.datas.common.CharacterPatternTypes;
import net.sevenstars.middleearth.resources.datas.texture_presets.TexturePreset;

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
        Optional<Identifier> skin = preset.material(CharacterMaterialTypes.SKIN, random);
        put(parts, NpcRenderedPart.BODY, id(preset.pattern(CharacterPatternTypes.BODY, random), skin));
        put(parts, NpcRenderedPart.HEAD, id(preset.pattern(CharacterPatternTypes.HEAD, random), skin));
        put(parts, NpcRenderedPart.SCAR, id(preset.pattern(CharacterPatternTypes.SCAR, random), skin));
        put(parts, NpcRenderedPart.EAR, id(preset.pattern(CharacterPatternTypes.EAR, random), skin));
        put(parts, NpcRenderedPart.NOSE, id(preset.pattern(CharacterPatternTypes.NOSE, random), skin));
        put(parts, NpcRenderedPart.FEET, id(preset.pattern(CharacterPatternTypes.FEET, random), skin));
        preset.simplified().getOrEmpty(random).ifPresent(parts::putAll);

        Optional<Identifier> eye = preset.pattern(CharacterPatternTypes.EYE, random);
        Optional<Identifier> eyeMaterial = preset.material(CharacterMaterialTypes.EYE, random);
        put(parts, NpcRenderedPart.EYE, id(eye, eyeMaterial));
        put(parts, NpcRenderedPart.EYE_EMISSIVE, id(eye.map(pattern -> MiddleEarth.appendSuffix(pattern, "_emissive")), eyeMaterial));

        // The atlas has an addon sprite for some hairs and beards only, the renderer skips an id it lacks
        Optional<Identifier> hairMaterial = preset.material(CharacterMaterialTypes.HAIR, random);
        Optional<Identifier> hair = preset.pattern(CharacterPatternTypes.HAIR, random);
        put(parts, NpcRenderedPart.HAIR, id(hair, hairMaterial));
        put(parts, NpcRenderedPart.HAIR_ADDON, id(hair.map(pattern -> MiddleEarth.appendSuffix(pattern, "_addon")), hairMaterial));
        put(parts, NpcRenderedPart.EYEBROW, id(preset.pattern(CharacterPatternTypes.EYEBROW, random), hairMaterial));
        Optional<Identifier> beard = preset.pattern(CharacterPatternTypes.BEARD, random);
        put(parts, NpcRenderedPart.BEARD, id(beard, hairMaterial));
        put(parts, NpcRenderedPart.BEARD_ADDON, id(beard.map(pattern -> MiddleEarth.appendSuffix(pattern, "_addon")), hairMaterial));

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

    private static Optional<Identifier> id(Optional<Identifier> pattern, Optional<Identifier> material) {
        return pattern.flatMap(p -> material.map(m -> MiddleEarth.id(p.getPath() + "_" + m.getPath())));
    }

    private static void put(Map<NpcRenderedPart, Identifier> parts, NpcRenderedPart part, Optional<Identifier> id) {
        id.ifPresent(value -> parts.put(part, value));
    }
}
