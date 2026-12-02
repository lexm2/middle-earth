package net.sevenstars.middleearth.features.npcs;

import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.structure.StructureStart;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.gen.structure.Structure;
import net.sevenstars.middleearth.MiddleEarth;

import java.util.Optional;

// A ring round the site, or anywhere under cover at an underground one
public record Refuge(Vec3d centre, double radius, boolean underground) {
    private static final TagKey<Structure> UNDERGROUND = TagKey.of(RegistryKeys.STRUCTURE, MiddleEarth.id("underground"));
    // In blocks, past the structure's box
    private static final int PADDING = 6;
    private static final int MINIMUM_RADIUS = 10;
    private static final int MAXIMUM_RADIUS = 40;

    // Empty when the start chunk is not loaded or the structure is gone
    public static Optional<Refuge> of(ServerWorld world, NpcHousehold.Site site) {
        Optional<RegistryEntry.Reference<Structure>> structure = world.getRegistryManager().getOrThrow(RegistryKeys.STRUCTURE).getOptional(site.structure());
        Chunk chunk = world.getChunk(site.start().x, site.start().z, ChunkStatus.STRUCTURE_STARTS, false);
        if(structure.isEmpty() || chunk == null)
            return Optional.empty();
        StructureStart start = chunk.getStructureStart(structure.get().value());
        if(start == null || !start.hasChildren())
            return Optional.empty();
        return Optional.of(around(start.getBoundingBox(), structure.get().isIn(UNDERGROUND)));
    }

    private static Refuge around(BlockBox box, boolean underground) {
        int radius = MathHelper.clamp(Math.max(box.getBlockCountX(), box.getBlockCountZ()) / 2 + PADDING, MINIMUM_RADIUS, MAXIMUM_RADIUS);
        return new Refuge(Vec3d.ofBottomCenter(box.getCenter()), radius, underground);
    }

    public boolean holds(NpcEntity npc) {
        if(underground)
            return covered(npc.getEntityWorld(), npc.getBlockPos());
        double x = npc.getX() - centre.x, z = npc.getZ() - centre.z;
        return x * x + z * z <= radius * radius;
    }

    // Underground a hop may not leave cover; a ring may be left, and come back to
    public boolean keeps(NpcEntity npc, BlockPos spot) {
        return !underground || !holds(npc) || covered(npc.getEntityWorld(), spot);
    }

    private static boolean covered(World world, BlockPos pos) {
        return !world.isSkyVisible(pos);
    }
}
