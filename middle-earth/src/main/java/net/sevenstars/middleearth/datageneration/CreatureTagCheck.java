package net.sevenstars.middleearth.datageneration;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.entity.EntityTypeTagsME;
import net.sevenstars.middleearth.resources.datas.factions.Faction;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

// Fails datagen when a creature is in the npc enemies tag and in a faction's friendly tag
public class CreatureTagCheck {
    public static void run(Collection<Faction> factions) {
        Set<String> enemies = values(EntityTypeTagsME.NPC_ENEMIES);
        Set<String> failures = new TreeSet<>();
        for(Faction faction : factions) {
            faction.getFriendlyCreatures().ifPresent(tag -> {
                Set<String> both = values(tag);
                both.retainAll(enemies);
                both.forEach(creature -> failures.add(faction.getId() + " lists " + creature + " as friendly and it is an enemy"));
            });
        }
        if(!failures.isEmpty())
            throw new IllegalStateException("Creatures that are friend and foe:\n" + String.join("\n", failures));
    }

    private static Set<String> values(TagKey<EntityType<?>> tag) {
        Identifier id = tag.id();
        Path file = FabricLoader.getInstance().getModContainer(id.getNamespace()).orElseThrow()
                .findPath("data/" + id.getNamespace() + "/tags/entity_type/" + id.getPath() + ".json").orElseThrow();
        Set<String> values = new HashSet<>();
        try(Reader reader = Files.newBufferedReader(file)) {
            for(JsonElement value : JsonParser.parseReader(reader).getAsJsonObject().getAsJsonArray("values")) {
                if(value.getAsString().startsWith("#"))
                    throw new IllegalStateException(id + " includes another tag, which this check does not follow");
                values.add(value.getAsString());
            }
        } catch(IOException e) {
            throw new UncheckedIOException(e);
        }
        return values;
    }
}
