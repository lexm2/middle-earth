package net.sevenstars.middleearth.features.sounding;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.Unit;
import net.sevenstars.middleearth.common.registration.ItemRegistrar;
import net.sevenstars.middleearth.datageneration.content.models.SimpleHandheldItemModel;
import net.sevenstars.middleearth.features.sounding.item.SoundingHammerItem;
import net.sevenstars.middleearth.item.utils.ItemGroupsME;
import net.sevenstars.middleearth.item.utils.ToolMaterialsME;

public class SoundingItems {
    private static final ItemRegistrar TOOLS = ItemRegistrar.forGroup(ItemGroupsME.TOOLS_CONTENTS);

    public static final Item BRONZE_SOUNDING_HAMMER = registerHammer("bronze_sounding_hammer",
            ToolMaterialsME.BRONZE_HAMMER, 5, 1, Hearing.ANY_ORE, new Item.Settings().enchantable(10));
    public static final Item STEEL_SOUNDING_HAMMER = registerHammer("steel_sounding_hammer",
            ToolMaterialsME.STEEL_HAMMER, 8, 1, Hearing.FAMILY, new Item.Settings().enchantable(12));
    public static final Item KHAZAD_STEEL_SOUNDING_HAMMER = registerHammer("khazad_steel_sounding_hammer",
            ToolMaterialsME.KHAZAD_STEEL_HAMMER, 12, 1, Hearing.EACH_ORE, new Item.Settings().enchantable(12));
    // Not enchantable, all a sounding hammer takes is durability enchantments
    public static final Item MITHRIL_SOUNDING_HAMMER = registerHammer("mithril_sounding_hammer",
            ToolMaterialsME.MITHRIL_HAMMER, 15, 2, Hearing.EACH_ORE, new Item.Settings().fireproof()
                    .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE));

    private static Item registerHammer(String name, ToolMaterial material, int depth, int radius, Hearing hearing, Item.Settings settings) {
        Item item = TOOLS.register(name, (itemSettings) -> new SoundingHammerItem(itemSettings, material, depth, radius, hearing), settings);
        SimpleHandheldItemModel.items.add(item);
        return item;
    }
}
