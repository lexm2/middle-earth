package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import java.util.EnumSet;

class StampFireGoal extends Goal {
    private static final double REACH = 2.5;
    private static final double CLOSE = 1.5;
    private static final int STAMP_TICKS = 20;
    private static final int GIVE_UP_TICKS = 200;
    private static final int SEARCH_TICKS = 40;

    private final WatchStoneEntity stone;
    private BlockPos fire;
    private int nextSearch;
    private int ticks;
    private int lastStamp;
    private int landsIn;

    StampFireGoal(WatchStoneEntity stone) {
        this.stone = stone;
        setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        if(stone.age >= nextSearch)
            findFire();
        return fire != null;
    }

    private void findFire() {
        fire = stone.getWatch().findFire(stone.getEntityPos());
        nextSearch = stone.age + SEARCH_TICKS;
    }

    @Override
    public boolean shouldContinue() {
        return fire != null;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        ticks = 0;
        landsIn = 0;
    }

    @Override
    public void stop() {
        stone.getNavigation().stop();
        fire = null;
    }

    @Override
    public void tick() {
        if(landsIn > 0) {
            if(--landsIn == 0)
                putOut();
            return;
        }
        if(stone.age >= nextSearch)
            findFire();
        if(fire == null)
            return;
        Vec3d center = fire.toCenterPos();
        stone.getLookControl().lookAt(center);
        double distance = Math.sqrt(stone.squaredDistanceTo(center));
        // Fire on a wall or a roof can't be stepped on
        boolean asCloseAsItGets = ticks > 1 && stone.getNavigation().isIdle();
        if(distance > REACH || distance > CLOSE && !asCloseAsItGets) {
            if(++ticks % 10 == 1)
                stone.getNavigation().startMovingTo(center.x, fire.getY(), center.z, 1, 1);
            if(ticks > GIVE_UP_TICKS) {
                stone.getWatch().ignore(fire);
                findFire();
                ticks = 0;
            }
            return;
        }
        ticks = 0;
        if(stone.age - lastStamp < STAMP_TICKS)
            return;
        lastStamp = stone.age;
        stone.getNavigation().stop();
        landsIn = WatchStoneEntity.STAMP_LANDS;
        stone.startStamp();
    }

    private void putOut() {
        ServerWorld world = (ServerWorld)stone.getEntityWorld();
        if(world.getBlockState(fire).isIn(BlockTags.FIRE)) {
            world.removeBlock(fire, false);
            world.playSound(null, fire, SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS, 0.7f, 1);
        }
        findFire();
    }
}
