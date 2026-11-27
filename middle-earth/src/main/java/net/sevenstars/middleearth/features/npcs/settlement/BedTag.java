package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.sevenstars.middleearth.MiddleEarth;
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
            Codec.STRING.fieldOf("nest").forGetter(BedTag::word),
            RegistryKey.createCodec(DynamicRegistriesME.NPC_JOB).optionalFieldOf("job").forGetter(BedTag::job),
            RegistryKey.createCodec(DynamicRegistriesME.NPC_CLASS).optionalFieldOf("class").forGetter(BedTag::npcClass),
            BlockPos.CODEC.optionalFieldOf("store").forGetter(BedTag::store),
            BlockPos.CODEC.listOf().optionalFieldOf("links", List.of()).forGetter(BedTag::links)
    ).apply(instance, BedTag::new));
    // On the bed's head half, vanilla and mod beds alike
    public static final AttachmentType<BedTag> TYPE = AttachmentRegistry.createPersistent(MiddleEarth.id("bed_tag"), CODEC);

    // Where a store or link offset lands for a bed whose head points this way
    public static BlockPos resolve(BlockPos bed, Direction facing, BlockPos offset) {
        return bed.add(offset.rotate(switch(facing) {
            case EAST -> BlockRotation.CLOCKWISE_90;
            case SOUTH -> BlockRotation.CLOCKWISE_180;
            case WEST -> BlockRotation.COUNTERCLOCKWISE_90;
            default -> BlockRotation.NONE;
        }));
    }
}
