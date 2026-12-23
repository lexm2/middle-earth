package net.sevenstars.middleearth.features.npcs.classes.pools;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.entity.EntitiesME;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.classes.NpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.GearLook;
import net.sevenstars.middleearth.features.npcs.classes.data.GearPool;
import net.sevenstars.middleearth.features.npcs.classes.data.Mount;
import net.sevenstars.middleearth.item.EquipmentItemsME;
import net.sevenstars.middleearth.item.ToolItemsME;
import net.sevenstars.middleearth.item.WeaponItemsME;
import net.sevenstars.middleearth.registries.content.factions.FactionRegistry;
import net.sevenstars.middleearth.registries.content.races.RaceRegistry;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetsRegistry;

import java.util.List;

import static net.sevenstars.middleearth.features.npcs.classes.data.GearLook.*;

public class GoblinTownNpcClassPool {
    public static final NpcClassPool POOL = new NpcClassPool(FactionRegistry.GOBLIN_TOWN).shunningSun();

    private static final int BROWN = 0x61554e;
    private static final int BROWN_GOBLIN = 7628899;
    private static final List<Integer> ALL_COLORS = List.of(BROWN, OrcGear.DARK_BROWN);
    private static final GearLook DYED = colors(ALL_COLORS);

    private static final GearPool LEGS = Gear.pool()
        .add(EquipmentItemsME.GOBLIN_TOWN_LEATHER_SKIRT, DYED)
        .add(EquipmentItemsME.GOBLIN_TOWN_LOINCLOTH, DYED)
        .add(EquipmentItemsME.ORCISH_LEATHER_SKIRT, DYED);

    private static final GearPool FUR_BOOTS = Gear.pool()
        .addAll(EquipmentItemsME.ORCISH_BROWN_FUR_BOOTS, EquipmentItemsME.ORCISH_TAN_FUR_BOOTS, EquipmentItemsME.ORCISH_BLACK_FUR_BOOTS);

    private static final GearPool FEET = Gear.pool()
        .add(EquipmentItemsME.GOBLIN_TOWN_SANDALS, 4)
        .add(EquipmentItemsME.ORCISH_SANDALS, 3)
        .include(FUR_BOOTS);

    // The chests of those without the heavy carapace
    private static final GearPool LIGHT_CHEST = Gear.pool()
        .add(EquipmentItemsME.GOBLIN_TOWN_BONE_STRAP, 2)
        .add(EquipmentItemsME.GOBLIN_TOWN_RIBCAGE, 2)
        .add(EquipmentItemsME.GOBLIN_TOWN_BONE_SCALE_COAT, 2)
        .add(EquipmentItemsME.GOBLIN_TOWN_CARAPACE_HARNESS, 2)
        .include(OrcGear.leatherTops(ALL_COLORS));

    private static final GearPool CHEST = Gear.pool()
        .add(EquipmentItemsME.GOBLIN_TOWN_REINFORCED_CARAPACE, 4)
        .include(LIGHT_CHEST);

    private static final GearPool CAPS = Gear.pool()
        .addAll(EquipmentItemsME.COOKING_POT_HELMET,
                EquipmentItemsME.GOBLIN_TOWN_CAP,
                EquipmentItemsME.GOBLIN_TOWN_SKULL_CAP,
                EquipmentItemsME.GOBLIN_TOWN_BONE_MANDIBLE_CAP,
                EquipmentItemsME.GOBLIN_TOWN_CROSSBONES_HELMET);

    private static final GearPool OFFHAND = Gear.pool()
        .addAll(WeaponItemsME.GOBLIN_TOWN_WOODEN_SHIELD,
                WeaponItemsME.GOBLIN_TOWN_BONE_SHIELD,
                WeaponItemsME.GOBLIN_TOWN_BONE_WOODEN_SHIELD,
                WeaponItemsME.GOBLIN_TOWN_LEATHER_WOODEN_SHIELD)
        .none();

    private static final GearPool CRUDE_ARMS = Gear.pool()
        .add(WeaponItemsME.CRUDE_SPEAR, 3)
        .add(WeaponItemsME.CRUDE_FALCHION, 3)
        .add(WeaponItemsME.CRUDE_LONGBLADE, 2);

    public static final RegistryKey<NpcClass> GOBLIN = POOL.define("goblin", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.GOBLIN_TOWN_GOBLIN)
            .gear(Gear.builder()
                .none(EquipmentSlot.HEAD)
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .none(12)
                    .addWithCapes(EquipmentItemsME.GOBLIN_TOWN_BONE_STRAP, OrcGear.capeAndShoulders(List.of(BROWN_GOBLIN)), DYED))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.GOBLIN_TOWN_LOINCLOTH, DYED)
                    .add(EquipmentItemsME.GOBLIN_TOWN_LEATHER_SKIRT, DYED)
                    .include(OrcGear.skirts(ALL_COLORS)))
                .add(EquipmentSlot.FEET, Gear.pool()
                    .none(9)
                    .include(FEET))
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.BONE_SPEAR, 2)
                    .add(Items.WOODEN_SPEAR, 2)
                    .add(Items.STONE_SPEAR, 2)
                    .add(WeaponItemsME.BONE_CLEAVER, 2)
                    .add(WeaponItemsME.BONE_SHANK, 2)
                    .add(WeaponItemsME.BONE_AXE, 2))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .none(4)
                    .add(WeaponItemsME.GOBLIN_TOWN_BONE_SHIELD)))
            .experience(NpcClass.CIVILIAN_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> SCOUT = POOL.define("scout", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.GOBLIN_TOWN_GOBLIN)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(2)
                    .include(CAPS))
                .add(EquipmentSlot.CHEST, LIGHT_CHEST)
                .add(EquipmentSlot.LEGS, LEGS)
                .add(EquipmentSlot.FEET, FEET)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.GOBLIN_TOWN_BOW, 6)
                    .add(WeaponItemsME.GOBLIN_CROSSBOW, 3)
                    .add(WeaponItemsME.ORCISH_BOW)))
            .experience(NpcClass.MILITIA_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> WARRIOR = POOL.define("warrior", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.GOBLIN_TOWN_WARRIOR)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(2)
                    .add(EquipmentItemsME.GOBLIN_TOWN_TUNNELER_HELMET, 2)
                    .add(EquipmentItemsME.GOBLIN_TOWN_NASAL_HELMET, 2)
                    .include(CAPS))
                .add(EquipmentSlot.CHEST, CHEST)
                .add(EquipmentSlot.LEGS, LEGS)
                .add(EquipmentSlot.FEET, FEET)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.GOBLIN_TOWN_SPEAR, 3)
                    .add(WeaponItemsME.GOBLIN_TOWN_FALCHION, 3)
                    .add(WeaponItemsME.GOBLIN_TOWN_SHANK)
                    .add(WeaponItemsME.GOBLIN_TOWN_AXE, 4)
                    .include(CRUDE_ARMS)
                    .addAll(WeaponItemsME.CRUDE_DAGGER,
                            ToolItemsME.CRUDE_AXE,
                            WeaponItemsME.BONE_SPEAR,
                            WeaponItemsME.BONE_CLEAVER,
                            WeaponItemsME.BONE_SHANK,
                            WeaponItemsME.BONE_AXE))
                .add(EquipmentSlot.OFFHAND, OFFHAND))
            .experience(NpcClass.SOLDIER_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> RIDER = POOL.define("rider", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.GOBLIN_TOWN_WARRIOR)
            .gear(Gear.builder()
                .anyOf(EquipmentSlot.HEAD, EquipmentItemsME.GOBLIN_TOWN_SKULL_CAP,
                        EquipmentItemsME.GOBLIN_TOWN_BONE_MANDIBLE_CAP,
                        EquipmentItemsME.GOBLIN_TOWN_MANDIBLE_HELMET)
                .add(EquipmentSlot.CHEST, CHEST)
                .add(EquipmentSlot.LEGS, LEGS)
                .add(EquipmentSlot.FEET, FEET)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.GOBLIN_TOWN_SPEAR, 5)
                    .add(WeaponItemsME.GOBLIN_TOWN_FALCHION, 3)
                    .add(WeaponItemsME.GOBLIN_TOWN_AXE, 2)
                    .include(CRUDE_ARMS)
                    .addAll(WeaponItemsME.BONE_SPEAR, WeaponItemsME.BONE_CLEAVER, WeaponItemsME.BONE_AXE))
                .add(EquipmentSlot.OFFHAND, OFFHAND))
            .mount(Mount.of(EntitiesME.WARG).armor(EquipmentItemsME.WARG_REINFORCED_LEATHER_ARMOR))
            .experience(NpcClass.KNIGHT_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> VETERAN = POOL.define("veteran", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.GOBLIN_TOWN_BRUTE)
            .gear(Gear.builder()
                .anyOf(EquipmentSlot.HEAD, EquipmentItemsME.GOBLIN_TOWN_SKULKER_GUARD_HELMET,
                        EquipmentItemsME.GOBLIN_TOWN_HEAVY_NASAL_HELMET,
                        EquipmentItemsME.GOBLIN_TOWN_MANDIBLE_HELMET)
                .anyOf(EquipmentSlot.CHEST, EquipmentItemsME.GOBLIN_TOWN_CRUDE_SCALE_CHESTPLATE,
                        EquipmentItemsME.GOBLIN_TOWN_BELLY_PLATE)
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.ORCISH_MAIL_COAT)
                    .add(EquipmentItemsME.GOBLIN_TOWN_LOINCLOTH, DYED))
                .add(EquipmentSlot.FEET, FUR_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.GOBLIN_TOWN_SCIMITAR, 5)
                    .add(WeaponItemsME.GOBLIN_TOWN_SPEAR, 4)
                    .add(WeaponItemsME.GOBLIN_TOWN_FALCHION, 3)
                    .add(WeaponItemsME.GOBLIN_TOWN_AXE, 2))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.GOBLIN_TOWN_HEAVY_SHIELD, 4)
                    .add(WeaponItemsME.GOBLIN_TOWN_BONE_WOODEN_SHIELD)))
            .experience(NpcClass.KNIGHT_XP)
            .shunningSun());
}
