package net.sevenstars.of_beasts_and_wild_things.entity.ai.brain.task;

import net.minecraft.block.Block;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.task.SingleTickTask;
import net.minecraft.entity.ai.brain.task.TaskTriggerer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import org.apache.commons.lang3.mutable.MutableLong;

public class SearchForHomeTask {
    private static final int HORIZONTAL_RADIUS = 12;
    private static final int VERTICAL_RADIUS = 7;
    private static final int SEARCH_INTERVAL = 100;

    public static SingleTickTask<LivingEntity> create(Block block) {
        // the scan reads thousands of blocks, so don't repeat it every tick until a home turns up
        MutableLong nextSearch = new MutableLong(0L);
        return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.HOME))
                .apply(context, home -> (world, entity, time) -> {
                    if (time < nextSearch.longValue() || !entity.isOnGround()) {
                        return false;
                    }
                    nextSearch.setValue(time + SEARCH_INTERVAL + entity.getRandom().nextInt(20));
                    home.remember(BlockPos.findClosest(entity.getBlockPos(), HORIZONTAL_RADIUS, VERTICAL_RADIUS, pos -> world.getBlockState(pos).isOf(block))
                            .map(pos -> new GlobalPos(world.getRegistryKey(), pos.toImmutable())));
                    return true;
                }));
    }
}
