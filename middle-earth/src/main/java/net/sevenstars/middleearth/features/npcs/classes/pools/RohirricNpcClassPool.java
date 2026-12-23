package net.sevenstars.middleearth.features.npcs.classes.pools;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.classes.NpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.NpcRoutines;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.GearLook;
import net.sevenstars.middleearth.features.npcs.classes.data.GearPool;
import net.sevenstars.middleearth.item.EquipmentItemsME;
import net.sevenstars.middleearth.item.WeaponItemsME;
import net.sevenstars.middleearth.item.utils.armor.backAttachments.BackAttachmentsME;
import net.sevenstars.middleearth.registries.content.factions.FactionRegistry;
import net.sevenstars.middleearth.registries.content.races.RaceRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;

import java.util.List;

import static net.sevenstars.middleearth.features.npcs.classes.data.GearLook.*;

public class RohirricNpcClassPool {
    public static final NpcClassPool POOL = new NpcClassPool(FactionRegistry.ROHAN);

    private static final int LIGHT_GREEN = 0x516c42;
    private static final int DARK_GREEN = 0x2d4122;
    private static final int LIGHT_RED = 0x7f4442;
    private static final int DARK_RED = 0x56302d;
    private static final int LIGHT_BEIGE = 0xa39269;
    private static final int DARK_BEIGE = 0x827052;
    private static final int LIGHT_BROWN = 0x69594d;
    private static final int DARK_BROWN = 0x44382f;
    private static final List<Integer> REDS = List.of(LIGHT_RED, DARK_RED);
    private static final List<Integer> EARTH_COLORS = List.of(LIGHT_GREEN, DARK_GREEN, LIGHT_BEIGE, DARK_BEIGE, LIGHT_BROWN, DARK_BROWN);

    private static final GearLook ROHAN_CAPE = cape(BackAttachmentsME.ROHIRRIC_CAPE);

    private static final GearPool FEET = Gear.pool()
        .addAll(EquipmentItemsME.STURDY_BOOTS, EquipmentItemsME.TRAVELLING_BOOTS, EquipmentItemsME.HIGH_CUT_BOOTS);

    private static final GearPool SHIELDS = Gear.pool()
        .add(WeaponItemsME.ROHIRRIC_SHIELD, 3)
        .addAll(WeaponItemsME.ROHIRRIC_BUCKING_HORSE_SHIELD,
                WeaponItemsME.ROHIRRIC_GALLOPING_HORSE_SHIELD,
                WeaponItemsME.ROHIRRIC_HORSE_HEAD_SHIELD,
                WeaponItemsME.ROHIRRIC_PLAINSMAN_SHIELD,
                WeaponItemsME.ROHIRRIC_TWIN_HORSES_SHIELD);

    public static final RegistryKey<NpcClass> PEASANT = POOL.define("peasant", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.ROHAN_PEASANT)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .addAll(EquipmentItemsME.STRAW_HAT, EquipmentItemsME.BYCOCKET)
                    .none(5))
                .add(EquipmentSlot.FEET, EquipmentItemsME.WORK_SHOES)
                .none(EquipmentSlot.MAINHAND))
            .experience(NpcClass.CIVILIAN_XP)
            .routine(NpcRoutines.TIMID_DAY));

    public static final RegistryKey<NpcClass> MILITIA = POOL.define("militia", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.ROHAN_PEASANT)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.ROHIRRIC_LEATHER_HELMET, 6)
                    .add(EquipmentItemsME.LEATHER_SKULLCAP, 4)
                    .add(EquipmentItemsME.ROHIRRIC_REINFORCED_LEATHER_HELMET, 3)
                    .add(EquipmentItemsME.ROHIRRIC_ORNAMENTED_LEATHER_HELMET))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addColorRows(EquipmentItemsME.ARMING_COAT, 4, List.of(LIGHT_GREEN, DARK_GREEN, LIGHT_BROWN, DARK_BROWN), ROHAN_CAPE)
                    .addColorRows(EquipmentItemsME.ARMING_COAT, 2, List.of(LIGHT_BEIGE, DARK_BEIGE), ROHAN_CAPE)
                    .addColorRows(EquipmentItemsME.ROHIRRIC_REINFORCED_COAT, EARTH_COLORS))
                .add(EquipmentSlot.FEET, FEET)
                .add(EquipmentSlot.MAINHAND, CommonGear.MILITIA_MAINHAND)
                .add(EquipmentSlot.OFFHAND, CommonGear.MILITIA_SHIELDS))
            .experience(NpcClass.MILITIA_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> SOLDIER = POOL.define("soldier", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.ROHAN_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.ROHIRRIC_MILITIA_HELMET, 6)
                    .add(EquipmentItemsME.LEATHER_SKULLCAP, 2)
                    .add(EquipmentItemsME.ROHIRRIC_BRACED_MILITIA_HELMET, 3)
                    .add(EquipmentItemsME.ROHIRRIC_REINFORCED_MILITIA_HELMET, 3)
                    .add(EquipmentItemsME.ROHIRRIC_ORNAMENTED_MILITIA_HELMET))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addColorRows(EquipmentItemsME.ROHIRRIC_LEATHER_VEST, EARTH_COLORS)
                    .addColorRows(EquipmentItemsME.ROHIRRIC_LEATHER_SCALE_VEST, EARTH_COLORS)
                    .addColorRows(EquipmentItemsME.ROHIRRIC_GAMBESON, EARTH_COLORS))
                .add(EquipmentSlot.FEET, FEET)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.ROHIRRIC_SPEAR, 3)
                    .addAll(WeaponItemsME.ROHIRRIC_SWORD, WeaponItemsME.ROHIRRIC_AXE))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .include(SHIELDS)
                    .none(10)))
            .experience(NpcClass.SOLDIER_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> KNIGHT = POOL.define("knight", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.ROHAN_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.ROHIRRIC_SOLDIER_HELMET, 6)
                    .add(EquipmentItemsME.ROHIRRIC_MILITIA_HELMET, 6)
                    .add(EquipmentItemsME.ROHIRRIC_BRACED_MILITIA_HELMET, 3)
                    .add(EquipmentItemsME.ROHIRRIC_REINFORCED_MILITIA_HELMET, 3)
                    .addAll(EquipmentItemsME.ROHIRRIC_ORNAMENTED_MILITIA_HELMET,
                            EquipmentItemsME.ROHIRRIC_ORNAMENTED_SOLDIER_HELMET))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addColorRows(EquipmentItemsME.ROHIRRIC_REINFORCED_LEATHER_VEST, REDS)
                    .addColorRows(EquipmentItemsME.ROHIRRIC_REINFORCED_LEATHER_SCALE_VEST, REDS)
                    .addColorRows(EquipmentItemsME.ROHIRRIC_BRACED_MAIL_SHIRT, REDS)
                    .addColorRows(EquipmentItemsME.ROHIRRIC_LEATHER_SCALE_VEST, REDS)
                    .addColorRows(EquipmentItemsME.ROHIRRIC_LEATHER_VEST, REDS))
                .add(EquipmentSlot.FEET, FEET)
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.ROHIRRIC_SWORD,
                        WeaponItemsME.ROHIRRIC_AXE,
                        WeaponItemsME.ROHIRRIC_SPEAR)
                .add(EquipmentSlot.OFFHAND, SHIELDS))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> ROYAL_GUARD = POOL.define("royal_guard", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.ROHAN_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, EquipmentItemsME.ROHIRRIC_ROYAL_GUARD_HELMET)
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.ROHIRRIC_SCALE_HAUBERK, 6)
                    .add(EquipmentItemsME.ROHIRRIC_ORNAMENTED_SCALE_HAUBERK))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.ROHIRRIC_SCALE_JACKET)
                .add(EquipmentSlot.FEET, EquipmentItemsME.HIGH_CUT_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.ROHIRRIC_NOBLE_SPEAR, 6)
                    .add(WeaponItemsME.ROHIRRIC_NOBLE_SWORD))
                .add(EquipmentSlot.OFFHAND, WeaponItemsME.ROHIRRIC_ROYAL_GUARD_SHIELD))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> EORLING_MARSHAL = POOL.define("eorling_marshal", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.ROHAN_LORD)
            .gear(Gear.builder()
                .armor(EquipmentItemsME.EORLING_MARSHAL_HELMET, EquipmentItemsME.EORLING_MARSHAL_CHESTPLATE,
                        EquipmentItemsME.EORLING_MARSHAL_LEGGINGS, EquipmentItemsME.EORLING_MARSHAL_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.ROHIRRIC_NOBLE_SWORD, 3)
                    .add(WeaponItemsME.ROHIRRIC_NOBLE_SPEAR))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.ROHIRRIC_EORLING_SHIELD)
                    .none(3)))
            .experience(NpcClass.VETERAN_XP)
            .routine(NpcRoutines.DAY));

    public static final RegistryKey<NpcClass> HORSE_LORD = POOL.define("horse_lord", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.ROHAN_LORD)
            .gear(Gear.builder()
                .armor(EquipmentItemsME.HORSE_LORD_HELMET, EquipmentItemsME.HORSE_LORD_CHESTPLATE,
                        EquipmentItemsME.HORSE_LORD_LEGGINGS, EquipmentItemsME.HORSE_LORD_BOOTS)
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.ROHIRRIC_NOBLE_SWORD)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.ROHIRRIC_ORNAMENTED_SHIELD)
                    .none(3)))
            .experience(NpcClass.LEADER_XP)
            .routine(NpcRoutines.DAY));
}
