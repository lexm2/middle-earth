package net.sevenstars.middleearth.features.sounding;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.util.Unit;
import net.sevenstars.middleearth.common.registration.ItemRegistrar;
import net.sevenstars.middleearth.datageneration.content.models.SimpleHandheldItemModel;
import net.sevenstars.middleearth.features.sounding.item.SoundingHammerItem;
import net.sevenstars.middleearth.item.utils.ItemGroupsME;
import net.sevenstars.middleearth.item.utils.ToolMaterialsME;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class SoundingItems {
    private static final ItemRegistrar TOOLS = ItemRegistrar.forGroup(ItemGroupsME.TOOLS_CONTENTS);

    public static List<Item> soundingHammers = new ArrayList<>();

    public static final Item BRONZE_SOUNDING_HAMMER = registerHammer("bronze_sounding_hammer",
            (settings) -> new SoundingHammerItem(settings, ToolMaterialsME.BRONZE_HAMMER, 5, 1, Hearing.ANY_ORE), new Item.Settings().enchantable(10));
    public static final Item STEEL_SOUNDING_HAMMER = registerHammer("steel_sounding_hammer",
            (settings) -> new SoundingHammerItem(settings, ToolMaterialsME.STEEL_HAMMER, 8, 1, Hearing.FAMILY), new Item.Settings().enchantable(12));
    public static final Item KHAZAD_STEEL_SOUNDING_HAMMER = registerHammer("khazad_steel_sounding_hammer",
            (settings) -> new SoundingHammerItem(settings, ToolMaterialsME.KHAZAD_STEEL_HAMMER, 12, 1, Hearing.EACH_ORE), new Item.Settings().enchantable(12));
    public static final Item MITHRIL_SOUNDING_HAMMER = registerHammer("mithril_sounding_hammer",
            (settings) -> new SoundingHammerItem(settings, ToolMaterialsME.MITHRIL_HAMMER, 15, 2, Hearing.EACH_ORE), new Item.Settings().fireproof().enchantable(20)
                    .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE));

    private static Item registerHammer(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
        Item item = TOOLS.register(name, factory, settings);
        SimpleHandheldItemModel.items.add(item);
        soundingHammers.add(item);
        return item;
    }
}
