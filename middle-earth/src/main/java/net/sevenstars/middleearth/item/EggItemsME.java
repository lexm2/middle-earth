package net.sevenstars.middleearth.item;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.common.registration.ItemRegistrar;
import net.sevenstars.middleearth.common.registration.RegistrationLists;
import net.sevenstars.middleearth.entity.EntitiesME;
import net.sevenstars.middleearth.item.utils.ItemGroupsME;

public class EggItemsME {
    public static final Item BROADHOOF_GOAT_SPAWN_EGG = register("broadhoof_goat_spawn_egg", EntitiesME.BROADHOOF_GOAT);
    public static final Item GREAT_HORN_SPAWN_EGG = register("great_horn_spawn_egg", EntitiesME.GREAT_HORN);
    public static final Item WARG_SPAWN_EGG = register("warg_spawn_egg", EntitiesME.WARG);
    public static final Item STONE_TROLL_SPAWN_EGG = register("stone_troll_spawn_egg", EntitiesME.STONE_TROLL);
    public static final Item SNOW_TROLL_SPAWN_EGG = register("snow_troll_spawn_egg", EntitiesME.SNOW_TROLL);
    public static final Item CAVE_TROLL_SPAWN_EGG = register("cave_troll_spawn_egg", EntitiesME.CAVE_TROLL);
    public static final Item SHELOBITE_LARVA_SPAWN_EGG = register("shelobite_larva_spawn_egg", EntitiesME.SHELOBITE_LARVA);
    public static final Item SHELOBITE_SCUTTLER_SPAWN_EGG = register("shelobite_scuttler_spawn_egg", EntitiesME.SHELOBITE_SCUTTLER);
    public static final Item SHELOBITE_SPAWN_SPAWN_EGG = register("spawn_of_shelob_spawn_egg", EntitiesME.SPAWN_OF_SHELOB);

    private static <T extends MobEntity> Item register(String name, EntityType<T> type) {
        Item item = ItemRegistrar.register(name, settings -> new SpawnEggItem(settings.spawnEgg(type)), new Item.Settings(), ItemGroupsME.SPAWN_EGGS_CONTENTS);
        RegistrationLists.SIMPLE_ITEM_MODELS.add(item);
        return item;
    }

    public static void registerModItems() {
        MiddleEarth.LOGGER.logDebugMsg("Registering Mod Egg Items for " + MiddleEarth.MOD_ID);
    }
}
