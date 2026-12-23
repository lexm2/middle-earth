package net.sevenstars.middleearth.features.npcs.classes.pools;

import net.minecraft.item.Items;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.GearPool;
import net.sevenstars.middleearth.item.ToolItemsME;
import net.sevenstars.middleearth.item.WeaponItemsME;

// Gear more than one culture draws from
final class CommonGear {
    static final GearPool MILITIA_MAINHAND = Gear.pool()
        .add(WeaponItemsME.BRONZE_SPEAR, 4)
        .add(WeaponItemsME.BRONZE_SWORD, 3)
        .add(ToolItemsME.BRONZE_AXE, 3)
        .add(Items.IRON_SPEAR, 2)
        .addAll(Items.IRON_SWORD, Items.IRON_AXE);

    static final GearPool MILITIA_SHIELDS = Gear.pool()
        .addAll(WeaponItemsME.KITE_SHIELD, WeaponItemsME.HEATER_SHIELD, WeaponItemsME.ROUND_SHIELD)
        .none(5);

    private CommonGear() {
    }
}
