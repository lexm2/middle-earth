package net.sevenstars.middleearth.features.npcs.jobs;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.npcs.classes.NpcRoutines;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;
import net.sevenstars.middleearth.features.npcs.classes.data.StationKind;
import net.sevenstars.middleearth.features.smithing.SmithingItems;
import net.sevenstars.middleearth.item.WeaponItemsME;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class NpcJobs {
    // In registration order
    private static final Map<RegistryKey<NpcJob>, NpcJob> JOBS = new LinkedHashMap<>();

    // [HERDERS]
    public static final RegistryKey<NpcJob> SWINEHERD = define("swineherd", NpcJob.trade(NpcRoutines.TIMID_DAY));
    public static final RegistryKey<NpcJob> HERDSMAN = define("herdsman", NpcJob.trade(NpcRoutines.TIMID_DAY));
    public static final RegistryKey<NpcJob> DROVER = define("drover", NpcJob.trade(NpcRoutines.TIMID_DAY));

    // [TRADES]
    public static final RegistryKey<NpcJob> FARMER = define("farmer", tradeAt(StationKind.FIELD)
            .gear(holding(Items.IRON_HOE)));
    public static final RegistryKey<NpcJob> BAKER = define("baker", tradeAt(StationKind.OVEN));
    public static final RegistryKey<NpcJob> SMITH = define("smith", tradeAt(StationKind.FORGE, StationKind.GRINDSTONE)
            .gear(holding(SmithingItems.SMITHING_HAMMER)));
    public static final RegistryKey<NpcJob> COOK = define("cook", tradeAt(StationKind.HEARTH, StationKind.OVEN));
    public static final RegistryKey<NpcJob> POTTER = define("potter", tradeAt(StationKind.HEARTH));
    // Doesn't fell trees or work a log pile. Logs it cuts go on the wood pile
    public static final RegistryKey<NpcJob> WOODCUTTER = define("woodcutter", tradeAt(StationKind.WOOD_PILE)
            .gear(holding(Items.IRON_AXE)));
    public static final RegistryKey<NpcJob> FISHER = define("fisher", NpcJob.trade(NpcRoutines.TIMID_DAY)
            .gear(holding(Items.FISHING_ROD)));
    // Doesn't run from a fight
    public static final RegistryKey<NpcJob> HUNTER = define("hunter", NpcJob.trade(NpcRoutines.DAY)
            .gear(Gear.builder()
                .add(EquipmentSlot.MAINHAND, Gear.pool().add(Items.BOW).add(Items.CROSSBOW))
                .add(EquipmentSlot.OFFHAND, WeaponItemsME.IRON_DAGGER)
                .none(EquipmentSlot.HEAD)
                .none(EquipmentSlot.CHEST)
                .none(EquipmentSlot.LEGS)
                .none(EquipmentSlot.FEET)));
    public static final RegistryKey<NpcJob> MINER = define("miner", NpcJob.trade(NpcRoutines.TIMID_DAY)
            .gear(holding(Items.IRON_PICKAXE)));
    // Orcs and goblins in a place with no trade for them. They work shifts, like the guard
    public static final RegistryKey<NpcJob> LABOURER = define("labourer", NpcJob.trade(NpcRoutines.SHIFTS, StationKind.FORGE, StationKind.HEARTH, StationKind.WOOD_PILE)
            .gear(holding(Items.STONE_PICKAXE)));
    // Only gives the name. Its party does the travelling
    public static final RegistryKey<NpcJob> TRAVELLER = define("traveller", NpcJob.trade());
    public static final RegistryKey<NpcJob> BEEKEEPER = define("beekeeper", tradeAt(StationKind.HIVE));
    public static final RegistryKey<NpcJob> INNKEEPER = define("innkeeper", tradeAt(StationKind.HEARTH, StationKind.OVEN));
    public static final RegistryKey<NpcJob> STABLES_MASTER = define("stables_master", NpcJob.trade(NpcRoutines.TIMID_DAY));

    // [WARRIORS]
    public static final RegistryKey<NpcJob> LORD = define("lord", NpcJob.duty());
    public static final RegistryKey<NpcJob> GATE_GUARD = define("gate_guard", NpcJob.duty(NpcRoutines.SHIFTS));
    public static final RegistryKey<NpcJob> PATROL = define("patrol", NpcJob.duty(NpcRoutines.SHIFTS));
    // Nowhere to go but the bed, and nothing in its hands
    public static final RegistryKey<NpcJob> PRISONER = define("prisoner", NpcJob.duty(RoutineData.builder(Period.DAY).confined().build())
            .gear(Gear.builder().none(EquipmentSlot.MAINHAND).none(EquipmentSlot.OFFHAND)));

    public static void bootstrap(Registerable<NpcJob> context) {
        JOBS.forEach(context::register);
    }

    public static NpcJob get(RegistryKey<NpcJob> key) {
        return JOBS.get(key);
    }

    public static Set<RegistryKey<NpcJob>> all() {
        return Collections.unmodifiableSet(JOBS.keySet());
    }

    private static RegistryKey<NpcJob> define(String name, NpcJob job) {
        RegistryKey<NpcJob> key = RegistryKey.of(DynamicRegistriesME.NPC_JOB, MiddleEarth.id(name));
        if(JOBS.put(key, job) != null)
            throw new IllegalStateException("NPC job " + key.getValue() + " is defined twice");
        return key;
    }

    private static NpcJob tradeAt(StationKind... stations) {
        return NpcJob.trade(NpcRoutines.TIMID_DAY, stations);
    }

    private static Gear.Builder holding(Item tool) {
        return Gear.builder().add(EquipmentSlot.MAINHAND, tool);
    }
}
