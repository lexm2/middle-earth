package net.sevenstars.middleearth.features.npcs.jobs;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.npcs.classes.NpcRoutines;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Activity;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData.Period;
import net.sevenstars.middleearth.features.npcs.classes.data.StationKind;
import net.sevenstars.middleearth.features.npcs.settlement.MarkerKind;
import net.sevenstars.middleearth.features.smithing.SmithingItems;
import net.sevenstars.middleearth.item.WeaponItemsME;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class NpcJobs {
    // In registration order
    private static final Map<RegistryKey<NpcJob>, NpcJob> JOBS = new LinkedHashMap<>();

    private static final RoutineData HERDING = RoutineData.builder(Period.DAY).timid().build();

    // [HERDERS]
    public static final RegistryKey<NpcJob> SWINEHERD = define("swineherd", NpcJob.trade(HERDING));
    public static final RegistryKey<NpcJob> HERDSMAN = define("herdsman", NpcJob.trade(HERDING));
    public static final RegistryKey<NpcJob> DROVER = define("drover", NpcJob.trade(HERDING));

    // [TRADES]
    public static final RegistryKey<NpcJob> FARMER = define("farmer", NpcJob.trade(mostly(Activity.FARM).working(StationKind.FIELD).build())
            .gear(holding(Items.IRON_HOE)));
    public static final RegistryKey<NpcJob> BAKER = define("baker", tradeAt(StationKind.OVEN));
    public static final RegistryKey<NpcJob> SMITH = define("smith", tradeAt(StationKind.FORGE, StationKind.GRINDSTONE)
            .gear(holding(SmithingItems.SMITHING_HAMMER)));
    public static final RegistryKey<NpcJob> COOK = define("cook", tradeAt(StationKind.HEARTH, StationKind.OVEN));
    public static final RegistryKey<NpcJob> POTTER = define("potter", tradeAt(StationKind.HEARTH));
    // Doesn't fell trees or work a log pile. Logs it cuts go on the wood pile
    public static final RegistryKey<NpcJob> WOODCUTTER = define("woodcutter", NpcJob.trade(mostly(Activity.CHOP).working(StationKind.WOOD_PILE).build())
            .gear(holding(Items.IRON_AXE)));
    public static final RegistryKey<NpcJob> FISHER = define("fisher", NpcJob.trade(mostly(Activity.FISH).build())
            .gear(holding(Items.FISHING_ROD)));
    // Doesn't run from a fight
    public static final RegistryKey<NpcJob> HUNTER = define("hunter", NpcJob.trade(RoutineData.builder(Period.DAY).add(Activity.HUNT, 4).add(Activity.TABLE, 1).add(Activity.VISIT, 1).build())
            .gear(Gear.builder()
                .add(EquipmentSlot.MAINHAND, Gear.pool().add(Items.BOW).add(Items.CROSSBOW))
                .add(EquipmentSlot.OFFHAND, WeaponItemsME.IRON_DAGGER)
                .none(EquipmentSlot.HEAD)
                .none(EquipmentSlot.CHEST)
                .none(EquipmentSlot.LEGS)
                .none(EquipmentSlot.FEET)));
    public static final RegistryKey<NpcJob> MINER = define("miner", NpcJob.trade(mostly(Activity.MINE).build())
            .gear(holding(Items.IRON_PICKAXE)));
    // Orcs and goblins in a place with no trade for them. They work shifts, like the guard
    public static final RegistryKey<NpcJob> LABOURER = define("labourer", NpcJob.trade(NpcRoutines.WORKER)
            .gear(holding(Items.STONE_PICKAXE)));
    // Only gives the name. Its party does the travelling
    public static final RegistryKey<NpcJob> TRAVELLER = define("traveller", NpcJob.trade());
    public static final RegistryKey<NpcJob> BEEKEEPER = define("beekeeper", tradeAt(StationKind.HIVE));
    public static final RegistryKey<NpcJob> INNKEEPER = define("innkeeper", tradeAt(StationKind.HEARTH, StationKind.OVEN));
    public static final RegistryKey<NpcJob> STABLES_MASTER = define("stables_master", tradeAt().atMarkers(MarkerKind.SPAWN_ANIMAL));

    // [WARRIORS]
    public static final RegistryKey<NpcJob> LORD = define("lord", NpcJob.duty());
    public static final RegistryKey<NpcJob> GATE_GUARD = define("gate_guard", NpcJob.duty(NpcRoutines.GUARD).atMarkers(MarkerKind.GUARD_POST, MarkerKind.ENTRANCE));
    public static final RegistryKey<NpcJob> PATROL = define("patrol", NpcJob.duty(NpcRoutines.WATCH));
    // Nowhere to go but the bed. A thief in a cell is still a thief
    public static final RegistryKey<NpcJob> PRISONER = define("prisoner", NpcJob.duty(RoutineData.builder(Period.DAY).build()));

    public static void bootstrap(Registerable<NpcJob> context) {
        JOBS.forEach(context::register);
    }

    public static Set<RegistryKey<NpcJob>> all() {
        return Collections.unmodifiableSet(JOBS.keySet());
    }

    public static Optional<NpcJob> get(RegistryWrapper.WrapperLookup registries, RegistryKey<NpcJob> key) {
        return registries.getOptional(DynamicRegistriesME.NPC_JOB).flatMap(jobs -> jobs.getOptional(key)).map(RegistryEntry::value);
    }

    private static RegistryKey<NpcJob> define(String name, NpcJob job) {
        RegistryKey<NpcJob> key = RegistryKey.of(DynamicRegistriesME.NPC_JOB, MiddleEarth.id(name));
        if(JOBS.put(key, job) != null)
            throw new IllegalStateException("NPC job " + key.getValue() + " is defined twice");
        return key;
    }

    private static NpcJob tradeAt(StationKind... stations) {
        return NpcJob.trade(mostly(Activity.WORK).working(stations).build());
    }

    // A timid day with a meal and a visit
    private static RoutineData.Builder mostly(Activity activity) {
        return RoutineData.builder(Period.DAY).timid().add(activity, 4).add(Activity.TABLE, 1).add(Activity.VISIT, 1);
    }

    private static Gear.Builder holding(Item tool) {
        return Gear.builder().add(EquipmentSlot.MAINHAND, tool);
    }
}
