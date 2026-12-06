package net.sevenstars.middleearth.features.npcs;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;

import java.util.List;
import java.util.Optional;

public record NpcHousehold(Optional<BlockPos> bed, Optional<BlockPos> bedStand, Optional<BlockPos> store, List<BlockPos> links,
                           Optional<Refuge> refuge, int respawnDelay) {
    public static final NpcHousehold EMPTY = new NpcHousehold(Optional.empty(), Optional.empty(), Optional.empty(), List.of(), Optional.empty(), 0);

    public static final Codec<NpcHousehold> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockPos.CODEC.optionalFieldOf("bed").forGetter(NpcHousehold::bed),
            BlockPos.CODEC.optionalFieldOf("stand").forGetter(NpcHousehold::bedStand),
            BlockPos.CODEC.optionalFieldOf("store").forGetter(NpcHousehold::store),
            BlockPos.CODEC.listOf().optionalFieldOf("links", List.of()).forGetter(NpcHousehold::links),
            Refuge.CODEC.optionalFieldOf("refuge").forGetter(NpcHousehold::refuge),
            Codec.INT.optionalFieldOf("respawn_delay", 0).forGetter(NpcHousehold::respawnDelay)
    ).apply(instance, NpcHousehold::new));
}
