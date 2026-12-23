package net.sevenstars.middleearth.features.npcs.settlement;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.npcs.classes.pools.BrigandNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.DalishNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.EreborNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.GondorianNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.GundabadNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.IsengardNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.LorienNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.MordorNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.RohirricNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.ShireNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.WoodlandRealmNpcClassPool;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;

public class PlaceRegistry {
    public static final RegistryKey<Place> BRIGAND_DUNGEON = key("brigand_dungeon_pool");
    public static final RegistryKey<Place> DALE_VILLAGE = key("dale_village_pool");
    public static final RegistryKey<Place> DALE_KEEP = key("dale_keep_pool");
    public static final RegistryKey<Place> EREBOR_GENERIC = key("erebor_generic_pool");
    public static final RegistryKey<Place> GONDOR_VILLAGE = key("gondor_village_pool");
    public static final RegistryKey<Place> GONDOR_LORD = key("gondor_lord_pool");
    public static final RegistryKey<Place> GUNDABAD_CAMP = key("gundabad_camp_pool");
    public static final RegistryKey<Place> ISENGARD_CAMP = key("isengard_camp_pool");
    public static final RegistryKey<Place> LOTHLORIEN_HAMLET = key("lothlorien_hamlet_pool");
    public static final RegistryKey<Place> MORDOR_CAMP = key("mordor_camp_pool");
    public static final RegistryKey<Place> MORIA_HALL = key("moria_hall_pool");
    public static final RegistryKey<Place> ROHAN_VILLAGE = key("rohan_village_pool");
    public static final RegistryKey<Place> ROHAN_MILITARY = key("rohan_military_pool");
    public static final RegistryKey<Place> SHIRE_VILLAGE = key("shire_village_pool");
    public static final RegistryKey<Place> WOODLAND_REALM_HAMLET = key("woodland_realm_hamlet_pool");
    public static final RegistryKey<Place> WOODLAND_REALM_HALL = key("woodland_realm_hall_pool");

    public static void bootstrap(Registerable<Place> context) {
        context.register(BRIGAND_DUNGEON, Place.builder()
                .nest("cook", BrigandNpcClassPool.THUG)
                .nest("bandit", Nest.people()
                        .add(BrigandNpcClassPool.THIEF, 3)
                        .add(BrigandNpcClassPool.THUG, 2)
                        .add(BrigandNpcClassPool.MERCENARY, 1))
                .nest("prisoner", prisoners())
                .nest("mercenary", BrigandNpcClassPool.MERCENARY)
                .nest("chief", BrigandNpcClassPool.CHIEFTAIN).build());

        context.register(DALE_VILLAGE, Place.builder()
                .nest("civilian", Nest.people()
                        .add(DalishNpcClassPool.PEASANT, 3)
                        .add(DalishNpcClassPool.MILITIA, 1))
                .nest("baker", DalishNpcClassPool.PEASANT)
                .nest("lumber", DalishNpcClassPool.PEASANT)
                .nest("smith", DalishNpcClassPool.PEASANT).build());

        context.register(DALE_KEEP, Place.builder()
                .nest("captain", Nest.people()
                        .add(DalishNpcClassPool.VETERAN, 1)
                        .add(DalishNpcClassPool.SERGEANT, 2))
                .nest("stables_master", DalishNpcClassPool.PEASANT, 2)
                .nest("small_prisoner_cell", prisoners())
                .nest("large_prisoner_cell", prisoners())
                .nest("soldier", Nest.people()
                        .add(DalishNpcClassPool.SOLDIER, 4)
                        .add(DalishNpcClassPool.ARCHER, 3)
                        .add(DalishNpcClassPool.MILITIA, 2))
                .nest("elite", Nest.people()
                        .add(DalishNpcClassPool.KNIGHT, 4)
                        .add(DalishNpcClassPool.VETERAN, 3)
                        .add(DalishNpcClassPool.SOLDIER, 2)).build());

        context.register(EREBOR_GENERIC, Place.builder()
                .nest("captain", EreborNpcClassPool.LEADER)
                .nest("guard", Nest.people()
                        .add(EreborNpcClassPool.VETERAN, 1)
                        .add(EreborNpcClassPool.GATEWARDEN, 1)
                        .add(EreborNpcClassPool.ELITE, 1))
                .nest("barrack", Nest.people()
                        .add(EreborNpcClassPool.SOLDIER, 3)
                        .add(EreborNpcClassPool.ARCHER, 2)
                        .add(EreborNpcClassPool.MILITIA, 5))
                .nest("worker", EreborNpcClassPool.PEASANT, 5)
                .nest("smith", EreborNpcClassPool.PEASANT, 2)
                .nest("prisoner", prisoners()).build());

        context.register(GONDOR_VILLAGE, Place.builder()
                .nest("peasant", Nest.people()
                        .add(GondorianNpcClassPool.PEASANT, 3)
                        .add(GondorianNpcClassPool.MILITIA, 1))
                .nest("lumber", GondorianNpcClassPool.PEASANT, 2)
                .nest("potter", GondorianNpcClassPool.PEASANT, 2)
                .nest("smith", GondorianNpcClassPool.PEASANT, 2).build());

        context.register(GONDOR_LORD, Place.builder()
                .nest("lord", GondorianNpcClassPool.LEADER)
                .nest("guard", Nest.people()
                        .add(GondorianNpcClassPool.VETERAN, 1)
                        .add(GondorianNpcClassPool.KNIGHT, 1))
                .nest("barracks", Nest.people()
                        .add(GondorianNpcClassPool.VETERAN, 2)
                        .add(GondorianNpcClassPool.SOLDIER, 3)
                        .add(GondorianNpcClassPool.MILITIA, 5))
                .nest("workers", GondorianNpcClassPool.PEASANT, 2)
                .nest("prisoner", prisoners()).build());

        context.register(GUNDABAD_CAMP, goblins().build());

        context.register(ISENGARD_CAMP, Place.builder()
                .nest("orc", Nest.people()
                        .add(IsengardNpcClassPool.SNAGA, 1)
                        .add(IsengardNpcClassPool.WARRIOR, 1))
                .nest("smith", IsengardNpcClassPool.SNAGA)
                .nest("soldier", Nest.people()
                        .add(IsengardNpcClassPool.WARRIOR, 1)
                        .add(IsengardNpcClassPool.URUK_HAI_SCOUT, 1)
                        .add(IsengardNpcClassPool.URUK_HAI_SOLDIER, 1))
                .nest("elite", Nest.people()
                        .add(IsengardNpcClassPool.URUK_HAI_BERSERKER, 1)
                        .add(IsengardNpcClassPool.URUK_HAI_VETERAN, 1))
                .nest("orthanc_guard", IsengardNpcClassPool.ORTHANC_GUARD).build());

        context.register(LOTHLORIEN_HAMLET, Place.builder()
                .nest("civilian", Nest.people()
                        .add(LorienNpcClassPool.CIVILIAN, 4)
                        .add(LorienNpcClassPool.SENTINEL, 2)
                        .add(LorienNpcClassPool.RANGER, 1))
                .nest("innkeeper", LorienNpcClassPool.CIVILIAN)
                .nest("smith", LorienNpcClassPool.WARRIOR).build());

        context.register(MORDOR_CAMP, Place.builder()
                .nest("orc", Nest.people()
                        .add(MordorNpcClassPool.SNAGA, 1)
                        .add(MordorNpcClassPool.SCOUT, 1)
                        .add(MordorNpcClassPool.MILITIA, 1))
                .nest("smith", MordorNpcClassPool.SNAGA)
                .nest("warrior", MordorNpcClassPool.WARRIOR)
                .nest("chieftain", MordorNpcClassPool.WARRIOR).build());

        context.register(MORIA_HALL, goblins().build());

        context.register(ROHAN_VILLAGE, Place.builder()
                .nest("civilian", Nest.people()
                        .add(RohirricNpcClassPool.PEASANT, 3)
                        .add(RohirricNpcClassPool.MILITIA, 1))
                .nest("farmer", RohirricNpcClassPool.PEASANT)
                .nest("beekeeper", RohirricNpcClassPool.PEASANT)
                .nest("stables_master", RohirricNpcClassPool.PEASANT)
                .nest("smith", RohirricNpcClassPool.PEASANT).build());

        context.register(ROHAN_MILITARY, Place.builder()
                .nest("soldier", Nest.people()
                        .add(RohirricNpcClassPool.SOLDIER, 3)
                        .add(RohirricNpcClassPool.KNIGHT, 1))
                .nest("guard", RohirricNpcClassPool.ROYAL_GUARD)
                .nest("marshal", RohirricNpcClassPool.EORLING_MARSHAL).build());

        context.register(SHIRE_VILLAGE, Place.builder()
                .nests(ShireNpcClassPool.PEASANT, "poor_civilian", "civilian", "rich_civilian", "baker", "beekeeper", "innkeeper", "smith")
                .nest("shirriff", Nest.people()
                        .add(ShireNpcClassPool.SHIRRIFF, 1)
                        .add(ShireNpcClassPool.MILITIA, 1)).build());

        context.register(WOODLAND_REALM_HAMLET, Place.builder()
                .nest("civilian", Nest.people()
                        .add(WoodlandRealmNpcClassPool.RANGER, 1)
                        .add(WoodlandRealmNpcClassPool.ARTISAN, 2))
                .nest("innkeeper", WoodlandRealmNpcClassPool.ARTISAN).build());

        context.register(WOODLAND_REALM_HALL, Place.builder()
                .nest("lord", WoodlandRealmNpcClassPool.COMMANDER)
                .nest("civilian", WoodlandRealmNpcClassPool.ARTISAN)
                .nest("stables_master", WoodlandRealmNpcClassPool.ARTISAN)
                .nest("prisoner_cell", prisoners())
                .nest("soldier", Nest.people()
                        .add(WoodlandRealmNpcClassPool.WARRIOR, 3)
                        .add(WoodlandRealmNpcClassPool.RANGER, 2)
                        .add(WoodlandRealmNpcClassPool.HUNTER, 2)
                        .add(WoodlandRealmNpcClassPool.LANCER, 1))
                .nest("elite", Nest.people()
                        .add(WoodlandRealmNpcClassPool.WARRIOR, 1)
                        .add(WoodlandRealmNpcClassPool.ELVEN_KINGS_GUARD, 2)
                        .add(WoodlandRealmNpcClassPool.WARDEN_OF_THE_GLADE, 2)).build());
    }

    private static RegistryKey<Place> key(String name) {
        return RegistryKey.of(DynamicRegistriesME.PLACE, MiddleEarth.id(name));
    }

    // The nests of a goblin place, which Gundabad and Moria share
    private static Place.Builder goblins() {
        return Place.builder()
                .nest("orc", Nest.people()
                        .add(GundabadNpcClassPool.GOBLIN, 1)
                        .add(GundabadNpcClassPool.MILITIA, 1))
                .nest("smith", GundabadNpcClassPool.GOBLIN)
                .nest("soldier", Nest.people()
                        .add(GundabadNpcClassPool.WARRIOR, 2)
                        .add(GundabadNpcClassPool.SCOUT, 1))
                .nest("elite", GundabadNpcClassPool.VETERAN);
    }

    // Who is held in a cell
    private static Nest.Builder prisoners() {
        return Nest.people()
                .add(BrigandNpcClassPool.THIEF, 1)
                .add(BrigandNpcClassPool.THUG, 1);
    }
}
