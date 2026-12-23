package net.sevenstars.middleearth.features.npcs.classes.pools;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.block.registration.DecorativeBlockRegistryME;
import net.sevenstars.middleearth.entity.EntitiesME;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.classes.NpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.NpcRoutines;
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

public class MoriaNpcClassPool {
    public static final NpcClassPool POOL = new NpcClassPool(FactionRegistry.MORIA).shunningSun();

    private static final int DARK_RED = 0x2e2624;
    private static final List<Integer> ALL_COLORS = List.of(DARK_RED, OrcGear.DARK_BROWN);
    private static final GearLook DYED = colors(ALL_COLORS);

    private static final GearPool SNAGA_HELMETS = Gear.pool()
        .addAll(EquipmentItemsME.MORIA_GOBLIN_SNAGA_HELMET, EquipmentItemsME.MORIA_GOBLIN_SNAGA_NASAL_HELMET);

    private static final GearPool COIFED_SNAGA_HELMETS = Gear.pool()
        .include(SNAGA_HELMETS)
        .addAll(EquipmentItemsME.RUSTED_ORCISH_MAIL_COIF, EquipmentItemsME.ORCISH_MAIL_COIF);

    private static final GearPool SNAGA_PLATES = Gear.pool()
        .add(EquipmentItemsME.MORIA_GOBLIN_SNAGA_CUIRASS, 2)
        .add(EquipmentItemsME.MORIA_GOBLIN_SNAGA_BELLY_PLATE);

    private static final GearPool LEATHER_TOPS = OrcGear.leatherTops(ALL_COLORS);

    private static final GearPool MILITIA_CHEST = Gear.pool()
        .include(SNAGA_PLATES)
        .addAll(EquipmentItemsME.ORCISH_MAIL_SHIRT, EquipmentItemsME.ORCISH_MAIL_HAUBERK)
        .include(LEATHER_TOPS);

    private static final GearPool RUINED_SHIELDS = Gear.pool()
        .addAll(WeaponItemsME.MORIA_GOBLINS_BUCKLER_SHIELD,
                WeaponItemsME.RUINED_DWARVEN_SHIELD,
                WeaponItemsME.RUINED_DWARVEN_CROSS_SHIELD,
                WeaponItemsME.RUINED_DWARVEN_ORNAMENTED_SHIELD,
                WeaponItemsME.RUINED_DWARVEN_REINFORCED_SHIELD);

    private static final GearPool HOOKED_ARMS = Gear.pool()
        .add(WeaponItemsME.MORIA_GOBLIN_HOOKBLADE, 3)
        .add(WeaponItemsME.MORIA_GOBLIN_HOOKAXE, 2)
        .add(WeaponItemsME.MORIA_GOBLIN_FALCHION, 2);

    public static final RegistryKey<NpcClass> GOBLIN = POOL.define("goblin", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.MORIA_GOBLIN)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(4)
                    .include(SNAGA_HELMETS))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .none()
                    .include(SNAGA_PLATES)
                    .include(LEATHER_TOPS))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.MORIA_GOBLIN_SNAGA_SKIRT)
                    .add(EquipmentItemsME.MORIA_GOBLIN_CLOTH_COAT, DYED)
                    .include(OrcGear.skirts(ALL_COLORS)))
                .add(EquipmentSlot.FEET, EquipmentItemsME.ORCISH_SANDALS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.BONE_SPEAR, 4)
                    .add(WeaponItemsME.BONE_CLEAVER, 3)
                    .add(WeaponItemsME.BONE_AXE, 3)
                    .add(WeaponItemsME.BONE_SHANK, 2)
                    .add(WeaponItemsME.CRUDE_SPEAR, 2)
                    .addAll(WeaponItemsME.CRUDE_DAGGER, WeaponItemsME.CRUDE_FALCHION))
                .none(EquipmentSlot.OFFHAND))
            .experience(NpcClass.CIVILIAN_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> MILITIA = POOL.define("militia", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.MORIA_GOBLIN)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(8)
                    .include(COIFED_SNAGA_HELMETS))
                .add(EquipmentSlot.CHEST, MILITIA_CHEST)
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.MORIA_GOBLIN_SNAGA_SKIRT, DYED)
                    .add(EquipmentItemsME.ORCISH_STRIP_LEATHER_SKIRT, DYED)
                    .addAll(EquipmentItemsME.MORIA_GOBLIN_CLOTH_COAT,
                            EquipmentItemsME.ORCISH_REINFORCED_LEATHER_SKIRT,
                            EquipmentItemsME.ORCISH_REINFORCED_STRIP_LEATHER_SKIRT)
                    .add(EquipmentItemsME.ORCISH_LEATHER_SKIRT, DYED))
                .add(EquipmentSlot.FEET, EquipmentItemsME.ORCISH_SANDALS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.CRUDE_SPEAR, 3)
                    .add(WeaponItemsME.CRUDE_FALCHION, 2)
                    .add(WeaponItemsME.CRUDE_DAGGER, 2)
                    .add(ToolItemsME.CRUDE_AXE, 2)
                    .add(WeaponItemsME.MORIA_GOBLIN_SHANK)
                    .add(WeaponItemsME.ORC_SPEAR, 2))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .include(RUINED_SHIELDS)
                    .none(3)))
            .experience(NpcClass.MILITIA_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> SCOUT = POOL.define("scout", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.MORIA_GOBLIN)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(8)
                    .add(EquipmentItemsME.MORIA_GOBLIN_BITER_HELMET)
                    .include(COIFED_SNAGA_HELMETS))
                .add(EquipmentSlot.CHEST, MILITIA_CHEST)
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.MORIA_GOBLIN_SNAGA_SKIRT, DYED)
                    .add(EquipmentItemsME.MORIA_GOBLIN_CLOTH_COAT, DYED)
                    .include(OrcGear.skirts(ALL_COLORS)))
                .add(EquipmentSlot.FEET, EquipmentItemsME.ORCISH_SANDALS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.MORIA_GOBLIN_BOW, 5)
                    .add(WeaponItemsME.GOBLIN_CROSSBOW, 4)
                    .add(WeaponItemsME.ORCISH_BOW)))
            .experience(NpcClass.MILITIA_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> WARRIOR = POOL.define("warrior", NpcClass.builder(RaceRegistry.GOBLIN, TexturePresetsRegistry.MORIA_GOBLIN)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none(5)
                    .add(EquipmentItemsME.MORIA_GOBLIN_SCREECHER_HELMET)
                    .add(EquipmentItemsME.MORIA_GOBLIN_MANDIBLE_HELMET, 2)
                    .add(EquipmentItemsME.MORIA_GOBLIN_BITER_HELMET, 2)
                    .add(EquipmentItemsME.MORIA_GOBLIN_CHARGER_HELMET, 2)
                    .add(EquipmentItemsME.MORIA_RUINED_DWARVEN_HELMET, 2)
                    .add(EquipmentItemsME.ORCISH_MAIL_COIF, 2))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.MORIA_GOBLIN_HAUBERK, 2)
                    .add(EquipmentItemsME.MORIA_RUINED_DWARVEN_HAUBERK, 2)
                    .add(EquipmentItemsME.MORIA_GOBLIN_REINFORCED_COAT, 2)
                    .addAll(EquipmentItemsME.ORCISH_MAIL_SHIRT, EquipmentItemsME.ORCISH_MAIL_HAUBERK))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .add(EquipmentItemsME.MORIA_GOBLIN_CLOTH_COAT, DYED)
                    .include(OrcGear.skirts(ALL_COLORS))
                    .add(EquipmentItemsME.ORCISH_MAIL_COAT, DYED))
                .add(EquipmentSlot.FEET, EquipmentItemsME.MORIA_GOBLIN_CRUDE_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.MORIA_GOBLIN_SPEAR, 4)
                    .add(WeaponItemsME.MORIA_GOBLIN_FALCHION, 3)
                    .add(WeaponItemsME.MORIA_GOBLIN_SHANK, 2)
                    .addAll(WeaponItemsME.ORC_SPEAR,
                            WeaponItemsME.CRUDE_FALCHION,
                            ToolItemsME.CRUDE_AXE,
                            ToolItemsME.BURZUM_STEEL_AXE))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .add(WeaponItemsME.MORIA_GOBLINS_HEAVY_SHIELD)
                    .include(RUINED_SHIELDS)
                    .none(2)))
            .experience(NpcClass.SOLDIER_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> RIDER = POOL.define("rider", NpcClass.builder(RaceRegistry.ORC, TexturePresetsRegistry.MORIA_GOBLIN)
            .gear(Gear.builder()
                .add(EquipmentSlot.HEAD, Gear.pool()
                    .none()
                    .addAll(EquipmentItemsME.MORIA_GOBLIN_SCREECHER_HELMET,
                            EquipmentItemsME.MORIA_GOBLIN_BITER_HELMET,
                            EquipmentItemsME.MORIA_GOBLIN_CHARGER_HELMET,
                            EquipmentItemsME.MORIA_GOBLIN_MANDIBLE_HELMET))
                .add(EquipmentSlot.CHEST, Gear.pool()
                    .add(EquipmentItemsME.MORIA_GOBLIN_SCREECHER_CHESTPLATE, 2)
                    .add(EquipmentItemsME.MORIA_GOBLIN_REINFORCED_COAT))
                .add(EquipmentSlot.LEGS, Gear.pool()
                    .include(OrcGear.skirts(ALL_COLORS))
                    .add(EquipmentItemsME.MORIA_GOBLIN_CLOTH_COAT, 2, DYED))
                .add(EquipmentSlot.FEET, EquipmentItemsME.GUNDABAD_LACED_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.MORIA_GOBLIN_SPEAR, 2)
                    .add(WeaponItemsME.MORIA_GOBLIN_FALCHION, 2)
                    .add(WeaponItemsME.MORIA_GOBLIN_BOW, 2)
                    .addAll(WeaponItemsME.GOBLIN_CROSSBOW, WeaponItemsME.ORC_SPEAR, ToolItemsME.BURZUM_STEEL_AXE))
                .add(EquipmentSlot.OFFHAND, Gear.pool()
                    .addAll(DecorativeBlockRegistryME.CRUDE_CHAIN, DecorativeBlockRegistryME.CRUDE_BROAD_CHAIN)
                    .none(2)))
            .mount(Mount.of(EntitiesME.WARG))
            .experience(NpcClass.KNIGHT_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> VETERAN = POOL.define("veteran", NpcClass.builder(RaceRegistry.ORC, TexturePresetsRegistry.MORIA_GOBLIN)
            .gear(Gear.builder()
                .anyOf(EquipmentSlot.HEAD, EquipmentItemsME.MORIA_GOBLIN_BITER_HELMET,
                        EquipmentItemsME.MORIA_GOBLIN_MANDIBLE_HELMET)
                .anyOf(EquipmentSlot.CHEST, EquipmentItemsME.MORIA_GOBLIN_CHIEF_CHESTPLATE,
                        EquipmentItemsME.MORIA_GOBLIN_REINFORCED_COAT,
                        EquipmentItemsME.MORIA_GOBLIN_SCREECHER_CHESTPLATE)
                .anyOf(EquipmentSlot.LEGS, EquipmentItemsME.MORIA_GOBLIN_SCREECHER_LEGGINGS,
                        EquipmentItemsME.MORIA_GOBLIN_CHIEF_LEGGINGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.MORIA_GOBLIN_SCREECHER_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .include(HOOKED_ARMS)
                    .add(WeaponItemsME.MORIA_GOBLIN_SPEAR, 2))
                .add(EquipmentSlot.OFFHAND, WeaponItemsME.MORIA_GOBLINS_HEAVY_SHIELD))
            .gear(Gear.builder()
                .armor(EquipmentItemsME.MORIA_GOBLIN_SCREECHER_HELMET, EquipmentItemsME.MORIA_GOBLIN_SCREECHER_CHESTPLATE,
                        EquipmentItemsME.MORIA_GOBLIN_SCREECHER_LEGGINGS, EquipmentItemsME.MORIA_GOBLIN_SCREECHER_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .add(WeaponItemsME.MORIA_GOBLIN_SPEAR, 3)
                    .add(WeaponItemsME.MORIA_GOBLIN_HOOKAXE, 2)
                    .add(WeaponItemsME.MORIA_GOBLIN_FALCHION, 2)
                    .add(WeaponItemsME.MORIA_GOBLIN_HOOKBLADE))
                .add(EquipmentSlot.OFFHAND, WeaponItemsME.MORIA_GOBLINS_HEAVY_SHIELD), 4)
            .experience(NpcClass.VETERAN_XP)
            .shunningSun());

    public static final RegistryKey<NpcClass> CHIEF = POOL.define("chief", NpcClass.builder(RaceRegistry.URUK, TexturePresetsRegistry.MORIA_GOBLIN)
            .gear(Gear.builder()
                .anyOf(EquipmentSlot.HEAD, EquipmentItemsME.MORIA_GOBLIN_CAPTAIN_HELMET,
                        EquipmentItemsME.MORIA_GOBLIN_CHIEF_HELMET)
                .add(EquipmentSlot.CHEST, EquipmentItemsME.MORIA_GOBLIN_CHIEF_CHESTPLATE)
                .add(EquipmentSlot.LEGS, EquipmentItemsME.MORIA_GOBLIN_CHIEF_LEGGINGS)
                .add(EquipmentSlot.FEET, EquipmentItemsME.MORIA_GOBLIN_CHIEF_BOOTS)
                .add(EquipmentSlot.MAINHAND, Gear.pool()
                    .include(HOOKED_ARMS)
                    .add(WeaponItemsME.MORIA_GOBLIN_SPEAR))
                .add(EquipmentSlot.OFFHAND, WeaponItemsME.MORIA_GOBLINS_HEAVY_SHIELD))
            .experience(NpcClass.LEADER_XP)
            .routine(NpcRoutines.DAY)
            .shunningSun());
}
