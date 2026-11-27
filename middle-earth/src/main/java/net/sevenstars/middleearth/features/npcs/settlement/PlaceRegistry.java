package net.sevenstars.middleearth.features.npcs.settlement;

import net.minecraft.entity.EntityType;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.entity.EntitiesME;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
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

import java.util.LinkedHashMap;
import java.util.Map;

public class PlaceRegistry {
    // Every place, in definition order
    public static final Map<RegistryKey<Place>, Place> PLACES = new LinkedHashMap<>();

    public static final RegistryKey<Place> BRIGAND_DUNGEON = define("brigand_dungeon_pool", Place.builder()
            .nest("cook", Nest.people()
                    .add(BrigandNpcClassPool.THUG, 1))
            .nest("bandit", Nest.people()
                    .add(BrigandNpcClassPool.THIEF, 3)
                    .add(BrigandNpcClassPool.THUG, 2)
                    .add(BrigandNpcClassPool.MERCENARY, 1))
            .nest("prisoner", prisoners())
            .nest("mercenary", Nest.people()
                    .add(BrigandNpcClassPool.MERCENARY, 1))
            .nest("chief", Nest.people()
                    .add(BrigandNpcClassPool.CHIEFTAIN, 1)));

    public static final RegistryKey<Place> DALE_VILLAGE = define("dale_village_pool", Place.builder()
            .nest("civilian", Nest.people()
                    .add(DalishNpcClassPool.PEASANT, 3)
                    .add(DalishNpcClassPool.MILITIA, 1))
            .nest("baker", Nest.people()
                    .add(DalishNpcClassPool.PEASANT, 1))
            .nest("lumber", Nest.people()
                    .add(DalishNpcClassPool.PEASANT, 1))
            .nest("smith", Nest.people()
                    .add(DalishNpcClassPool.PEASANT, 1)));

    public static final RegistryKey<Place> DALE_KEEP = define("dale_keep_pool", Place.builder()
            .nest("captain", Nest.people()
                    .add(DalishNpcClassPool.VETERAN, 1)
                    .add(DalishNpcClassPool.SERGEANT, 2))
            .nest("stables_master", Nest.people()
                    .add(DalishNpcClassPool.PEASANT, 2))
            .animals("stable", Nest.animals()
                    .add(new Nest.Animal(EntityType.HORSE), 4)
                    .add(new Nest.Animal(EntityType.DONKEY), 1))
            .nest("small_prisoner_cell", prisoners())
            .nest("large_prisoner_cell", prisoners())
            .nest("soldier", Nest.people()
                    .add(DalishNpcClassPool.SOLDIER, 4)
                    .add(DalishNpcClassPool.ARCHER, 3)
                    .add(DalishNpcClassPool.MILITIA, 2))
            .nest("elite", Nest.people()
                    .add(DalishNpcClassPool.KNIGHT, 4)
                    .add(DalishNpcClassPool.VETERAN, 3)
                    .add(DalishNpcClassPool.SOLDIER, 2)));

    public static final RegistryKey<Place> EREBOR_GENERIC = define("erebor_generic_pool", Place.builder()
            .nest("captain", Nest.people()
                    .add(EreborNpcClassPool.LEADER, 1))
            .nest("guard", Nest.people()
                    .add(EreborNpcClassPool.VETERAN, 1)
                    .add(EreborNpcClassPool.GATEWARDEN, 1)
                    .add(EreborNpcClassPool.ELITE, 1))
            .nest("barrack", Nest.people()
                    .add(EreborNpcClassPool.SOLDIER, 3)
                    .add(EreborNpcClassPool.ARCHER, 2)
                    .add(EreborNpcClassPool.MILITIA, 5))
            .nest("worker", Nest.people()
                    .add(EreborNpcClassPool.PEASANT, 5))
            .nest("smith", Nest.people()
                    .add(EreborNpcClassPool.PEASANT, 2))
            .nest("prisoner", prisoners())
            .animals("stable", Nest.animals()
                    .add(new Nest.Animal(EntitiesME.BROADHOOF_GOAT), 5)
                    .add(new Nest.Animal(EntityType.PIG), 2)
                    .add(new Nest.Animal(EntityType.DONKEY), 2)));

    public static final RegistryKey<Place> GONDOR_VILLAGE = define("gondor_village_pool", Place.builder()
            .nest("peasant", Nest.people()
                    .add(GondorianNpcClassPool.PEASANT, 3)
                    .add(GondorianNpcClassPool.MILITIA, 1))
            .nest("lumber", Nest.people()
                    .add(GondorianNpcClassPool.PEASANT, 2))
            .nest("potter", Nest.people()
                    .add(GondorianNpcClassPool.PEASANT, 2))
            .nest("smith", Nest.people()
                    .add(GondorianNpcClassPool.PEASANT, 2))
            .animals("barn", Nest.animals()
                    .add(new Nest.Animal(EntityType.COW, 2, 3), 1)
                    .add(new Nest.Animal(EntityType.CHICKEN, 2, 3), 2)
                    .add(new Nest.Animal(EntityType.SHEEP, 2, 3), 2)
                    .add(new Nest.Animal(EntityType.PIG, 2, 3), 3)));

    public static final RegistryKey<Place> GONDOR_LORD = define("gondor_lord_pool", Place.builder()
            .nest("lord", Nest.people()
                    .add(GondorianNpcClassPool.LEADER, 1))
            .nest("guard", Nest.people()
                    .add(GondorianNpcClassPool.VETERAN, 1)
                    .add(GondorianNpcClassPool.KNIGHT, 1))
            .nest("barracks", Nest.people()
                    .add(GondorianNpcClassPool.VETERAN, 2)
                    .add(GondorianNpcClassPool.SOLDIER, 3)
                    .add(GondorianNpcClassPool.MILITIA, 5))
            .nest("workers", Nest.people()
                    .add(GondorianNpcClassPool.PEASANT, 2))
            .nest("prisoner", prisoners())
            .animals("stable", Nest.animals()
                    .add(new Nest.Animal(EntityType.HORSE), 5)
                    .add(new Nest.Animal(EntityType.DONKEY), 2)
                    .add(new Nest.Animal(EntityType.PIG), 1)));

    public static final RegistryKey<Place> GUNDABAD_CAMP = define("gundabad_camp_pool", Place.builder()
            .nest("orc", Nest.people()
                    .add(GundabadNpcClassPool.GOBLIN, 1)
                    .add(GundabadNpcClassPool.MILITIA, 1))
            .animals("warg", Nest.animals()
                    .add(new Nest.Animal(EntitiesME.WARG), 1))
            .nest("smith", Nest.people()
                    .add(GundabadNpcClassPool.GOBLIN, 1))
            .nest("soldier", Nest.people()
                    .add(GundabadNpcClassPool.WARRIOR, 2)
                    .add(GundabadNpcClassPool.SCOUT, 1))
            .nest("elite", Nest.people()
                    .add(GundabadNpcClassPool.VETERAN, 1)));

    public static final RegistryKey<Place> ISENGARD_CAMP = define("isengard_camp_pool", Place.builder()
            .nest("orc", Nest.people()
                    .add(IsengardNpcClassPool.SNAGA, 1)
                    .add(IsengardNpcClassPool.WARRIOR, 1))
            .animals("warg", Nest.animals()
                    .add(new Nest.Animal(EntitiesME.WARG), 1))
            .nest("smith", Nest.people()
                    .add(IsengardNpcClassPool.SNAGA, 1))
            .nest("soldier", Nest.people()
                    .add(IsengardNpcClassPool.WARRIOR, 1)
                    .add(IsengardNpcClassPool.URUK_HAI_SCOUT, 1)
                    .add(IsengardNpcClassPool.URUK_HAI_SOLDIER, 1))
            .nest("elite", Nest.people()
                    .add(IsengardNpcClassPool.URUK_HAI_BERSERKER, 1)
                    .add(IsengardNpcClassPool.URUK_HAI_VETERAN, 1))
            .nest("orthanc_guard", Nest.people()
                    .add(IsengardNpcClassPool.ORTHANC_GUARD, 1)));

    public static final RegistryKey<Place> LOTHLORIEN_HAMLET = define("lothlorien_hamlet_pool", Place.builder()
            .nest("civilian", Nest.people()
                    .add(LorienNpcClassPool.CIVILIAN, 4)
                    .add(LorienNpcClassPool.SENTINEL, 2)
                    .add(LorienNpcClassPool.RANGER, 1))
            .nest("innkeeper", Nest.people()
                    .add(LorienNpcClassPool.CIVILIAN, 1))
            .nest("smith", Nest.people()
                    .add(LorienNpcClassPool.WARRIOR, 1)));

    public static final RegistryKey<Place> MORDOR_CAMP = define("mordor_camp_pool", Place.builder()
            .nest("orc", Nest.people()
                    .add(MordorNpcClassPool.SNAGA, 1)
                    .add(MordorNpcClassPool.SCOUT, 1)
                    .add(MordorNpcClassPool.MILITIA, 1))
            .animals("warg", Nest.animals()
                    .add(new Nest.Animal(EntitiesME.WARG), 1))
            .nest("smith", Nest.people()
                    .add(MordorNpcClassPool.SNAGA, 1))
            .nest("warrior", Nest.people()
                    .add(MordorNpcClassPool.WARRIOR, 1))
            .nest("chieftain", Nest.people()
                    .add(MordorNpcClassPool.WARRIOR, 1)));

    public static final RegistryKey<Place> MORIA_HALL = define("moria_hall_pool", Place.builder()
            .nest("orc", Nest.people()
                    .add(GundabadNpcClassPool.GOBLIN, 1)
                    .add(GundabadNpcClassPool.MILITIA, 1))
            .animals("cave_troll", Nest.animals()
                    .add(new Nest.Animal(EntitiesME.CAVE_TROLL), 1))
            .nest("smith", Nest.people()
                    .add(GundabadNpcClassPool.GOBLIN, 1))
            .nest("soldier", Nest.people()
                    .add(GundabadNpcClassPool.WARRIOR, 2)
                    .add(GundabadNpcClassPool.SCOUT, 1))
            .nest("elite", Nest.people()
                    .add(GundabadNpcClassPool.VETERAN, 1)));

    public static final RegistryKey<Place> ROHAN_VILLAGE = define("rohan_village_pool", Place.builder()
            .nest("civilian", Nest.people()
                    .add(RohirricNpcClassPool.PEASANT, 3)
                    .add(RohirricNpcClassPool.MILITIA, 1))
            .nest("farmer", Nest.people()
                    .add(RohirricNpcClassPool.PEASANT, 1))
            .nest("beekeeper", Nest.people()
                    .add(RohirricNpcClassPool.PEASANT, 1))
            .animals("bees", Nest.animals()
                    .add(new Nest.Animal(EntityType.BEE, 2, 3), 1))
            .nest("stables_master", Nest.people()
                    .add(RohirricNpcClassPool.PEASANT, 1))
            .animals("stable", Nest.animals()
                    .add(new Nest.Animal(EntityType.HORSE), 6)
                    .add(new Nest.Animal(EntityType.DONKEY), 1))
            .nest("smith", Nest.people()
                    .add(RohirricNpcClassPool.PEASANT, 1)));

    public static final RegistryKey<Place> ROHAN_MILITARY = define("rohan_military_pool", Place.builder()
            .nest("soldier", Nest.people()
                    .add(RohirricNpcClassPool.SOLDIER, 3)
                    .add(RohirricNpcClassPool.KNIGHT, 1))
            .nest("guard", Nest.people()
                    .add(RohirricNpcClassPool.ROYAL_GUARD, 1))
            .nest("marshal", Nest.people()
                    .add(RohirricNpcClassPool.EORLING_MARSHAL, 1)));

    public static final RegistryKey<Place> SHIRE_VILLAGE = define("shire_village_pool", Place.builder()
            .nest("poor_civilian", Nest.people()
                    .add(ShireNpcClassPool.PEASANT, 1))
            .nest("civilian", Nest.people()
                    .add(ShireNpcClassPool.PEASANT, 1))
            .nest("rich_civilian", Nest.people()
                    .add(ShireNpcClassPool.PEASANT, 1))
            .nest("baker", Nest.people()
                    .add(ShireNpcClassPool.PEASANT, 1))
            .nest("beekeeper", Nest.people()
                    .add(ShireNpcClassPool.PEASANT, 1))
            .animals("bees", Nest.animals()
                    .add(new Nest.Animal(EntityType.BEE, 2, 3), 1))
            .nest("innkeeper", Nest.people()
                    .add(ShireNpcClassPool.PEASANT, 1))
            .nest("smith", Nest.people()
                    .add(ShireNpcClassPool.PEASANT, 1))
            .nest("shirriff", Nest.people()
                    .add(ShireNpcClassPool.SHIRRIFF, 1)
                    .add(ShireNpcClassPool.MILITIA, 1)));

    public static final RegistryKey<Place> WOODLAND_REALM_HAMLET = define("woodland_realm_hamlet_pool", Place.builder()
            .nest("civilian", Nest.people()
                    .add(WoodlandRealmNpcClassPool.RANGER, 1)
                    .add(WoodlandRealmNpcClassPool.ARTISAN, 2))
            .nest("innkeeper", Nest.people()
                    .add(WoodlandRealmNpcClassPool.ARTISAN, 1)));

    public static final RegistryKey<Place> WOODLAND_REALM_HALL = define("woodland_realm_hall_pool", Place.builder()
            .nest("lord", Nest.people()
                    .add(WoodlandRealmNpcClassPool.COMMANDER, 1))
            .nest("civilian", Nest.people()
                    .add(WoodlandRealmNpcClassPool.ARTISAN, 1))
            .nest("stables_master", Nest.people()
                    .add(WoodlandRealmNpcClassPool.ARTISAN, 1))
            .animals("stable", Nest.animals()
                    .add(new Nest.Animal(EntitiesME.GREAT_HORN), 1))
            .nest("prisoner_cell", prisoners())
            .nest("soldier", Nest.people()
                    .add(WoodlandRealmNpcClassPool.WARRIOR, 3)
                    .add(WoodlandRealmNpcClassPool.RANGER, 2)
                    .add(WoodlandRealmNpcClassPool.HUNTER, 2)
                    .add(WoodlandRealmNpcClassPool.LANCER, 1))
            .nest("elite", Nest.people()
                    .add(WoodlandRealmNpcClassPool.WARRIOR, 1)
                    .add(WoodlandRealmNpcClassPool.ELVEN_KINGS_GUARD, 2)
                    .add(WoodlandRealmNpcClassPool.WARDEN_OF_THE_GLADE, 2)));

    private static RegistryKey<Place> define(String name, Place.Builder place) {
        RegistryKey<Place> key = RegistryKey.of(DynamicRegistriesME.PLACE, MiddleEarth.id(name));
        PLACES.put(key, place.build());
        return key;
    }

    // Who is held in a cell
    private static Nest.Builder<RegistryKey<NpcClass>> prisoners() {
        return Nest.people()
                .add(BrigandNpcClassPool.THIEF, 1)
                .add(BrigandNpcClassPool.THUG, 1);
    }

    public static void bootstrap(Registerable<Place> context) {
        PLACES.forEach(context::register);
    }
}
