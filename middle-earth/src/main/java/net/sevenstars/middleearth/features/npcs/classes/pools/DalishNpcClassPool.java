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
import net.sevenstars.middleearth.item.utils.armor.helmetAttachments.HelmetAttachmentsME;
import net.sevenstars.middleearth.registries.content.factions.FactionRegistry;
import net.sevenstars.middleearth.registries.content.races.RaceRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;

import static net.sevenstars.middleearth.features.npcs.classes.data.GearLook.*;

public class DalishNpcClassPool {
    public static final NpcClassPool POOL = new NpcClassPool(FactionRegistry.DALE);

    private static final int CLOAK_BROWN = 0x45392f;

    private static final GearPool MAIL_LEGS = Gear.pool()
        .addAll(EquipmentItemsME.DALISH_MAIL_COAT, EquipmentItemsME.ARMING_SKIRT);

    private static final GearPool HAUBERK_CHEST = Gear.pool()
        .add(EquipmentItemsME.DALISH_MAIL_HAUBERK)
        .add(EquipmentItemsME.DALISH_SCALE_HAUBERK, 2);

    private static final GearPool FUR_HELMETS = Gear.pool()
        .addAll(EquipmentItemsME.DALISH_HELMET_BROWN_FUR, EquipmentItemsME.DALISH_HELMET_BLACK_FUR, EquipmentItemsME.DALISH_HELMET_TAN_FUR);

    private static final GearPool NOBLE_BLADES = Gear.pool()
        .addAll(WeaponItemsME.DALISH_NOBLE_SWORD, WeaponItemsME.DALISH_NOBLE_AXE, WeaponItemsME.DALISH_LONGSWORD);

    public static final RegistryKey<NpcClass> PEASANT = POOL.define("peasant", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.DALE_PEASANT)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.BAGGY_HAT, 2)
                    .addAll(EquipmentItemsME.STRAW_HAT, EquipmentItemsME.LEATHER_SKULLCAP)
                    .none(10))
                .add(EquipmentSlot.FEET, EquipmentItemsME.DALISH_BOOTS)
                .none(EquipmentSlot.MAINHAND), 10)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.TAN_FUR_HOOD, hoodDown(HelmetAttachmentsME.TAN_FUR_HOOD))
                    .add(EquipmentItemsME.GRAY_FUR_HOOD, hoodDown(HelmetAttachmentsME.GRAY_FUR_HOOD))
                    .add(EquipmentItemsME.BROWN_FUR_HOOD, hoodDown(HelmetAttachmentsME.BROWN_FUR_HOOD))
                    .none())
                .add(EquipmentSlot.CHEST, EquipmentItemsME.CLOAK, color(CLOAK_BROWN))
                .add(EquipmentSlot.FEET, EquipmentItemsME.DALISH_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.DALISH_DAGGER, 2)
                    .none(3)))
            .experience(NpcClass.CIVILIAN_XP)
            .routine(NpcRoutines.TIMID_DAY));

    public static final RegistryKey<NpcClass> MILITIA = POOL.define("militia", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.DALE_PEASANT)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .addAll(EquipmentItemsME.DALISH_HELMET, EquipmentItemsME.LEATHER_SKULLCAP)
                    .none(2))
                .add(EquipmentSlot.CHEST, armingCoats())
                .add(EquipmentSlot.LEGS, EquipmentItemsME.ARMING_SKIRT)
                .add(EquipmentSlot.FEET, EquipmentItemsME.DALISH_BOOTS)
                .anyOf(EquipmentSlot.MAINHAND, Items.IRON_SWORD, Items.IRON_SPEAR)
                .anyOf(EquipmentSlot.OFFHAND, WeaponItemsME.ROUND_SHIELD, Items.SHIELD))
            .experience(NpcClass.MILITIA_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> SOLDIER = POOL.define("soldier", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.DALE_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .addAll(EquipmentItemsME.KETTLE_HAT,
                            EquipmentItemsME.KETTLE_HAT_WITH_CLOSED_COIF,
                            EquipmentItemsME.DALISH_HELMET)
                    .include(FUR_HELMETS)
                    .none(4))
                .add(EquipmentSlot.CHEST, EquipmentItemsME.DALISH_MAIL_HAUBERK)
                .add(EquipmentSlot.LEGS, MAIL_LEGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.DALISH_BOOTS)
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.DALISH_SWORD,
                        WeaponItemsME.DALISH_AXE,
                        Items.IRON_SPEAR,
                        WeaponItemsME.DALISH_SPEAR)
                .anyOf(EquipmentSlot.OFFHAND, WeaponItemsME.DALISH_BLUE_OVAL_SHIELD, WeaponItemsME.DALISH_BLUE_BRACED_SHIELD))
            .experience(NpcClass.SOLDIER_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> ARCHER = POOL.define("archer", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.DALE_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.DALISH_HELMET)
                    .include(FUR_HELMETS)
                    .none(4))
                .add(EquipmentSlot.CHEST, armingCoats(cape(BackAttachmentsME.SURCOAT)))
                .add(EquipmentSlot.LEGS, MAIL_LEGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.DALISH_BOOTS)
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.DALISH_LONGBOW, Items.BOW)
                .none(EquipmentSlot.OFFHAND))
            .experience(NpcClass.SOLDIER_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> KNIGHT = POOL.define("knight", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.DALE_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .addAll(EquipmentItemsME.KETTLE_HAT_WITH_CLOSED_COIF, EquipmentItemsME.DALISH_BURGONET)
                    .include(FUR_HELMETS)
                    .none(4))
                .add(EquipmentSlot.CHEST, HAUBERK_CHEST)
                .add(EquipmentSlot.LEGS, MAIL_LEGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.DALISH_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .include(NOBLE_BLADES)
                    .addAll(WeaponItemsME.DALISH_NOBLE_LONGSWORD, WeaponItemsME.DALISH_SPEAR))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none()
                    .addAll(WeaponItemsME.DALISH_BARDING_OVAL_SHIELD, WeaponItemsME.DALISH_BARDING_BRACED_SHIELD)))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> ELITE_ARCHER = POOL.define("elite_archer", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.DALE_SOLDIER)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .include(FUR_HELMETS)
                    .none(2))
                .add(EquipmentSlot.CHEST, HAUBERK_CHEST)
                .add(EquipmentSlot.LEGS, MAIL_LEGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.DALISH_BOOTS)
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.DALISH_NOBLE_LONGBOW))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> VETERAN = POOL.define("veteran", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.DALE_LORD)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .addAll(EquipmentItemsME.BARDING_SOLDIER_HELMET, EquipmentItemsME.DALISH_BURGONET)
                    .none())
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .addAll(EquipmentItemsME.BARDING_SOLDIER_CHESTPLATE, EquipmentItemsME.DALISH_SCALE_HAUBERK)
                    .add(EquipmentItemsME.BARDING_SOLDIER_CHESTPLATE, cape(BackAttachmentsME.BARDING_SURCOAT))
                    .add(EquipmentItemsME.DALISH_SCALE_HAUBERK, cape(BackAttachmentsME.BARDING_SURCOAT)))
                .anyOf(EquipmentSlot.LEGS, EquipmentItemsME.DALISH_MAIL_COAT, EquipmentItemsME.BARDING_MAIL_SKIRT)
                .add(EquipmentSlot.FEET, EquipmentItemsME.BARDING_PLATED_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .include(NOBLE_BLADES)
                    .addAll(WeaponItemsME.DALISH_NOBLE_LONGSWORD, WeaponItemsME.DALISH_NOBLE_SPEAR))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none()
                    .addAll(WeaponItemsME.DALISH_BARDING_BRACED_SHIELD,
                            WeaponItemsME.DALISH_BARDING_OVAL_SHIELD,
                            WeaponItemsME.DALISH_BARDING_HEAVY_SHIELD)))
            .experience(NpcClass.VETERAN_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> SERGEANT = POOL.define("sergeant", NpcClass.builder(RaceRegistry.HUMAN, TexturePresetsRegistry.DALE_LORD)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .add(EquipmentItemsME.BARDING_SOLDIER_HELMET)
                    .add(EquipmentItemsME.BARDING_SERGEANT_HELMET, 3)
                    .none(2))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.BARDING_SERGEANT_CHESTPLATE, 4)
                    .add(EquipmentItemsME.BARDING_SOLDIER_CHESTPLATE, cape(BackAttachmentsME.BARDING_SERGEANT_CAPE)))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.BARDING_MAIL_SKIRT)
                .add(EquipmentSlot.FEET, EquipmentItemsME.BARDING_PLATED_BOOTS)
                .add(EquipmentSlot.MAINHAND, NOBLE_BLADES)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none()
                    .addAll(WeaponItemsME.DALISH_ROYAL_HEAVY_SHIELD,
                            WeaponItemsME.DALISH_ROYAL_ROUND_SHIELD,
                            WeaponItemsME.DALISH_BARDING_HEAVY_SHIELD)))
            .experience(NpcClass.LEADER_XP)
            .routine(NpcRoutines.DAY));

    private static GearPool armingCoats(GearLook... looks) {
        return Gear.pool()
            .add(EquipmentItemsME.DALISH_ARMING_COAT_BROWN_FUR, looks)
            .add(EquipmentItemsME.DALISH_ARMING_COAT_BLACK_FUR, looks)
            .add(EquipmentItemsME.DALISH_ARMING_COAT_TAN_FUR, looks);
    }
}
