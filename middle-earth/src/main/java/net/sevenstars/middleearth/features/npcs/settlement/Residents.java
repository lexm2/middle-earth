package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerBlockEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.BedBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.structure.StructureStart;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.entity.EntitiesME;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.NpcHousehold;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.jobs.NpcJob;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

// Who lives in each tagged bed: the resident's id, or the game time the next one is due
public class Residents {
    private static final Logger LOG = LoggerFactory.getLogger("Residents");
    // First guess
    public static final int HOME_RADIUS = 32;

    // On the bed's head half, vanilla and mod beds alike. Here so that register() creates it before any chunk or template is read:
    // an attachment of an unknown type is dropped from the block entity for good
    public static final AttachmentType<BedTag> BED_TAG = AttachmentRegistry.createPersistent(MiddleEarth.id("bed_tag"), BedTag.CODEC);

    private record Row(BlockPos bed, Either<UUID, Long> entry) {
        static final Codec<Row> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockPos.CODEC.fieldOf("bed").forGetter(Row::bed),
                Codec.either(Uuids.INT_STREAM_CODEC, Codec.LONG).fieldOf("entry").forGetter(Row::entry)
        ).apply(instance, Row::new));
    }

    public static final Codec<Map<BlockPos, Either<UUID, Long>>> CODEC = Row.CODEC.listOf().xmap(
            rows -> rows.stream().collect(Collectors.toUnmodifiableMap(Row::bed, Row::entry)),
            map -> map.entrySet().stream().map(row -> new Row(row.getKey(), row.getValue())).toList());
    // Replaced on every change, in-place edits are not saved
    private static final AttachmentType<Map<BlockPos, Either<UUID, Long>>> RECORD = AttachmentRegistry.createPersistent(MiddleEarth.id("residents"), CODEC);

    // Not saved. A zero makes the first tick after a world load find the real earliest
    private static class Pending {
        final Set<BlockPos> queued = new LinkedHashSet<>();
        long earliest;
    }

    private static final AttachmentType<Pending> PENDING = AttachmentRegistry.create(MiddleEarth.id("residents_pending"), builder -> builder.initializer(Pending::new));

    public static void register() {
        ServerBlockEntityEvents.BLOCK_ENTITY_LOAD.register(Residents::load);
        ServerTickEvents.END_WORLD_TICK.register(Residents::tick);
    }

    public static Map<BlockPos, Either<UUID, Long>> record(ServerWorld world) {
        return world.getAttachedOrElse(RECORD, Map.of());
    }

    // The chunk is still being set up and a placed template has not given the bed its tag yet, so a bed is only queued
    public static void load(BlockEntity blockEntity, ServerWorld world) {
        if(blockEntity.getCachedState().getBlock() instanceof BedBlock)
            world.getAttachedOrCreate(PENDING).queued.add(blockEntity.getPos());
    }

    // Read by the test that an overdue bed in an unloaded chunk does not keep the tick walking
    public static long earliest(ServerWorld world) {
        return world.getAttachedOrCreate(PENDING).earliest;
    }

    public static void set(ServerWorld world, BlockPos bed, Either<UUID, Long> entry) {
        Map<BlockPos, Either<UUID, Long>> next = new HashMap<>(record(world));
        next.put(bed, entry);
        world.setAttached(RECORD, Map.copyOf(next));
        Pending pending = world.getAttachedOrCreate(PENDING);
        entry.ifRight(due -> pending.earliest = Math.min(pending.earliest, due));
    }

    // The resident's death starts the wait for the next one
    public static void died(ServerWorld world, NpcEntity npc, BlockPos bed) {
        Either<UUID, Long> entry = record(world).get(bed);
        if(entry != null && entry.left().filter(npc.getUuid()::equals).isPresent())
            set(world, bed, Either.right(world.getTime() + npc.household().respawnDelay()));
    }

    private static void tick(ServerWorld world) {
        Pending pending = world.getAttachedOrCreate(PENDING);
        long now = world.getTime();
        if(now >= pending.earliest) {
            pending.earliest = Long.MAX_VALUE;
            // A due bed that is not loaded waits for its load event
            record(world).forEach((bed, entry) -> entry.ifRight(due -> {
                if(due > now)
                    pending.earliest = Math.min(pending.earliest, due);
                else if(world.isPosLoaded(bed))
                    pending.queued.add(bed);
            }));
        }
        for(BlockPos bed : List.copyOf(pending.queued)) {
            if(!world.isPosLoaded(bed))
                continue;
            pending.queued.remove(bed);
            Either<UUID, Long> entry = record(world).get(bed);
            BlockEntity blockEntity = world.getBlockEntity(bed);
            BedTag tag = blockEntity == null ? null : blockEntity.getAttached(BED_TAG);
            if(tag != null && (entry == null || entry.right().filter(due -> due <= now).isPresent()))
                settle(world, bed, tag);
            else if(tag == null && entry != null)
                forget(world, bed);
        }
    }

    // The bed is gone or no longer tagged
    private static void forget(ServerWorld world, BlockPos bed) {
        Map<BlockPos, Either<UUID, Long>> next = new HashMap<>(record(world));
        next.remove(bed);
        world.setAttached(RECORD, Map.copyOf(next));
    }

    private static void settle(ServerWorld world, BlockPos bed, BedTag tag) {
        DynamicRegistryManager registries = world.getRegistryManager();
        Place place = registries.getOrThrow(DynamicRegistriesME.PLACE).get(tag.place());
        Nest<RegistryKey<NpcClass>> nest = place == null ? null : place.nests().get(tag.word());
        Optional<RegistryEntry.Reference<NpcClass>> npcClass = nest == null ? Optional.empty()
                : registries.getOrThrow(DynamicRegistriesME.NPC_CLASS).getOptional(tag.npcClass().orElseGet(() -> nest.entries().get(world.random)));
        Optional<RegistryEntry.Reference<NpcJob>> job = tag.job().flatMap(registries.getOrThrow(DynamicRegistriesME.NPC_JOB)::getOptional);
        if(npcClass.isEmpty() || job.isEmpty() && tag.job().isPresent()) {
            LOG.warn("Bed {} names something the data does not have: {}", bed.toShortString(), tag);
            return;
        }
        // Beside the bed, as a waking sleeper: half the shipped beds have no headroom above them
        Direction facing = world.getBlockState(bed).get(BedBlock.FACING);
        Optional<BlockPos> floor = standBeside(world, bed, facing);
        BlockPos stand = floor.orElseGet(() -> BedBlock.findWakeUpPosition(EntitiesME.NPC, world, bed, facing, 0).map(BlockPos::ofFloored).orElse(bed.up()));
        NpcEntity npc = NpcEntity.spawn(world, npcClass.get(), stand);
        if(npc == null)
            return;
        job.ifPresent(npc::takeJob);
        // A discard counts as a death
        npc.setPersistent();
        npc.setPositionTarget(bed, HOME_RADIUS);
        // Asked of vanilla once, never per tick
        StructureStart start = world.getStructureAccessor().getStructureContaining(bed, entry -> true);
        Optional<NpcHousehold.Site> site = !start.hasChildren() ? Optional.empty()
                : registries.getOrThrow(RegistryKeys.STRUCTURE).getKey(start.getStructure()).map(key -> new NpcHousehold.Site(key, start.getPos()));
        npc.setHousehold(new NpcHousehold(Optional.of(bed), floor, tag.store().map(offset -> BedTag.resolve(bed, facing, offset)),
                tag.links().stream().map(offset -> BedTag.resolve(bed, facing, offset)).toList(), site, nest.respawnDelay()));
        LOG.debug("Resident {} at bed {}, site {}", npcClass.get().registryKey().getValue(), bed.toShortString(), site);
        set(world, bed, Either.left(npc.getUuid()));
    }

    // Vanilla takes the top of a crate or a coffer beside the bed for a floor to wake on: the first free cell round either half with a full block under it
    private static Optional<BlockPos> standBeside(ServerWorld world, BlockPos bed, Direction facing) {
        for(BlockPos half : new BlockPos[]{bed, bed.offset(facing.getOpposite())}) {
            for(Direction side : Direction.Type.HORIZONTAL) {
                BlockPos pos = half.offset(side);
                if(world.getBlockState(pos).getCollisionShape(world, pos).isEmpty() && world.getBlockState(pos.up()).getCollisionShape(world, pos.up()).isEmpty()
                        && world.getBlockState(pos.down()).isSideSolidFullSquare(world, pos.down(), Direction.UP))
                    return Optional.of(pos);
            }
        }
        return Optional.empty();
    }
}
