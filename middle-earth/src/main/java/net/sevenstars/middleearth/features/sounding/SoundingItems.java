package net.sevenstars.middleearth.features.sounding;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.util.Unit;
import net.sevenstars.middleearth.common.registration.ItemRegistrar;
import net.sevenstars.middleearth.datageneration.content.models.SimpleHandheldItemModel;
import net.sevenstars.middleearth.features.sounding.item.SoundingHammerItem;
import net.sevenstars.middleearth.item.utils.ItemGroupsME;
import net.sevenstars.middleearth.utils.ItemTagsME;

public class SoundingItems {
    private static final ItemRegistrar TOOLS = ItemRegistrar.forGroup(ItemGroupsME.TOOLS_CONTENTS);

    public static final Item BRONZE_SOUNDING_HAMMER = registerHammer("bronze_sounding_hammer", 5, Hearing.ANY_ORE,
            new Item.Settings().maxDamage(128).repairable(ItemTagsME.BRONZE_TOOL_MATERIALS).enchantable(10));
    public static final Item STEEL_SOUNDING_HAMMER = registerHammer("steel_sounding_hammer", 8, Hearing.FAMILY,
            new Item.Settings().maxDamage(256).repairable(ItemTagsME.STEEL_TOOL_MATERIALS).enchantable(12));
    // Wears out sooner than steel, it makes mithril much easier to find
    public static final Item KHAZAD_STEEL_SOUNDING_HAMMER = registerHammer("khazad_steel_sounding_hammer", 12, Hearing.EACH_ORE,
            new Item.Settings().maxDamage(128).repairable(ItemTagsME.KHAZAD_STEEL_TOOL_MATERIALS).enchantable(12));
    // Not enchantable, all a sounding hammer takes is durability enchantments
    public static final Item MITHRIL_SOUNDING_HAMMER = registerHammer("mithril_sounding_hammer", 15, Hearing.EACH_ORE,
            new Item.Settings().maxCount(1).fireproof().component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE));

    private static Item registerHammer(String name, int depth, Hearing hearing, Item.Settings settings) {
        Item item = TOOLS.register(name, (itemSettings) -> new SoundingHammerItem(itemSettings, depth, hearing), settings);
        SimpleHandheldItemModel.items.add(item);
        return item;
    }
}
