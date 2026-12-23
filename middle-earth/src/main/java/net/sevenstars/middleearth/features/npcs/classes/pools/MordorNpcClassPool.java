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
import net.sevenstars.middleearth.item.WeaponItemsME;
import net.sevenstars.middleearth.item.utils.armor.backAttachments.BackAttachmentsME;
import net.sevenstars.middleearth.item.utils.armor.helmetAttachments.HelmetAttachmentsME;
import net.sevenstars.middleearth.registries.content.factions.FactionRegistry;
import net.sevenstars.middleearth.registries.content.races.RaceRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;

import java.util.List;

import static net.sevenstars.middleearth.features.npcs.classes.data.GearLook.*;

public class MordorNpcClassPool {
    public static final NpcClassPool POOL = new NpcClassPool(FactionRegistry.MORDOR).shunningSun();

    private static final int DARK_RED = 0x4f251d;
    private static final int DARK = 0x1d1f1e;
    private static final List<Integer> ALL_COLORS = List.of(DARK_RED, OrcGear.DARK_BROWN, DARK);
    private static final GearLook DYED_CAPE = cape(BackAttachmentsME.CAPE, ALL_COLORS);
    private static final GearLook DYED = colors(ALL_COLORS);

    private static final List<GearLook> CAPE_OR_SHOULDERS = OrcGear.capeAndShoulders(ALL_COLORS);
    private static final List<GearLook> CAPES = OrcGear.longCapesAnd(DYED_CAPE);
    private static final List<GearLook> LONG_CAPES_OR_SHOULDERS = OrcGear.longCapesAndShoulders(ALL_COLORS);
    private static final List<GearLook> CAPES_SURCOAT = OrcGear.longCapesAnd(cape(BackAttachmentsME.SURCOAT, ALL_COLORS));
    private static final List<GearLook> ORC_CAPE = List.of(cape(BackAttachmentsME.ORCISH_CAPE));

    private static final GearPool ORC_LEGS = OrcGear.legs(ALL_COLORS);

    private static final GearPool RUSTED_HELMETS = Gear.pool()
        .none(3)
        .add(EquipmentItemsME.RUSTED_MORDOR_HELMET, 2)
        .add(EquipmentItemsME.RUSTED_MORDOR_NASAL_HELMET, 2);

    private static final GearPool DOL_GULDUR_FEET = Gear.pool()
        .addAll(EquipmentItemsME.DOL_GULDUR_BOOTS, EquipmentItemsME.WEATHERED_DOL_GULDUR_BOOTS);

    private static final GearPool FEET = Gear.pool()
        .addAll(EquipmentItemsME.ORCISH_SANDALS,
                EquipmentItemsME.ORCISH_BLACK_FUR_BOOTS,
                EquipmentItemsME.ORCISH_BROWN_FUR_BOOTS);

    private static final GearPool ELITE_MAINHAND = Gear.pool()
        .addAll(WeaponItemsME.MORDOR_ELITE_CLEAVER, WeaponItemsME.MORDOR_ELITE_WARBLADE);

    private static final GearPool ELITE_OFFHAND = Gear.pool()
        .add(WeaponItemsME.MORDOR_PAINTED_HEAVY_SHIELD, 3)
        .add(WeaponItemsME.MORDOR_HEAVY_SHIELD, 2)
        .add(WeaponItemsME.MORDOR_BLACK_ROUND_SHIELD);

    private static final GearPool DOL_GULDUR_MAINHAND = Gear.pool()
        .add(WeaponItemsME.DOL_GULDUR_MACHETE, 3)
        .add(WeaponItemsME.DOL_GULDUR_AXE, 2);

    private static final GearPool DOL_GULDUR_OFFHAND = Gear.pool()
        .addAll(WeaponItemsME.DOL_GULDUR_PAVISE,
                WeaponItemsME.DOL_GULDUR_SHIELD,
                WeaponItemsME.DOL_GULDUR_ARMRUST_SHIELD,
                WeaponItemsME.DOL_GULDUR_HEAVY_SHIELD)
        .none();

    public static final RegistryKey<NpcClass> SNAGA = POOL.define("snaga", NpcClass.builder(RaceRegistry.SNAGA, TexturePresetsRegistry.MORDOR_ORC)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(4)
                    .addAll(EquipmentItemsME.RUSTED_ORCISH_MAIL_COIF,
                            EquipmentItemsME.RUSTED_MORDOR_HELMET,
                            EquipmentItemsME.RUSTED_MORDOR_SNOUT_HELMET)
                    .add(EquipmentItemsME.HOOD, hood(HelmetAttachmentsME.HOOD, ALL_COLORS)))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addWithCapes(EquipmentItemsME.ORCISH_LEATHER_STRAP, CAPE_OR_SHOULDERS, DYED)
                    .addEach(EquipmentItemsME.ORCISH_LEATHER_CHESTPLATE, LONG_CAPES_OR_SHOULDERS, DYED)
                    .add(EquipmentItemsME.ORCISH_CAPE, DYED))
                .add(EquipmentSlot.LEGS, ORC_LEGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.ORCISH_SANDALS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.CRUDE_SPEAR, 2)
                    .addAll(WeaponItemsME.CRUDE_DAGGER,
                            WeaponItemsME.ORC_AXE,
                            WeaponItemsME.ORC_KNIFE,
                            WeaponItemsME.CRUDE_FALCHION))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none(3)
                    .add(WeaponItemsME.MORDOR_WOODEN_SHIELD, 2)
                    .add(WeaponItemsME.MORDOR_PAINTED_WOODEN_SHIELD)))
            .experience(NpcClass.CIVILIAN_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> SCOUT = POOL.define("scout", NpcClass.builder(RaceRegistry.ORC, TexturePresetsRegistry.MORDOR_ORC)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .include(RUSTED_HELMETS)
                    .add(EquipmentItemsME.ORCISH_HELMET))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addWithCapes(EquipmentItemsME.ORCISH_LEATHER_SCALE_VEST, CAPES, DYED)
                    .addWithCapes(EquipmentItemsME.RUSTED_ORCISH_MAIL_SHIRT, 2, CAPES_SURCOAT)
                    .addWithCapes(EquipmentItemsME.RUSTED_ORCISH_MAIL_HAUBERK, 2, CAPES_SURCOAT)
                    .addEach(EquipmentItemsME.ORCISH_LEATHER_CHESTPLATE, LONG_CAPES_OR_SHOULDERS, DYED)
                    .add(EquipmentItemsME.SURCOAT, DYED))
                .add(EquipmentSlot.LEGS, ORC_LEGS)
                .add(EquipmentSlot.FEET, FEET)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.MORDOR_BOW, 3)
                    .add(WeaponItemsME.ORCISH_BOW, 3)
                    .add(Items.BOW))
                .none(EquipmentSlot.OFFHAND))
            .experience(NpcClass.MILITIA_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> MILITIA = POOL.define("militia", NpcClass.builder(RaceRegistry.ORC, TexturePresetsRegistry.MORDOR_ORC)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .include(RUSTED_HELMETS)
                    .addAll(EquipmentItemsME.RUSTED_MORDOR_KETTLE_HAT,
                            EquipmentItemsME.ORCISH_BRACED_HELMET,
                            EquipmentItemsME.ORCISH_HELMET,
                            EquipmentItemsME.RUSTED_MORDOR_KETTLE_HAT_WITH_COIF))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addWithCapes(EquipmentItemsME.ORCISH_LEATHER_SCALE_VEST, CAPES, DYED)
                    .addWithCapes(EquipmentItemsME.RUSTED_ORCISH_MAIL_SHIRT, 2, OrcGear.LONG_CAPES)
                    .addWithCapes(EquipmentItemsME.RUSTED_ORCISH_MAIL_HAUBERK, 2, OrcGear.LONG_CAPES)
                    .addEach(EquipmentItemsME.ORCISH_LEATHER_CHESTPLATE, LONG_CAPES_OR_SHOULDERS, DYED))
                .add(EquipmentSlot.LEGS, ORC_LEGS)
                .add(EquipmentSlot.FEET, FEET)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.CRUDE_SPEAR, 3)
                    .add(WeaponItemsME.ORC_SPEAR, 2)
                    .add(WeaponItemsME.ORC_AXE, 2)
                    .add(WeaponItemsME.CRUDE_FALCHION, 3)
                    .add(WeaponItemsME.ORC_SWORD, 2))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.MORDOR_ROUND_SHIELD, 3)
                    .add(WeaponItemsME.MORDOR_PAINTED_ROUND_SHIELD, 2)
                    .add(WeaponItemsME.MORDOR_BLACK_ROUND_SHIELD, 2)
                    .none()))
            .experience(NpcClass.MILITIA_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> WARRIOR = POOL.define("warrior", NpcClass.builder(RaceRegistry.ORC, TexturePresetsRegistry.MORDOR_ORC)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(3)
                    .add(EquipmentItemsME.MORDOR_HELMET, 3)
                    .add(EquipmentItemsME.MORDOR_NASAL_HELMET, 3)
                    .add(EquipmentItemsME.MORDOR_KETTLE_HAT, 2)
                    .add(EquipmentItemsME.MORDOR_KETTLE_HAT_WITH_COIF, 2)
                    .addAll(EquipmentItemsME.MORDOR_MANDIBLE_HELMET,
                            EquipmentItemsME.MORDOR_SALLET,
                            EquipmentItemsME.MORDOR_CREST_HELMET))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addWithCapes(EquipmentItemsME.MORDOR_CUIRASS, 3, CAPES, DYED)
                    .addWithCapes(EquipmentItemsME.MORDOR_PAINTED_CUIRASS, 3, CAPES, DYED)
                    .addWithCapes(EquipmentItemsME.MORDOR_CHESTPLATE, 3, CAPES, DYED)
                    .addWithCapes(EquipmentItemsME.MORDOR_GORGET_HAUBERK, 3, CAPES, DYED)
                    .addWithCapes(EquipmentItemsME.MORDOR_REINFORCED_COAT, 3, CAPES, DYED))
                .add(EquipmentSlot.LEGS, ORC_LEGS)
                .add(EquipmentSlot.FEET, FEET)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.MORDOR_SPEAR, 3)
                    .add(WeaponItemsME.MORDOR_AXE, 2)
                    .add(WeaponItemsME.MORDOR_FALCHION, 2)
                    .add(WeaponItemsME.ORC_SWORD, 2)
                    .add(WeaponItemsME.ORC_AXE, 2)
                    .add(WeaponItemsME.ORC_SPEAR, 2))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.MORDOR_BRACED_SHIELD, 3)
                    .add(WeaponItemsME.MORDOR_BLACK_BRACED_SHIELD, 2)
                    .add(WeaponItemsME.MORDOR_PAINTED_BRACED_SHIELD, 2)
                    .add(WeaponItemsME.MORDOR_LARGE_SHIELD, 3)
                    .add(WeaponItemsME.MORDOR_BLACK_LARGE_SHIELD, 2)
                    .add(WeaponItemsME.MORDOR_PAINTED_LARGE_SHIELD, 2)
                    .add(WeaponItemsME.GONDORIAN_CONVERTED_SHIELD)
                    .none()))
            .experience(NpcClass.SOLDIER_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> VETERAN = POOL.define("veteran", NpcClass.builder(RaceRegistry.URUK, TexturePresetsRegistry.MORDOR_BLACK_URUK)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, EquipmentItemsME.BLACK_URUK_PLATE_HELMET)
                .add(EquipmentSlot.CHEST, EquipmentItemsME.BLACK_URUK_PLATE_CHESTPLATE)
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.BLACK_URUK_PLATE_LEGGINGS, 3)
                    .add(EquipmentItemsME.ORCISH_REINFORCED_LEATHER_SKIRT))
                .add(EquipmentSlot.FEET, EquipmentItemsME.BLACK_URUK_PLATE_BOOTS)
                .add(EquipmentSlot.MAINHAND, ELITE_MAINHAND)
                .add(EquipmentSlot.OFFHAND, ELITE_OFFHAND))
            .experience(NpcClass.KNIGHT_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> CAPTAIN = POOL.define("captain", NpcClass.builder(RaceRegistry.URUK, TexturePresetsRegistry.MORDOR_BLACK_URUK)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, EquipmentItemsME.BLACK_URUK_COMMANDER_HELMET)
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addWithCapes(EquipmentItemsME.BLACK_URUK_COMMANDER_CHESTPLATE, List.of(DYED_CAPE, cape(BackAttachmentsME.SHOULDER_CAPE_LEFT, ALL_COLORS), cape(BackAttachmentsME.SHOULDER_CAPE_RIGHT, ALL_COLORS))))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.BLACK_URUK_PLATE_LEGGINGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.BLACK_URUK_PLATE_BOOTS)
                .add(EquipmentSlot.MAINHAND, ELITE_MAINHAND)
                .add(EquipmentSlot.OFFHAND, ELITE_OFFHAND))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.DAY)
            .shunningSun());

    public static final RegistryKey<NpcClass> BLACK_NUMENOREAN = POOL.define("black_numenorean", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.MORDOR_BLACK_NUMENOREAN)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, EquipmentItemsME.MORDOR_BLACK_NUMENOREAN_PLATE_HELMET)
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.MORDOR_BLACK_NUMENOREAN_PLATE_CHESTPLATE, 2))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.MORDOR_BLACK_NUMENOREAN_PLATE_LEGGINGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.MORDOR_BLACK_NUMENOREAN_PLATE_BOOTS)
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.BLACK_NUMENOREAN_SPEAR,
                        WeaponItemsME.BLACK_NUMENOREAN_SWORD,
                        WeaponItemsME.BLACK_NUMENOREAN_AXE)
                .add(EquipmentSlot.OFFHAND, WeaponItemsME.BLACK_NUMENOREAN_TOWER_SHIELD))
            .experience(NpcClass.VETERAN_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> DOL_GULDUR_SCOUT = POOL.define("dol_guldur_scout", NpcClass.builder(RaceRegistry.ORC, TexturePresetsRegistry.MORDOR_ORC)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(3)
                    .add(EquipmentItemsME.DOL_GULDUR_HUNTER_HELMET, 2)
                    .addAll(EquipmentItemsME.DOL_GULDUR_RAIDER_HELMET,
                            EquipmentItemsME.WEATHERED_DOL_GULDUR_RAIDER_HELMET,
                            EquipmentItemsME.RUSTED_ORCISH_MAIL_COIF,
                            EquipmentItemsME.ORCISH_HELMET))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.DOL_GULDUR_PADDED_CHESTPLATE, 5)
                    .add(EquipmentItemsME.DOL_GULDUR_RAIDER_CHESTPLATE, 2)
                    .add(EquipmentItemsME.WEATHERED_DOL_GULDUR_RAIDER_CHESTPLATE, 2)
                    .addWithCapes(EquipmentItemsME.ORCISH_LEATHER_SCALE_VEST, ORC_CAPE, DYED)
                    .addWithCapes(EquipmentItemsME.RUSTED_ORCISH_MAIL_SHIRT, 2, ORC_CAPE)
                    .addWithCapes(EquipmentItemsME.RUSTED_ORCISH_MAIL_HAUBERK, 2, ORC_CAPE)
                    .addEach(EquipmentItemsME.ORCISH_LEATHER_CHESTPLATE, CAPE_OR_SHOULDERS, DYED))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.DOL_GULDUR_RAIDER_COAT, 2)
                    .include(ORC_LEGS))
                .add(EquipmentSlot.FEET, Gear.pool()
                    .include(DOL_GULDUR_FEET)
                    .include(FEET))
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .addAll(WeaponItemsME.ORC_AXE, WeaponItemsME.ORC_SPEAR, WeaponItemsME.ORC_SWORD)
                    .add(WeaponItemsME.DOL_GULDUR_AXE, 2)
                    .add(WeaponItemsME.ORCISH_BOW, 3)
                    .add(Items.BOW))
                .none(EquipmentSlot.OFFHAND))
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, EquipmentItemsME.DOL_GULDUR_EXECUTIONER_HOOD)
                .anyOf(EquipmentSlot.CHEST, EquipmentItemsME.DOL_GULDUR_EXECUTIONER_CHESTPLATE,
                        EquipmentItemsME.WEATHERED_DOL_GULDUR_EXECUTIONER_CHESTPLATE)
                .add(EquipmentSlot.LEGS, OrcGear.skirts(ALL_COLORS))
                .add(EquipmentSlot.FEET, Gear.pool()
                    .include(DOL_GULDUR_FEET)
                    .add(EquipmentItemsME.ORCISH_SANDALS))
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.DOL_GULDUR_AXE)
                .none(EquipmentSlot.OFFHAND))
            .experience(NpcClass.MILITIA_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> DOL_GULDUR_WARRIOR = POOL.define("dol_guldur_warrior", NpcClass.builder(RaceRegistry.ORC, TexturePresetsRegistry.MORDOR_ORC)
            .gear(dolGuldurOutfit(
                    EquipmentItemsME.DOL_GULDUR_MARAUDER_HELMET, EquipmentItemsME.WEATHERED_DOL_GULDUR_MARAUDER_HELMET,
                    EquipmentItemsME.DOL_GULDUR_MARAUDER_CHESTPLATE, EquipmentItemsME.WEATHERED_DOL_GULDUR_MARAUDER_CHESTPLATE,
                    EquipmentItemsME.DOL_GULDUR_MARAUDER_LEGGINGS, EquipmentItemsME.WEATHERED_DOL_GULDUR_MARAUDER_LEGGINGS,
                    EquipmentItemsME.DOL_GULDUR_MARAUDER_BOOTS, EquipmentItemsME.WEATHERED_DOL_GULDUR_MARAUDER_BOOTS))
            .gear(dolGuldurOutfit(
                    EquipmentItemsME.DOL_GULDUR_STALKER_HELMET, EquipmentItemsME.WEATHERED_DOL_GULDUR_STALKER_HELMET,
                    EquipmentItemsME.DOL_GULDUR_STALKER_CHESTPLATE, EquipmentItemsME.WEATHERED_DOL_GULDUR_STALKER_CHESTPLATE,
                    EquipmentItemsME.DOL_GULDUR_STALKER_LEGGINGS, EquipmentItemsME.WEATHERED_DOL_GULDUR_STALKER_LEGGINGS,
                    EquipmentItemsME.DOL_GULDUR_STALKER_BOOTS, EquipmentItemsME.WEATHERED_DOL_GULDUR_STALKER_BOOTS))
            .experience(NpcClass.SOLDIER_XP)
            .shunningSun());

    // Each piece new or weathered
    private static Gear.Builder dolGuldurOutfit(ItemConvertible head, ItemConvertible weatheredHead,
            ItemConvertible chest, ItemConvertible weatheredChest,
            ItemConvertible legs, ItemConvertible weatheredLegs,
            ItemConvertible feet, ItemConvertible weatheredFeet) {
        return Gear.builder()
            .anyOf(EquipmentSlot.HEAD, head, weatheredHead)
            .anyOf(EquipmentSlot.CHEST, chest, weatheredChest)
            .anyOf(EquipmentSlot.LEGS, legs, weatheredLegs)
            .anyOf(EquipmentSlot.FEET, feet, weatheredFeet)
            .add(EquipmentSlot.MAINHAND, DOL_GULDUR_MAINHAND)
            .add(EquipmentSlot.OFFHAND, DOL_GULDUR_OFFHAND);
    }
}
