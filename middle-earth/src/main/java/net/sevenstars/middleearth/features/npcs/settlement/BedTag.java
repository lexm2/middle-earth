package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.jobs.NpcJob;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;

import java.util.List;
import java.util.Optional;

// Store and links are offsets from the bed head as if it pointed north.
// No job means the class's own routine. A class replaces the nest's pool
public record BedTag(RegistryKey<Place> place, String word, Optional<RegistryKey<NpcJob>> job, Optional<RegistryKey<NpcClass>> npcClass,
                     Optional<BlockPos> store, List<BlockPos> links) {
    public static final Codec<BedTag> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            RegistryKey.createCodec(DynamicRegistriesME.PLACE).fieldOf("place").forGetter(BedTag::place),
            Codec.STRING.fieldOf("type").forGetter(BedTag::word),
            RegistryKey.createCodec(DynamicRegistriesME.NPC_JOB).optionalFieldOf("role").forGetter(BedTag::job),
            RegistryKey.createCodec(DynamicRegistriesME.NPC_CLASS).optionalFieldOf("npc_class").forGetter(BedTag::npcClass),
            BlockPos.CODEC.optionalFieldOf("store").forGetter(BedTag::store),
            BlockPos.CODEC.listOf().optionalFieldOf("links", List.of()).forGetter(BedTag::links)
    ).apply(instance, BedTag::new));
}
