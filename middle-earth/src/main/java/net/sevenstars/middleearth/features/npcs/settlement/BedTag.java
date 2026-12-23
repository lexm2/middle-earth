package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.jobs.NpcJob;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;

import java.util.List;
import java.util.Optional;

// Links are offsets from a north facing bed head
// No job keeps the class's routine, a class replaces the nest's pool, watch is the shift a shift worker keeps
public record BedTag(RegistryKey<Place> place, String word, Optional<RegistryKey<NpcJob>> job, Optional<RegistryKey<NpcClass>> npcClass,
                     List<BlockPos> links, Optional<Watch> watch) {
    public static final Codec<BedTag> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            RegistryKey.createCodec(DynamicRegistriesME.PLACE).fieldOf("place").forGetter(BedTag::place),
            Codec.STRING.fieldOf("nest").forGetter(BedTag::word),
            RegistryKey.createCodec(DynamicRegistriesME.NPC_JOB).optionalFieldOf("job").forGetter(BedTag::job),
            RegistryKey.createCodec(DynamicRegistriesME.NPC_CLASS).optionalFieldOf("class").forGetter(BedTag::npcClass),
            BlockPos.CODEC.listOf().optionalFieldOf("links", List.of()).forGetter(BedTag::links),
            Watch.CODEC.optionalFieldOf("watch").forGetter(BedTag::watch)
    ).apply(instance, BedTag::new));

    // Where a link offset lands for a bed whose head points this way
    public static BlockPos resolve(BlockPos bed, Direction facing, BlockPos offset) {
        return bed.add(offset.rotate(switch(facing) {
            case EAST -> BlockRotation.CLOCKWISE_90;
            case SOUTH -> BlockRotation.CLOCKWISE_180;
            case WEST -> BlockRotation.COUNTERCLOCKWISE_90;
            default -> BlockRotation.NONE;
        }));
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
