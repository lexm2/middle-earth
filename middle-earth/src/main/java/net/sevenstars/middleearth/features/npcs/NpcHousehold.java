package net.sevenstars.middleearth.features.npcs;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;

import java.util.List;
import java.util.Optional;

public record NpcHousehold(Optional<BlockPos> bed, Optional<BlockPos> bedStand, Optional<BlockPos> store, List<BlockPos> links) {
    public static final NpcHousehold EMPTY = new NpcHousehold(Optional.empty(), Optional.empty(), Optional.empty(), List.of());

    public static final Codec<NpcHousehold> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockPos.CODEC.optionalFieldOf("bed").forGetter(NpcHousehold::bed),
            BlockPos.CODEC.optionalFieldOf("stand").forGetter(NpcHousehold::bedStand),
            BlockPos.CODEC.optionalFieldOf("store").forGetter(NpcHousehold::store),
            BlockPos.CODEC.listOf().optionalFieldOf("links", List.of()).forGetter(NpcHousehold::links)
    ).apply(instance, NpcHousehold::new));
}
