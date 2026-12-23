package net.sevenstars.middleearth.features.npcs.classes.pools;

import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.GearLook;
import net.sevenstars.middleearth.features.npcs.classes.data.GearPool;
import net.sevenstars.middleearth.item.EquipmentItemsME;
import net.sevenstars.middleearth.item.WeaponItemsME;
import net.sevenstars.middleearth.item.utils.armor.backAttachments.BackAttachmentsME;

import java.util.ArrayList;
import java.util.List;

import static net.sevenstars.middleearth.features.npcs.classes.data.GearLook.*;

final class OrcGear {
    // The leather colour the orcs share
    static final int DARK_BROWN = 0x4a3c34;

    static final List<GearLook> LONG_CAPES = List.of(cape(BackAttachmentsME.ORCISH_CAPE), cape(BackAttachmentsME.ORCISH_LONG_CAPE));

    static final GearPool CRUDE_SIDEARMS = Gear.pool()
        .add(WeaponItemsME.CRUDE_DAGGER, 2)
        .add(WeaponItemsME.ORC_KNIFE, 2)
        .add(WeaponItemsME.CRUDE_FALCHION);

    static List<GearLook> longCapesAnd(GearLook... others) {
        List<GearLook> capes = new ArrayList<>(LONG_CAPES);
        capes.addAll(List.of(others));
        return List.copyOf(capes);
    }

    static List<GearLook> longCapesAndShoulders(List<Integer> colors) {
        return longCapesAnd(cape(BackAttachmentsME.CAPE, colors), cape(BackAttachmentsME.ORCISH_SHOULDERS, colors));
    }

    static List<GearLook> capeAndShoulders(List<Integer> colors) {
        return List.of(cape(BackAttachmentsME.ORCISH_CAPE), cape(BackAttachmentsME.ORCISH_SHOULDERS, colors));
    }

    static GearPool skirts(List<Integer> colors) {
        return Gear.pool()
            .add(EquipmentItemsME.ORCISH_STRIP_LEATHER_SKIRT, colors(colors))
            .add(EquipmentItemsME.ORCISH_LEATHER_SKIRT, colors(colors));
    }

    static GearPool legs(List<Integer> colors) {
        return skirts(colors).add(EquipmentItemsME.ORCISH_LEG_BRACER, colors(colors));
    }

    static GearPool leatherTops(List<Integer> colors) {
        return Gear.pool()
            .add(EquipmentItemsME.ORCISH_LEATHER_STRAP, colors(colors))
            .add(EquipmentItemsME.ORCISH_LEATHER_CHESTPLATE, colors(colors));
    }

    private OrcGear() {
    }
}
