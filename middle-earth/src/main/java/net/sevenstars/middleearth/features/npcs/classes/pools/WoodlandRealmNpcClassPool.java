package net.sevenstars.middleearth.features.npcs.classes.pools;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.entity.EntitiesME;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.classes.NpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.NpcRoutines;
import net.sevenstars.middleearth.resources.datas.attributes.AttributeRoll;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.GearLook;
import net.sevenstars.middleearth.features.npcs.classes.data.GearPool;
import net.sevenstars.middleearth.features.npcs.classes.data.Mount;
import net.sevenstars.middleearth.item.EquipmentItemsME;
import net.sevenstars.middleearth.item.WeaponItemsME;
import net.sevenstars.middleearth.item.utils.armor.backAttachments.BackAttachmentsME;
import net.sevenstars.middleearth.item.utils.armor.helmetAttachments.HelmetAttachmentsME;
import net.sevenstars.middleearth.registries.content.factions.FactionRegistry;
import net.sevenstars.middleearth.registries.content.races.RacePools;
import net.sevenstars.middleearth.registries.content.races.RaceRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;

import java.util.List;

import static net.sevenstars.middleearth.features.npcs.classes.data.GearLook.*;

public class WoodlandRealmNpcClassPool {
    public static final NpcClassPool POOL = new NpcClassPool(FactionRegistry.WOODLAND_REALM);

    private static final int FOREST_GREEN = 0x0b2d11;
    private static final int MOSS_GREEN = 0x315534;
    private static final int OLIVE_GREEN = 0x4a5110;
    private static final int BARK_BROWN = 0x3a261b;
    private static final int SENTINEL_BROWN = 0x45311d;
    private static final int SENTINEL_HOOD_GREEN = 0x20351a;
    private static final int RANGER_GREEN = 0x424733;
    private static final List<Integer> ARTISAN_COLORS = List.of(OLIVE_GREEN, FOREST_GREEN, MOSS_GREEN);

    private static final GearLook BROWN_CAPE = cape(BackAttachmentsME.CAPE, BARK_BROWN);

    private static final GearPool HEAVY_SHIELDS = Gear.pool()
        .addAll(WeaponItemsME.WOODLAND_REALM_HEAVY_SHIELD,
                WeaponItemsME.WOODLAND_REALM_HEAVY_BLUE_SHIELD,
                WeaponItemsME.WOODLAND_REALM_HEAVY_GREEN_SHIELD);

    private static final GearPool DAGGER_OFFHAND = Gear.pool()
        .none(5)
        .add(WeaponItemsME.WOODLAND_REALM_NOBLE_DAGGER);

    private static final GearPool SENTINEL_FEET = Gear.pool()
        .add(EquipmentItemsME.ELVEN_BOOTS, 3)
        .add(EquipmentItemsME.TRAVELLING_BOOTS);

    private static final GearPool RANGER_FEET = Gear.pool()
        .addAll(EquipmentItemsME.ELVEN_BOOTS, EquipmentItemsME.TRAVELLING_BOOTS);

    private static final GearPool NIGHTSHADE_HEAD = Gear.pool()
        .none()
        .add(EquipmentItemsME.WARRIOR_OF_THE_NIGHTSHADE_HELMET, 3);

    private static final GearPool COMMANDER_HEAD = Gear.pool()
        .none()
        .add(EquipmentItemsME.WOODLAND_REALM_COMMANDER_HELMET, 2);

    public static final RegistryKey<NpcClass> ARTISAN = POOL.define("artisan", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_ELF)
            .gear(Gear.builder()
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .none()
                    .add(EquipmentItemsME.ELVEN_ARMING_COAT, colors(ARTISAN_COLORS))
                    .add(EquipmentItemsME.WOODLAND_REALM_ARMING_COAT, colors(ARTISAN_COLORS)))
                .add(EquipmentSlot.FEET, EquipmentItemsME.ELVEN_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .none(7)
                    .add(WeaponItemsME.WOODLAND_REALM_AXE)))
            .experience(NpcClass.CIVILIAN_XP)
            .routine(NpcRoutines.TIMID_DAY));

    public static final RegistryKey<NpcClass> HUNTER = POOL.define("hunter", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_ELF)
            .gear(Gear.builder()
                .add(EquipmentSlot.CHEST, EquipmentItemsME.WOODLAND_REALM_LEATHER_ARMING_COAT, colors(List.of(FOREST_GREEN, MOSS_GREEN)), BROWN_CAPE)
                .add(EquipmentSlot.FEET, EquipmentItemsME.ELVEN_BOOTS)
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_LONGBOW)
                .add(EquipmentSlot.OFFHAND, DAGGER_OFFHAND))
            .experience(NpcClass.MILITIA_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> SENTINEL = POOL.define("sentinel", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_SENTINEL)
            .gear(withSentinelArms(Gear.builder()
                .add(EquipmentSlot.HEAD, EquipmentItemsME.HOOD, color(SENTINEL_HOOD_GREEN))
                .add(EquipmentSlot.CHEST, EquipmentItemsME.WOODLAND_REALM_LEATHER_ARMING_COAT, color(FOREST_GREEN), cape(BackAttachmentsME.MIRK_LEAF_CAPE))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.ARMING_SKIRT, color(FOREST_GREEN))))
            .gear(withSentinelArms(Gear.builder()
                .add(EquipmentSlot.HEAD, EquipmentItemsME.HOOD, color(SENTINEL_BROWN))
                .add(EquipmentSlot.CHEST, EquipmentItemsME.WOODLAND_REALM_LEATHER_ARMING_COAT, color(SENTINEL_BROWN), cape(BackAttachmentsME.MIRK_BARK_CAPE))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.BRONZED_ELVEN_MAIL_SKIRT)))
            .experience(NpcClass.MILITIA_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> RANGER = POOL.define("ranger", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_ELF)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none()
                    .add(EquipmentItemsME.BRONZED_ELVEN_MAIL_COIF, hood(HelmetAttachmentsME.HOOD, List.of(RANGER_GREEN)))
                    .add(EquipmentItemsME.WOODLAND_REALM_BRONZE_TRIMMED_RANGER_HELMET, 3))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.WOODLAND_REALM_LEATHER_ARMING_COAT, color(RANGER_GREEN), BROWN_CAPE)
                    .add(EquipmentItemsME.WOODLAND_REALM_LEATHER_BRONZED_ARMING_COAT, color(RANGER_GREEN), BROWN_CAPE)
                    .add(EquipmentItemsME.BRONZED_ELVEN_GORGET_MAIL_HAUBERK, color(RANGER_GREEN), BROWN_CAPE))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.ELVEN_ARMING_SKIRT, color(RANGER_GREEN))
                    .add(EquipmentItemsME.BRONZED_ELVEN_MAIL_SKIRT))
                .add(EquipmentSlot.FEET, RANGER_FEET)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.WOODLAND_REALM_LONGBOW, 3)
                    .add(WeaponItemsME.WOODLAND_REALM_BOW)), 3)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none()
                    .add(EquipmentItemsME.WOODLAND_REALM_SILVER_TRIMMED_RANGER_HELMET, 2))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.WOODLAND_REALM_LEATHER_SILVER_ARMING_COAT, color(BARK_BROWN), BROWN_CAPE)
                    .add(EquipmentItemsME.ELVEN_SILVER_GORGET_MAIL_HAUBERK, color(RANGER_GREEN), BROWN_CAPE))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.ELVEN_ARMING_SKIRT, color(BARK_BROWN))
                    .add(EquipmentItemsME.BRONZED_ELVEN_MAIL_SKIRT))
                .add(EquipmentSlot.FEET, RANGER_FEET)
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_LONGBOW))
            .experience(NpcClass.MILITIA_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> WARRIOR = POOL.define("warrior", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_ELF)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none()
                    .add(EquipmentItemsME.WOODLAND_REALM_SOLDIER_HELMET, 2))
                .add(EquipmentSlot.CHEST, EquipmentItemsME.WOODLAND_REALM_SOLDIER_CHESTPLATE)
                .add(EquipmentSlot.LEGS, EquipmentItemsME.WOODLAND_REALM_SOLDIER_LEGGINGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.WOODLAND_REALM_SOLDIER_BOOTS)
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_SWORD, WeaponItemsME.WOODLAND_REALM_AXE)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none(2)
                    .include(HEAVY_SHIELDS)))
            .experience(NpcClass.SOLDIER_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> LANCER = POOL.define("lancer", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_ELF)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none()
                    .add(EquipmentItemsME.WOODLAND_REALM_CAVALRY_HELMET, 3))
                .add(EquipmentSlot.CHEST, EquipmentItemsME.WOODLAND_REALM_GILDED_SCALE_HAUBERK, cape(BackAttachmentsME.WOODLAND_REALM_SOLDIER_CAPE))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.WOODLAND_REALM_GILDED_SCALE_SKIRT)
                .add(EquipmentSlot.FEET, EquipmentItemsME.WOODLAND_REALM_SOLDIER_BOOTS)
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_SPEAR)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none()
                    .include(HEAVY_SHIELDS)))
            .mount(Mount.of(EntitiesME.GREAT_HORN).armor(EquipmentItemsME.GREAT_HORN_PLATE_ARMOR))
            .experience(NpcClass.SOLDIER_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> NIGHTSHADE = POOL.define("nightshade", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_NIGHTSHADE)
            .gear(nightshadeArmor()
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_NOBLE_LONGBOW))
            .gear(nightshadeArmor()
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_NOBLE_SWORD)
                .anyOf(EquipmentSlot.OFFHAND, WeaponItemsME.WOODLAND_REALM_NOBLE_DAGGER,
                        WeaponItemsME.WOODLAND_REALM_NIGHTSHADE_SHIELD))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> ELVEN_KINGS_GUARD = POOL.define("elven_kings_guard", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_ELF)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, EquipmentItemsME.WOODLAND_REALM_ROYAL_GUARD_HELMET)
                .add(EquipmentSlot.CHEST, EquipmentItemsME.WOODLAND_REALM_SCALE_HAUBERK, cape(BackAttachmentsME.WOODLAND_REALM_ROYAL_GUARD_CAPE))
                .add(EquipmentSlot.LEGS, EquipmentItemsME.WOODLAND_REALM_SCALE_SKIRT)
                .add(EquipmentSlot.FEET, EquipmentItemsME.WOODLAND_REALM_SOLDIER_BOOTS)
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_SPEAR))
            .experience(NpcClass.KNIGHT_XP)
            .routine(NpcRoutines.SHIFTS));

    public static final RegistryKey<NpcClass> COMMANDER = POOL.define("commander", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_COMMANDER)
            .gear(commanderArmor()
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_NOBLE_SPEAR,
                        WeaponItemsME.WOODLAND_REALM_NOBLE_AXE)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none()
                    .add(WeaponItemsME.WOODLAND_REALM_HEAVY_ORNAMENTED_SHIELD)
                    .add(WeaponItemsME.WOODLAND_REALM_HEAVY_ORNAMENTED_GREEN_SHIELD)), 2)
            .gear(commanderArmor()
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_NOBLE_SWORD)
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none(2)
                    .add(WeaponItemsME.WOODLAND_REALM_NOBLE_DAGGER)))
            .gear(commanderArmor()
                .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_NOBLE_LONGBOW))
            .experience(NpcClass.VETERAN_XP)
            .routine(NpcRoutines.DAY));

    public static final RegistryKey<NpcClass> WARDEN_OF_THE_GLADE = POOL.define("warden_of_the_glade", NpcClass.builder(RaceRegistry.ELF, TexturePresetsRegistry.WOODLAND_REALM_WARDEN_OF_THE_GLADE)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none()
                    .add(EquipmentItemsME.WARDEN_OF_THE_GLADE_HELMET, 3))
                .add(EquipmentSlot.CHEST, EquipmentItemsME.WARDEN_OF_THE_GLADE_CHESTPLATE)
                .add(EquipmentSlot.LEGS, EquipmentItemsME.WARDEN_OF_THE_GLADE_LEGGINGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.WARDEN_OF_THE_GLADE_BOOTS)
                .anyOf(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_NOBLE_SWORD,
                        WeaponItemsME.WOODLAND_REALM_NOBLE_SPEAR,
                        WeaponItemsME.WOODLAND_REALM_NOBLE_AXE)
                .add(EquipmentSlot.OFFHAND, WeaponItemsME.WOODLAND_REALM_HEAVY_ORNAMENTED_GREEN_SHIELD))
            .attributes(
                    AttributeRoll.between(EntityAttributes.MOVEMENT_SPEED, 0.25, 0.30),
                    AttributeRoll.of(EntityAttributes.MAX_HEALTH, 28),
                    AttributeRoll.between(EntityAttributes.ARMOR, 10, 20),
                    // Does 1.5x damage, with 1 -> 2 base damage (strong)
                    AttributeRoll.between(EntityAttributes.ATTACK_DAMAGE, 1, 2)
                            .modifier(RacePools.RaceAttributes.TOTAL_DAMAGE_MODIFIER, 1.5, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            )
            .experience(NpcClass.LEADER_XP)
            .routine(NpcRoutines.SHIFTS));

    private static Gear.Builder withSentinelArms(Gear.Builder clothes) {
        return clothes
            .add(EquipmentSlot.FEET, SENTINEL_FEET)
            .add(EquipmentSlot.MAINHAND, WeaponItemsME.WOODLAND_REALM_LONGBOW)
            .add(EquipmentSlot.OFFHAND, DAGGER_OFFHAND);
    }

    private static Gear.Builder nightshadeArmor() {
        return Gear.builder()
            .add(EquipmentSlot.HEAD, NIGHTSHADE_HEAD)
            .add(EquipmentSlot.CHEST, EquipmentItemsME.WARRIOR_OF_THE_NIGHTSHADE_CHESTPLATE)
            .add(EquipmentSlot.LEGS, EquipmentItemsME.WARRIOR_OF_THE_NIGHTSHADE_LEGGINGS)
            .add(EquipmentSlot.FEET, EquipmentItemsME.WARRIOR_OF_THE_NIGHTSHADE_BOOTS);
    }

    private static Gear.Builder commanderArmor() {
        return Gear.builder()
            .add(EquipmentSlot.HEAD, COMMANDER_HEAD)
            .add(EquipmentSlot.CHEST, EquipmentItemsME.WOODLAND_REALM_COMMANDER_CHESTPLATE)
            .add(EquipmentSlot.LEGS, EquipmentItemsME.WOODLAND_REALM_COMMANDER_LEGGINGS)
            .add(EquipmentSlot.FEET, EquipmentItemsME.WOODLAND_REALM_COMMANDER_BOOTS);
    }
}
