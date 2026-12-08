package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;
import net.sevenstars.middleearth.features.npcs.jobs.NpcJob;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

// Store and links are offsets from the bed head as if it pointed north.
// No job means the class's own routine. A class replaces the nest's pool.
// The watch says which of the two shifts it keeps, for a host that can roll a shift worker that reads it
public record BedTag(RegistryKey<Place> place, String word, Optional<RegistryKey<NpcJob>> job, Optional<RegistryKey<NpcClass>> npcClass,
                     Optional<BlockPos> store, List<BlockPos> links, Optional<Watch> watch) {
    public static final Codec<BedTag> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            RegistryKey.createCodec(DynamicRegistriesME.PLACE).fieldOf("place").forGetter(BedTag::place),
            Codec.STRING.fieldOf("nest").forGetter(BedTag::word),
            RegistryKey.createCodec(DynamicRegistriesME.NPC_JOB).optionalFieldOf("job").forGetter(BedTag::job),
            RegistryKey.createCodec(DynamicRegistriesME.NPC_CLASS).optionalFieldOf("class").forGetter(BedTag::npcClass),
            BlockPos.CODEC.optionalFieldOf("store").forGetter(BedTag::store),
            BlockPos.CODEC.listOf().optionalFieldOf("links", List.of()).forGetter(BedTag::links),
            Watch.CODEC.optionalFieldOf("watch").forGetter(BedTag::watch)
    ).apply(instance, BedTag::new));

    // Where a store or link offset lands for a bed whose head points this way
    public static BlockPos resolve(BlockPos bed, Direction facing, BlockPos offset) {
        return bed.add(offset.rotate(switch(facing) {
            case EAST -> BlockRotation.CLOCKWISE_90;
            case SOUTH -> BlockRotation.CLOCKWISE_180;
            case WEST -> BlockRotation.COUNTERCLOCKWISE_90;
            default -> BlockRotation.NONE;
        }));
    }

    // Empty when the host's data is whole, otherwise what is wrong. Lookups return null for a key that names nothing.
    // The watch rule is checked only when asked: a host needs a watch exactly when it can roll a class that is not
    // flagged and keeps shifts, since a flagged class keeps night hours and never reads one
    public static Optional<String> problem(BedTag tag, Function<RegistryKey<Place>, Place> places, Function<RegistryKey<NpcClass>, NpcClass> classes,
                                           Function<RegistryKey<NpcJob>, NpcJob> jobs, boolean requireWatch) {
        Place place = places.apply(tag.place());
        Nest<RegistryKey<NpcClass>> nest = place == null ? null : place.nests().get(tag.word());
        if(nest == null)
            return Optional.of(tag.place().getValue() + " has no nest " + tag.word());
        NpcJob job = tag.job().map(jobs).orElse(null);
        if(tag.job().isPresent() && job == null)
            return Optional.of("job " + tag.job().get().getValue() + " is not defined");
        List<RegistryKey<NpcClass>> rolled = tag.npcClass().map(List::of).orElseGet(() -> nest.entries().getEntries().stream().map(Weighted::value).toList());
        boolean shifts = false;
        for(RegistryKey<NpcClass> key : rolled) {
            NpcClass npcClass = classes.apply(key);
            if(npcClass == null)
                return Optional.of("class " + key.getValue() + " is not defined");
            Period period = job != null && job.routine().isPresent() ? job.routine().get().period() : npcClass.routine().period();
            shifts |= period == Period.SHIFTS && !npcClass.shunsSun();
        }
        if(requireWatch && shifts != tag.watch().isPresent())
            return Optional.of(shifts ? "can roll a shift worker but has no watch" : "has a watch but cannot roll a shift worker that reads it");
        return Optional.empty();
    }

    public enum Watch implements StringIdentifiable {
        FIRST("first"),
        SECOND("second");

        public static final Codec<Watch> CODEC = StringIdentifiable.<Watch>createCodec(Watch::values);
        private final String name;

        Watch(String name) {
            this.name = name;
        }

        @Override
        public String asString() {
            return name;
        }
    }
}
