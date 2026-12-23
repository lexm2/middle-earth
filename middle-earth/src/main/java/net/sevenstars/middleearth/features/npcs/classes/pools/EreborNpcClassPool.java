package net.sevenstars.middleearth.features.npcs.classes.pools;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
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

public class EreborNpcClassPool {
    public static final NpcClassPool POOL = new NpcClassPool(FactionRegistry.LONGBEARDS_EREBOR);

    private static final int LIGHT_BLUE = 0x4b6274;
    private static final int LIGHT_RED = 0x7f4442;
    private static final int DARK_RED = 0x56302d;

    private static final GearLook EREBOR_CAPE = cape(BackAttachmentsME.EREBOR_CAPE);
    private static final GearLook BLUE_SURCOAT = cape(BackAttachmentsME.SURCOAT, LIGHT_BLUE);
    private static final List<GearLook> GUARD_CAPES = List.of(EREBOR_CAPE, BLUE_SURCOAT);

    private static final GearPool LEATHER_HELMETS = Gear.pool()
        .addAll(EquipmentItemsME.LONGBEARD_SEGMENTED_HELMET,
                EquipmentItemsME.EREBOR_LEATHER_HELMET,
                EquipmentItemsME.EREBOR_BRACED_LEATHER_HELMET,
                EquipmentItemsME.EREBOR_NASAL_LEATHER_HELMET)
        .none();

    private static final GearPool SOLDIER_HEAD = Gear.pool()
        .add(EquipmentItemsME.EREBOR_HELMET, 3)
        .add(EquipmentItemsME.EREBOR_MAIL_COIF, 2)
        .include(LEATHER_HELMETS);

    private static final GearPool SOLDIER_CHEST = Gear.pool()
        .addEach(EquipmentItemsME.EREBOR_PADDED_MAIL_HAUBERK, GUARD_CAPES)
        .addWithCapes(EquipmentItemsME.EREBOR_LONG_COAT, List.of(BLUE_SURCOAT), color(LIGHT_RED))
        .add(EquipmentItemsME.EREBOR_BRAWLER_CHESTPLATE, color(LIGHT_BLUE))
        .add(EquipmentItemsME.EREBOR_BRAWLER_CHESTPLATE, color(DARK_RED), EREBOR_CAPE)
        .add(EquipmentItemsME.EREBOR_REINFORCED_LEATHER_HAUBERK, color(LIGHT_BLUE))
        .add(EquipmentItemsME.EREBOR_REINFORCED_COAT, color(LIGHT_BLUE), BLUE_SURCOAT);

    private static final GearPool SOLDIER_LEGS = Gear.pool()
        .add(EquipmentItemsME.EREBOR_LEATHER_LEGGINGS, 5, color(LIGHT_RED))
        .add(EquipmentItemsME.EREBOR_MAIL_COAT, 2)
        .add(EquipmentItemsME.EREBOR_MAIL_LEGGINGS)
        .add(EquipmentItemsME.LONGBEARD_LEATHER_LEGGINGS, color(LIGHT_RED));

    private static final GearPool NOBLE_FEET = Gear.pool()
        .add(EquipmentItemsME.DWARVEN_BOOTS, 3)
        .add(EquipmentItemsME.EREBOR_PLATE_BOOTS);

    private static final GearPool NOBLE_BLADES = Gear.pool()
        .add(WeaponItemsME.EREBOR_NOBLE_SWORD, 3)
        .add(WeaponItemsME.EREBOR_NOBLE_AXE, 3)
        .add(WeaponItemsME.EREBOR_NOBLE_LONGSWORD);

    private static final GearPool NOBLE_MAINHAND = Gear.pool()
        .include(NOBLE_BLADES)
        .add(WeaponItemsME.EREBOR_NOBLE_SPEAR);

    private static final GearPool REINFORCED_SHIELDS = Gear.pool()
        .add(WeaponItemsME.EREBOR_REINFORCED_TOWER_SHIELD)
        .add(WeaponItemsME.EREBOR_REINFORCED_SHIELD, 5);

    public static final RegistryKey<NpcClass> PEASANT = POOL.define("peasant", NpcClass.builder(RaceRegistry.DWARF, TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.GAMBESON_CAP, color(DARK_RED))
                    .add(EquipmentItemsME.GAMBESON_COWL, color(DARK_RED))
                    .add(EquipmentItemsME.WOVEN_HAT, 2)
                    .add(EquipmentItemsME.BYCOCKET, 3, color(DARK_RED))
                    .add(EquipmentItemsME.DWARVEN_MINER_HELMET)
                    .none(21))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.BLACKSMITH_APRON)
                    .none(10))
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.EREBOR_DAGGER)
                    .none(3))
                .none(EquipmentSlot.OFFHAND))
            .experience(NpcClass.CIVILIAN_XP)
            .routine(NpcRoutines.TIMID_DAY));

    public static final RegistryKey<NpcClass> MILITIA = POOL.define("militia", NpcClass.builder(RaceRegistry.DWARF, TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, LEATHER_HELMETS)
                .add(EquipmentSlot.CHEST, EquipmentItemsME.LONGBEARD_PARTISAN_OUTFIT, color(LIGHT_RED), BLUE_SURCOAT)
                .add(EquipmentSlot.LEGS, EquipmentItemsME.LONGBEARD_LEATHER_LEGGINGS, color(LIGHT_RED))
                .add(EquipmentSlot.FEET, EquipmentItemsME.DWARVEN_BOOTS)
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.EREBOR_SWORD,
                        WeaponItemsME.EREBOR_AXE,
                        WeaponItemsME.KHAZAD_STEEL_SWORD,
                        WeaponItemsME.KHAZAD_STEEL_SPEAR)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.HEATER_SHIELD)
                    .none()))
            .experience(NpcClass.MILITIA_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> SOLDIER = POOL.define("soldier", NpcClass.builder(RaceRegistry.DWARF, TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF_SOLDIER)
            .gear(soldierArmor()
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.EREBOR_SWORD,
                        WeaponItemsME.EREBOR_AXE,
                        WeaponItemsME.EREBOR_SPEAR)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.EREBOR_SHIELD, 4)
                    .addAll(WeaponItemsME.EREBOR_CROSS_SHIELD,
                            WeaponItemsME.ROUND_SHIELD,
                            WeaponItemsME.HEATER_SHIELD)))
            .experience(NpcClass.SOLDIER_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> ARCHER = POOL.define("archer", NpcClass.builder(RaceRegistry.DWARF, TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF_SOLDIER)
            .gear(soldierArmor()
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.EREBOR_CROSSBOW, 7)
                    .add(WeaponItemsME.EREBOR_BOW, 3)
                    .add(Items.BOW)))
            .experience(NpcClass.SOLDIER_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> ELITE = POOL.define("elite", NpcClass.builder(RaceRegistry.DWARF, TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.EREBOR_GUARD_HELMET, 8)
                    .add(EquipmentItemsME.EREBOR_GILDED_MAIL_COIF, 4)
                    .add(EquipmentItemsME.EREBOR_CAPTAIN_HELMET)
                    .none())
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addWithCapes(EquipmentItemsME.EREBOR_BRAWLER_CHESTPLATE, 3, List.of(EREBOR_CAPE), color(DARK_RED))
                    .addWithCapes(EquipmentItemsME.EREBOR_BRAWLER_CHESTPLATE, 3, List.of(EREBOR_CAPE), color(LIGHT_BLUE))
                    .add(EquipmentItemsME.EREBOR_PLATE_CHESTPLATE, 3, EREBOR_CAPE))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.EREBOR_LEATHER_LEGGINGS, color(DARK_RED))
                    .add(EquipmentItemsME.EREBOR_MAIL_LEGGINGS))
                .add(EquipmentSlot.FEET, NOBLE_FEET)
                .add(EquipmentSlot.MAINHAND, NOBLE_MAINHAND)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .include(REINFORCED_SHIELDS)
                    .add(WeaponItemsME.EREBOR_SHIELD, 4)
                    .add(WeaponItemsME.EREBOR_CROSS_SHIELD)
                    .none(5)))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> VETERAN = POOL.define("veteran", NpcClass.builder(RaceRegistry.DWARF, TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .addAll(EquipmentItemsME.EREBOR_PLATE_HELMET, EquipmentItemsME.EREBOR_GUARD_HELMET)
                    .none())
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addWithCapes(EquipmentItemsME.EREBOR_PLATE_CHESTPLATE, List.of(BLUE_SURCOAT)))
                .anyOf(EquipmentSlot.LEGS, EquipmentItemsME.EREBOR_PLATE_LEGGINGS, EquipmentItemsME.EREBOR_SCALE_COAT)
                .add(EquipmentSlot.FEET, NOBLE_FEET)
                .add(EquipmentSlot.MAINHAND, NOBLE_MAINHAND)
                .add(EquipmentSlot.OFFHAND, REINFORCED_SHIELDS))
            .experience(NpcClass.VETERAN_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> GATEWARDEN = POOL.define("gatewarden", NpcClass.builder(RaceRegistry.DWARF, TexturePresetsRegistry.LONGBEARDS_EREBOR_DWARF_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.EREBOR_GATEWARDEN_HELMET)
                    .none())
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addEach(EquipmentItemsME.EREBOR_GATEWARDEN_CHESTPLATE, GUARD_CAPES))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.EREBOR_GATEWARDEN_LEGGINGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.EREBOR_GATEWARDEN_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.EREBOR_NOBLE_SWORD, 3)
                    .add(WeaponItemsME.EREBOR_NOBLE_AXE, 3)
                    .add(WeaponItemsME.EREBOR_NOBLE_SPEAR, 2)
                    .add(WeaponItemsME.EREBOR_NOBLE_LONGSWORD))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.EREBOR_ORNAMENTED_TOWER_SHIELD, 3)
                    .add(WeaponItemsME.EREBOR_REINFORCED_TOWER_SHIELD, 3)
                    .add(WeaponItemsME.EREBOR_BUCKLER_SHIELD)))
            .experience(NpcClass.VETERAN_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> LEADER = POOL.define("leader", NpcClass.builder(RaceRegistry.DWARF, TexturePresetsRegistry.LONGBEARDS_EREBOR_MIGHTY_DWARF)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.EREBOR_CAPTAIN_HELMET)
                    .none())
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addEach(EquipmentItemsME.EREBOR_PLATE_CHESTPLATE, GUARD_CAPES))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.EREBOR_SCALE_COAT, 3)
                    .add(EquipmentItemsME.EREBOR_MAIL_COAT, 2)
                    .add(EquipmentItemsME.EREBOR_PLATE_LEGGINGS))
                .add(EquipmentSlot.FEET, EquipmentItemsME.EREBOR_PLATE_BOOTS)
                .add(EquipmentSlot.MAINHAND, NOBLE_BLADES)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.EREBOR_ORNAMENTED_TOWER_SHIELD, 3)
                    .add(WeaponItemsME.EREBOR_BUCKLER_SHIELD)))
            .experience(NpcClass.LEADER_XP)
            .routine(NpcRoutines.DAY));

    private static Gear.Builder soldierArmor() {
        return Gear.builder()
            .add(EquipmentSlot.HEAD, SOLDIER_HEAD)
            .add(EquipmentSlot.CHEST, SOLDIER_CHEST)
            .add(EquipmentSlot.LEGS, SOLDIER_LEGS)
            .add(EquipmentSlot.FEET, EquipmentItemsME.EREBOR_BOOTS);
    }
}
