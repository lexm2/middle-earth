package net.sevenstars.of_beasts_and_wild_things.item;

import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;
import net.sevenstars.of_beasts_and_wild_things.datageneration.content.TranslationEntries;
import net.sevenstars.of_beasts_and_wild_things.datageneration.models.SimpleItemModels;
import net.sevenstars.of_beasts_and_wild_things.entity.EntitiesWT;

public class EggItemsWT {

    // Animals
    public static final Item DEER_SPAWN_EGG = registerItem("deer_spawn_egg", EntitiesWT.DEER);
    public static final Item SWAN_SPAWN_EGG = registerItem("swan_spawn_egg", EntitiesWT.SWAN);
    public static final Item PHEASANT_SPAWN_EGG = registerItem("pheasant_spawn_egg", EntitiesWT.PHEASANT);
    public static final Item DUCK_SPAWN_EGG = registerItem("duck_spawn_egg", EntitiesWT.DUCK);
    public static final Item GOOSE_SPAWN_EGG = registerItem("goose_spawn_egg", EntitiesWT.GOOSE);
    public static final Item RAVEN_SPAWN_EGG = registerItem("raven_spawn_egg", EntitiesWT.RAVEN);
    public static final Item THRUSH_SPAWN_EGG = registerItem("thrush_spawn_egg", EntitiesWT.THRUSH);
    public static final Item HERON_SPAWN_EGG = registerItem("heron_spawn_egg", EntitiesWT.HERON);
    public static final Item SNAIL_SPAWN_EGG = registerItem("snail_spawn_egg", EntitiesWT.SNAIL);

    public static RegistryKey<Item> keyOfItem(String idPath) {
        return RegistryKey.of(RegistryKeys.ITEM, OfBeastsAndWildThings.id(idPath));
    }

    private static Item registerItem(String idPath, EntityType<?> type) {
        Item item = new SpawnEggItem(new Item.Settings().registryKey(keyOfItem(idPath)).spawnEgg(type));
        ItemGroupsWT.SPAWN_EGGS_CONTENTS.add(item.getDefaultStack());
        SimpleItemModels.items.add(item);
        TranslationEntries.itemEntries.add(item);
        return Registry.register(Registries.ITEM, OfBeastsAndWildThings.id(idPath), item);
    }

    public static void register() {
        OfBeastsAndWildThings.logRegistryMsg("Egg Items");
    }
}
