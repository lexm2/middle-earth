package net.sevenstars.middleearth.features.npcs;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.gen.structure.Structure;

import java.util.List;
import java.util.Optional;

public record NpcHousehold(Optional<BlockPos> bed, Optional<BlockPos> bedStand, Optional<BlockPos> store, List<BlockPos> links,
                           Optional<Site> site, int respawnDelay) {
    public static final NpcHousehold EMPTY = new NpcHousehold(Optional.empty(), Optional.empty(), Optional.empty(), List.of(), Optional.empty(), 0);

    public static final Codec<NpcHousehold> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockPos.CODEC.optionalFieldOf("bed").forGetter(NpcHousehold::bed),
            BlockPos.CODEC.optionalFieldOf("stand").forGetter(NpcHousehold::bedStand),
            BlockPos.CODEC.optionalFieldOf("store").forGetter(NpcHousehold::store),
            BlockPos.CODEC.listOf().optionalFieldOf("links", List.of()).forGetter(NpcHousehold::links),
            Site.CODEC.optionalFieldOf("site").forGetter(NpcHousehold::site),
            Codec.INT.optionalFieldOf("respawn_delay", 0).forGetter(NpcHousehold::respawnDelay)
    ).apply(instance, NpcHousehold::new));

    // The structure the bed stands in, found again through its start chunk
    public record Site(RegistryKey<Structure> structure, ChunkPos start) {
        public static final Codec<Site> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                RegistryKey.createCodec(RegistryKeys.STRUCTURE).fieldOf("structure").forGetter(Site::structure),
                ChunkPos.CODEC.fieldOf("start").forGetter(Site::start)
        ).apply(instance, Site::new));
    }
}
