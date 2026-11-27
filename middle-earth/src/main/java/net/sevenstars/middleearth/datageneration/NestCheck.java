package net.sevenstars.middleearth.datageneration;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtSizeTracker;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.npcs.settlement.BedTag;
import net.sevenstars.middleearth.features.npcs.settlement.Place;
import net.sevenstars.middleearth.features.npcs.settlement.PlaceRegistry;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

// Fails datagen when a shipped bed names a nest its place does not have
public class NestCheck {
    public static void run() {
        Path root = FabricLoader.getInstance().getModContainer(MiddleEarth.MOD_ID).orElseThrow()
                .findPath("data/" + MiddleEarth.MOD_ID + "/structure").orElseThrow();
        Set<String> failures = new TreeSet<>();
        try(Stream<Path> files = Files.walk(root)) {
            for(Path file : files.filter(path -> path.toString().endsWith(".nbt")).toList()) {
                String name = root.relativize(file).toString();
                NbtCompound template = NbtIo.readCompressed(file, NbtSizeTracker.ofUnlimitedBytes());
                template.getListOrEmpty("blocks").streamCompounds().forEach(block -> block.getCompoundOrEmpty("nbt").getCompoundOrEmpty("fabric:attachments").getCompound("middle-earth:bed_tag").ifPresent(tag -> {
                    BedTag bed = BedTag.CODEC.parse(NbtOps.INSTANCE, tag).getOrThrow(message -> new IllegalStateException(name + ": " + message));
                    Place place = PlaceRegistry.PLACES.get(bed.place());
                    if(place == null || !place.nests().containsKey(bed.word()))
                        failures.add(name + ": " + bed.place().getValue() + " has no nest " + bed.word());
                }));
            }
        } catch(IOException e) {
            throw new UncheckedIOException(e);
        }
        if(!failures.isEmpty())
            throw new IllegalStateException("Beds without a nest:\n" + String.join("\n", failures));
    }
}
