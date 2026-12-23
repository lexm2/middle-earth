package net.sevenstars.middleearth.features.npcs.classes.pools;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.classes.NpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.NpcRoutines;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.GearLook;
import net.sevenstars.middleearth.features.npcs.classes.data.GearPool;
import net.sevenstars.middleearth.item.EquipmentItemsME;
import net.sevenstars.middleearth.item.ToolItemsME;
import net.sevenstars.middleearth.item.WeaponItemsME;
import net.sevenstars.middleearth.item.utils.armor.backAttachments.BackAttachmentsME;
import net.sevenstars.middleearth.registries.content.factions.FactionRegistry;
import net.sevenstars.middleearth.registries.content.races.RaceRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;

import java.util.List;

import static net.sevenstars.middleearth.features.npcs.classes.data.GearLook.*;

public class BrigandNpcClassPool {
    public static final NpcClassPool POOL = new NpcClassPool(FactionRegistry.BRIGAND);

    private static final int DEFAULT = 0x43403a;
    private static final int DARK_BROWN = 0x2b1c17;
    private static final int LIGHT_BROWN = 0x412f26;
    private static final int DESATURATED_BROWN = 0x5e503f;
    private static final int DESATURATED_GREEN = 0x515546;
    private static final int DESATURATED_RED = 0x554c46;
    private static final List<Integer> ALL_COLORS = List.of(DEFAULT, DARK_BROWN, LIGHT_BROWN, DESATURATED_BROWN, DESATURATED_GREEN, DESATURATED_RED);
    private static final GearLook PLAIN_CLOAK = cape(BackAttachmentsME.CLOAK, DEFAULT);
    private static final GearLook PLAIN_CAPE = cape(BackAttachmentsME.CAPE, DEFAULT);
    private static final GearLook DYED_CAPE = cape(BackAttachmentsME.CAPE, ALL_COLORS);
    private static final GearLook DYED = colors(ALL_COLORS);

    private static final List<GearLook> THUG_CAPES = List.of(cape(BackAttachmentsME.CAPE, DARK_BROWN), cape(BackAttachmentsME.SHOULDER_CAPE_LEFT, ALL_COLORS), cape(BackAttachmentsME.SHOULDER_CAPE_RIGHT, ALL_COLORS));

    private static final GearPool CAPE_WEAR = Gear.pool()
        .add(EquipmentItemsME.CAPE, DYED)
        .add(EquipmentItemsME.SHOULDER_CAPE_LEFT, DYED)
        .add(EquipmentItemsME.SHOULDER_CAPE_RIGHT, DYED);

    private static final GearPool DAGGERS = Gear.pool()
        .addAll(WeaponItemsME.IRON_DAGGER, WeaponItemsME.BRONZE_DAGGER);

    private static final GearPool BOOTS = Gear.pool()
        .addAll(EquipmentItemsME.STURDY_BOOTS, EquipmentItemsME.TRAVELLING_BOOTS);

    private static final GearPool MERCENARY_MAINHAND = Gear.pool()
        .addAll(WeaponItemsME.STEEL_SWORD,
                WeaponItemsME.STEEL_SPEAR,
                ToolItemsME.STEEL_AXE,
                WeaponItemsME.GONDORIAN_SWORD,
                WeaponItemsME.EREBOR_SWORD,
                WeaponItemsME.DALISH_SWORD);

    private static final GearPool MERCENARY_OFFHAND = Gear.pool()
        .none(4)
        .add(WeaponItemsME.ROUND_SHIELD, 3)
        .add(WeaponItemsME.HEATER_SHIELD, 3)
        .addAll(WeaponItemsME.MORDOR_WOODEN_SHIELD,
                WeaponItemsME.MORDOR_ROUND_SHIELD,
                WeaponItemsME.MORDOR_BRACED_SHIELD,
                WeaponItemsME.GUNDABAD_WOODEN_SHIELD);

    public static final RegistryKey<NpcClass> THUG = POOL.define("thug", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.BRIGAND_THUG)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(4)
                    .add(EquipmentItemsME.BYCOCKET)
                    .add(EquipmentItemsME.WOVEN_HAT, 2)
                    .add(EquipmentItemsME.OPEN_FACE_HELMET)
                    .add(EquipmentItemsME.LEATHER_SKULLCAP, color(DARK_BROWN))
                    .add(EquipmentItemsME.ROHIRRIC_LEATHER_HELMET))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .include(CAPE_WEAR)
                    .addEach(EquipmentItemsME.LEATHER_VEST, THUG_CAPES)
                    .addEach(EquipmentItemsME.ARMING_COAT, THUG_CAPES)
                    .addAll(EquipmentItemsME.MAIL_HAUBERK, EquipmentItemsME.MAIL_SHIRT)
                    .add(EquipmentItemsME.MAIL_HAUBERK, cape(BackAttachmentsME.SURCOAT, ALL_COLORS))
                    .add(EquipmentItemsME.MAIL_SHIRT, cape(BackAttachmentsME.SURCOAT, ALL_COLORS)))
                .add(EquipmentSlot.FEET, BOOTS)
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.GONDORIAN_SWORD,
                        WeaponItemsME.ROHIRRIC_AXE,
                        Items.IRON_SWORD,
                        Items.STONE_AXE,
                        WeaponItemsME.IRON_DAGGER))
            .experience(NpcClass.CIVILIAN_XP)
            .routine(NpcRoutines.OUTLAW));

    public static final RegistryKey<NpcClass> THIEF = POOL.define("thief", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.BRIGAND_THUG)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(4)
                    .addAll(EquipmentItemsME.HOOD, EquipmentItemsME.TALL_HOOD))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .include(CAPE_WEAR)
                    .addEach(EquipmentItemsME.ARMING_COAT, List.of(cape(BackAttachmentsME.CAPE, DARK_BROWN), cape(BackAttachmentsME.CLOAK, ALL_COLORS))))
                .add(EquipmentSlot.FEET, BOOTS)
                .add(EquipmentSlot.MAINHAND, DAGGERS)
                .add(EquipmentSlot.OFFHAND, DAGGERS))
            .experience(NpcClass.MILITIA_XP)
            .routine(NpcRoutines.OUTLAW));

    public static final RegistryKey<NpcClass> MERCENARY = POOL.define("mercenary", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.BRIGAND_MERCENARY)
            .gear(Gear.builder()
                .anyOf(EquipmentSlot.HEAD, EquipmentItemsME.RUSTED_ORCISH_MAIL_COIF,
                        EquipmentItemsME.KETTLE_HAT,
                        EquipmentItemsME.OPEN_FACE_HELMET,
                        EquipmentItemsME.KETTLE_HAT_WITH_COIF)
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .include(brownShades(EquipmentItemsME.ROHIRRIC_LEATHER_VEST, DYED_CAPE))
                    .include(brownShades(EquipmentItemsME.ROHIRRIC_LEATHER_SCALE_VEST, DYED_CAPE))
                    .include(brownShades(EquipmentItemsME.GUNDABAD_LEATHER_SCALE_COAT, DYED_CAPE))
                    .include(brownShades(EquipmentItemsME.GUNDABAD_LEATHER_SCALE_COAT, cape(BackAttachmentsME.TAN_FUR, ALL_COLORS), cape(BackAttachmentsME.BLACK_FUR, ALL_COLORS)))
                    .include(brownShades(EquipmentItemsME.ORCISH_LEATHER_CHESTPLATE, DYED_CAPE)))
                .anyOf(EquipmentSlot.FEET, EquipmentItemsME.SHOES, EquipmentItemsME.STURDY_BOOTS)
                .add(EquipmentSlot.MAINHAND, MERCENARY_MAINHAND)
                .add(EquipmentSlot.OFFHAND, MERCENARY_OFFHAND))
            .experience(NpcClass.SOLDIER_XP)
            .routine(NpcRoutines.OUTLAW));

    public static final RegistryKey<NpcClass> CHIEFTAIN = POOL.define("chieftain", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.BRIGAND_CHIEF)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.EREBOR_LEATHER_HELMET, 3, color(DEFAULT))
                    .add(EquipmentItemsME.EREBOR_BRACED_LEATHER_HELMET, 3, color(DEFAULT))
                    .add(EquipmentItemsME.SALLET, 3)
                    .add(EquipmentItemsME.ORCISH_BRACED_HELMET, 3)
                    .add(EquipmentItemsME.KETTLE_HAT_WITH_CLOSED_COIF, 4)
                    .addColorRows(EquipmentItemsME.GUNDABAD_SEEKER_HELMET, 2, List.of(DARK_BROWN, LIGHT_BROWN))
                    .add(EquipmentItemsME.GUNDABAD_SEEKER_HELMET, DYED)
                    .add(EquipmentItemsME.EREBOR_NASAL_LEATHER_HELMET, color(DEFAULT)))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .include(brownShades(EquipmentItemsME.ORCISH_LEATHER_SCALE_VEST, cape(BackAttachmentsME.ORCISH_TAN_FUR_SURCOAT_WITH_BONE, DEFAULT), cape(BackAttachmentsME.ORCISH_BLACK_FUR_SURCOAT_WITH_BONE, DEFAULT)))
                    .include(brownShades(EquipmentItemsME.GUNDABAD_LEATHER_SCALE_COAT, cape(BackAttachmentsME.ORCISH_TAN_FUR_SURCOAT_WITH_BONE, ALL_COLORS), cape(BackAttachmentsME.ORCISH_BLACK_FUR_SURCOAT_WITH_BONE, ALL_COLORS))))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .addAll(EquipmentItemsME.MAIL_SKIRT, EquipmentItemsME.DWARVEN_MAIL_COAT)
                    .include(brownShades(EquipmentItemsME.ARMING_SKIRT, PLAIN_CAPE, PLAIN_CLOAK))
                    .include(brownShades(EquipmentItemsME.ORCISH_REINFORCED_LEATHER_SKIRT, PLAIN_CAPE, PLAIN_CLOAK))
                    .include(brownShades(EquipmentItemsME.GUNDABAD_LEATHER_LEGGINGS, PLAIN_CAPE, PLAIN_CLOAK)))
                .anyOf(EquipmentSlot.FEET, EquipmentItemsME.DWARVEN_REINFORCED_BOOTS,
                        EquipmentItemsME.GONDORIAN_PLATE_BOOTS,
                        EquipmentItemsME.GUNDABAD_HOBGOBLIN_PLATED_BOOTS)
                .add(EquipmentSlot.MAINHAND, MERCENARY_MAINHAND)
                .add(EquipmentSlot.OFFHAND, MERCENARY_OFFHAND))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.DAY));

    private static GearPool brownShades(ItemConvertible item, GearLook cape) {
        return brownShades(item, cape, cape);
    }

    // Dyed dark or light more often than left undyed
    private static GearPool brownShades(ItemConvertible item, GearLook dyedCape, GearLook undyedCape) {
        return Gear.pool()
            .add(item, 3, color(DARK_BROWN), dyedCape)
            .add(item, 2, color(LIGHT_BROWN), dyedCape)
            .add(item, undyedCape);
    }
}
