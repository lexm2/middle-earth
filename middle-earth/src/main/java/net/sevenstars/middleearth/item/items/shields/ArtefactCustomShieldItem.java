package net.sevenstars.middleearth.item.items.shields;

import net.minecraft.item.Item;
import net.sevenstars.middleearth.item.utils.ArtefactDurability;
import net.sevenstars.middleearth.item.utils.ShieldTypesME;
import net.minecraft.item.ItemStack;

public class ArtefactCustomShieldItem extends CustomShieldItem {

    public ArtefactCustomShieldItem(ShieldTypesME type, Item.Settings settings) {
        super(type, settings);
    }

    @Override
    public boolean isItemBarVisible(ItemStack stack) {
        return ArtefactDurability.isBarVisible(stack);
    }
}
