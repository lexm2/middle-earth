package net.sevenstars.middleearth.item;

import net.sevenstars.middleearth.common.registration.RegistrationLists;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.block.registration.BlockRegistryME;
import net.sevenstars.middleearth.datageneration.content.TranslationEntries;
import net.sevenstars.middleearth.entity.EntitiesME;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.item.dataComponents.FactionDataComponent;
import net.sevenstars.middleearth.item.dataComponents.RaceDataComponent;
import net.sevenstars.middleearth.item.utils.ItemGroupsME;
import net.sevenstars.middleearth.registries.RegistryAliasesME;

import java.util.List;
import java.util.function.Function;


public class EggItemsME {

    /**
     * Middle-earth mod Spawn Eggs registry
     */


    public static final Item BROADHOOF_GOAT_SPAWN_EGG = registerItem("broadhoof_goat_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.BROADHOOF_GOAT)), new Item.Settings(), true);

    public static final Item GREAT_HORN_SPAWN_EGG = registerItem("great_horn_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.GREAT_HORN)), new Item.Settings(), true);

    public static final Item WARG_SPAWN_EGG = registerItem("warg_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.WARG)), new Item.Settings(), true);

    public static final Item STONE_TROLL_SPAWN_EGG = registerItem("stone_troll_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.STONE_TROLL)), new Item.Settings(), true);

    public static final Item SNOW_TROLL_SPAWN_EGG = registerItem("snow_troll_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.SNOW_TROLL)), new Item.Settings(), true);
    public static final Item CAVE_TROLL_SPAWN_EGG = registerItem("cave_troll_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.CAVE_TROLL)), new Item.Settings(), true);

    public static final Item SHELOBITE_LARVA_SPAWN_EGG = registerItem("shelobite_larva_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.SHELOBITE_LARVA)), new Item.Settings(), true);
    public static final Item SHELOBITE_SCUTTLER_SPAWN_EGG = registerItem("shelobite_scuttler_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.SHELOBITE_SCUTTLER)), new Item.Settings(), true);
    public static final Item SHELOBITE_SPAWN_SPAWN_EGG = registerItem("spawn_of_shelob_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.SPAWN_OF_SHELOB)), new Item.Settings(), true);

    // A class egg carries its class as a component, the plain egg picks one
    public static final Item NPC_SPAWN_EGG = registerItem("npc_spawn_egg",
            (settings) -> new SpawnEggItem(settings.spawnEgg(EntitiesME.NPC)), new Item.Settings(), false);

    public static final String RANDOM_NPC_EGG = "npc_random_spawn_egg";
    public static final String RANDOM_NPC_EGG_KEY = MiddleEarth.id(RANDOM_NPC_EGG).toTranslationKey("item");

    public static String translationKey(RegistryKey<NpcClass> npcClass) {
        return npcClass.getValue().withSuffixedPath("_spawn_egg").toTranslationKey("item");
    }

    public static ItemStack npcEgg(RegistryEntry<NpcClass> entry) {
        RegistryKey<NpcClass> key = entry.getKey().orElseThrow();
        NpcClass npcClass = entry.value();
        ItemStack egg = namedEgg(translationKey(key), modelName(key));
        egg.set(DataComponentTypesME.NPC_CLASS, entry);
        egg.set(DataComponentTypesME.FACTION_DATA, new FactionDataComponent(npcClass.faction()));
        egg.set(DataComponentTypesME.RACE_DATA, new RaceDataComponent(npcClass.race().getValue()));
        return egg;
    }

    public static ItemStack randomNpcEgg() {
        return namedEgg(RANDOM_NPC_EGG_KEY, RANDOM_NPC_EGG);
    }

    // The select model's case, and the texture, for a class egg
    public static String modelName(RegistryKey<NpcClass> npcClass) {
        return npcClass.getValue().getPath().replace('.', '_') + "_spawn_egg";
    }

    private static ItemStack namedEgg(String translationKey, String model) {
        ItemStack egg = new ItemStack(NPC_SPAWN_EGG);
        egg.set(DataComponentTypes.ITEM_NAME, Text.translatable(translationKey));
        egg.set(DataComponentTypes.CUSTOM_MODEL_DATA, new CustomModelDataComponent(List.of(), List.of(), List.of(model), List.of()));
        return egg;
    }

    private static Item registerItem(String name, Function<Item.Settings, Item> factory, Item.Settings settings, boolean listed) {
        Item item = (Item)factory.apply(settings.registryKey(BlockRegistryME.keyOfItem(name)));
        if(listed) {
            ItemGroupsME.SPAWN_EGGS_CONTENTS.add(item.getDefaultStack());
            RegistrationLists.SIMPLE_ITEM_MODELS.add(item);
        }
        TranslationEntries.itemEntries.add(item);
        RegistryAliasesME.aliases.add(new RegistryAliasesME.Alias(Registries.ITEM, name));
        return Registry.register(Registries.ITEM, Identifier.of(MiddleEarth.MOD_ID, name), item);
    }

    public static void registerModItems() {
        MiddleEarth.LOGGER.logDebugMsg("Registering Mod Egg Items for " + MiddleEarth.MOD_ID);
    }
}
