package net.sevenstars.middleearth.registries.content.factions;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.datageneration.content.TranslationEntries;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;
import net.sevenstars.middleearth.registries.content.factions.pools.*;
import net.sevenstars.middleearth.resources.datas.common.AffinityLevel;
import net.sevenstars.middleearth.resources.datas.factions.Faction;
import net.sevenstars.middleearth.resources.datas.factions.data.InitialDiplomacy;
import net.sevenstars.middleearth.resources.datas.factions.data.SpawnDataHandler;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class FactionRegistry {
    private static final RegistryKey<Registry<Faction>> FACTION_KEY = DynamicRegistriesME.FACTION;

    public final static RegistryKey<Faction> GONDOR = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("gondor"));
    public final static RegistryKey<Faction> ROHAN = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("rohan"));
    public final static RegistryKey<Faction> DALE = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("dale"));
    public final static RegistryKey<Faction> LONGBEARDS = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("longbeards"));
    public final static RegistryKey<Faction> LONGBEARDS_EREBOR = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.idAggregate(LONGBEARDS.getValue().getPath(), "erebor"));
    public final static RegistryKey<Faction> LOTHLORIEN = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("lothlorien"));
    public final static RegistryKey<Faction> WOODLAND_REALM = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("woodland_realm"));
    public final static RegistryKey<Faction> MORDOR = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("mordor"));
    public final static RegistryKey<Faction> HOBGOBLIN_TRIBES =  DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("hobgoblin_tribes"));
    public final static RegistryKey<Faction> HOBGOBLIN_TRIBES_GUNDABAD =  DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.idAggregate(HOBGOBLIN_TRIBES.getValue().getPath(), "gundabad"));
    public final static RegistryKey<Faction> GOBLIN_TOWN =  DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("goblin_town"));
    public final static RegistryKey<Faction> MORIA =  DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("moria"));
    public final static RegistryKey<Faction> ISENGARD = DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("isengard"));
    public final static RegistryKey<Faction> SHIRE =  DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("shire"));
    public final static RegistryKey<Faction> BRIGAND =  DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("brigand"));
    public final static RegistryKey<Faction> WILD_GOBLINS =  DynamicRegistriesME.of(FACTION_KEY, MiddleEarth.id("wild_goblins"));

    // Each group is friendly within itself, every other pair is hostile
    private static final Set<RegistryKey<Faction>> FREE_PEOPLES = Set.of(GONDOR, ROHAN, DALE, LONGBEARDS, LONGBEARDS_EREBOR, LOTHLORIEN, WOODLAND_REALM, SHIRE);
    private static final Set<RegistryKey<Faction>> SHADOW = Set.of(MORDOR, HOBGOBLIN_TRIBES, HOBGOBLIN_TRIBES_GUNDABAD, GOBLIN_TOWN, MORIA, ISENGARD);
    private static final Set<Set<RegistryKey<Faction>>> OFFSHOOTS = Set.of(
            Set.of(LONGBEARDS, LONGBEARDS_EREBOR), Set.of(HOBGOBLIN_TRIBES, HOBGOBLIN_TRIBES_GUNDABAD));

    public static void bootstrap(Registerable<Faction> context) {
        RegistryEntryLookup<Faction> registryEntryLookup = context.getRegistryLookup(FACTION_KEY);

        Map<RegistryKey<Faction>, Faction> factions = new LinkedHashMap<>();
        factions.put(GONDOR, GondorFactionPool.GONDOR);
        factions.put(ROHAN, RohanFactionPool.ROHAN);
        factions.put(DALE, DaleFactionPool.DALE);
        factions.put(LONGBEARDS, LongbeardsFactionPool.LONGBEARDS);
        factions.put(LONGBEARDS_EREBOR, LongbeardsFactionPool.EREBOR);
        factions.put(LOTHLORIEN, LothlorienFactionPool.LOTHLORIEN);
        factions.put(WOODLAND_REALM, WoodlandRealmFactionPool.WOODLAND_REALM);
        factions.put(MORDOR, MordorFactionPool.MORDOR);
        factions.put(HOBGOBLIN_TRIBES, HobgoblinTribesFactionPool.HOBGOBLIN_TRIBES);
        factions.put(HOBGOBLIN_TRIBES_GUNDABAD, HobgoblinTribesFactionPool.GUNDABAD);
        factions.put(GOBLIN_TOWN, GoblinTownFactionPool.GOBLIN_TOWN);
        factions.put(MORIA, MoriaFactionPool.MORIA);
        factions.put(ISENGARD, IsengardFactionPool.ISENGARD);
        factions.put(SHIRE, ShireFactionPool.SHIRE);
        factions.put(BRIGAND, BrigandFactionPool.BRIGAND);
        factions.put(WILD_GOBLINS, WildGoblinsFactionPool.WILD_GOBLIN);

        factions.forEach((key, faction) -> faction.setInitialDiplomacies(factions.keySet().stream()
                .filter(other -> other != key)
                .map(other -> new InitialDiplomacy(other.getValue(), affinity(key, other)))
                .toList()));
        factions.forEach((key, faction) -> register(context, registryEntryLookup, key, faction));
    }

    private static AffinityLevel affinity(RegistryKey<Faction> first, RegistryKey<Faction> second) {
        Set<RegistryKey<Faction>> pair = Set.of(first, second);
        if(OFFSHOOTS.contains(pair))
            return AffinityLevel.ALLY;
        if(FREE_PEOPLES.containsAll(pair) || SHADOW.containsAll(pair))
            return AffinityLevel.FRIENDLY;
        return AffinityLevel.HOSTILE;
    }

    private static void register(Registerable<Faction> context, RegistryEntryLookup<Faction> registryEntryLookup, RegistryKey<Faction> registryKey, Faction element){
        DynamicRegistriesME.register(context, registryEntryLookup, registryKey, element);
        // [LANG datagen]
        TranslationEntries.factionEntries.add(registryKey.getValue().getPath());
        SpawnDataHandler spawnDataHandler = element.getSpawnData();
        if(spawnDataHandler != null && spawnDataHandler.getAllSpawnIdentifiers() != null)
            for(Identifier spawnId : spawnDataHandler.getAllSpawnIdentifiers())
                TranslationEntries.spawnEntries.add(spawnId.getPath());
    }
}
