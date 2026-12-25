package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.block.BlockState;
import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

// Perches on a tree top or a branch: for a minute or two by day, and all night
class RoostGoal extends MoveToTargetPosGoal {
    private static final int NIGHT_INTERVAL = toGoalTicks(40);
    private static final int RANGE = 20, MAX_CLIMB = 24, MAX_TREE = 32, MIN_HEIGHT = 3, TRIES = 24;

    RoostGoal(RavenEntity raven) {
        super(raven, 1.0, RANGE);
        this.cooldown = this.getInterval(raven);
    }

    static boolean isTree(BlockState state) {
        return state.isIn(BlockTags.LEAVES) || state.isIn(BlockTags.LOGS);
    }

    @Override
    protected int getInterval(PathAwareEntity raven) {
        return toGoalTicks(800 + raven.getRandom().nextInt(800));
    }

    @Override
    public boolean canStart() {
        if (this.mob.getEntityWorld().isNight()) this.cooldown = Math.min(this.cooldown, NIGHT_INTERVAL);
        return super.canStart();
    }

    @Override
    public boolean shouldContinue() {
        return super.shouldContinue()
                || this.hasReached() && this.mob.getEntityWorld().isNight() && this.isTargetPos(this.mob.getEntityWorld(), this.targetPos);
    }

    // vanilla's paths may end a block short, which leaves the raven hovering beside its perch
    @Override
    protected void startMovingToTarget() {
        BlockPos perch = this.getTargetPos();
        this.mob.getNavigation().startMovingTo(perch.getX() + 0.5, perch.getY(), perch.getZ() + 0.5, 0, this.speed);
    }

    @Override
    public boolean shouldResetPath() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.hasReached() && this.mob.getNavigation().isIdle() && this.tryingTime % 10 == 0) this.startMovingToTarget();
    }

    @Override
    protected boolean isTargetPos(WorldView world, BlockPos pos) {
        return isTree(world.getBlockState(pos)) && isFree(world, pos.up()) && isFree(world, pos.up(2));
    }

    private static boolean isFree(WorldView world, BlockPos pos) {
        return world.getBlockState(pos).getCollisionShape(world, pos).isEmpty();
    }

    // vanilla searches every block in range, this looks at a few columns and favours high perches
    @Override
    protected boolean findTargetPos() {
        World world = this.mob.getEntityWorld();
        Random random = this.mob.getRandom();
        double best = 0.0;
        for (int i = 0; i < TRIES; i++) {
            BlockPos column = this.mob.getBlockPos().add(random.nextBetween(-RANGE, RANGE), 0, random.nextBetween(-RANGE, RANGE));
            if (!world.isPosLoaded(column)) continue;
            BlockPos top = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING, column).down();
            if (Math.abs(top.getY() - column.getY()) > MAX_CLIMB) continue;
            BlockPos ground = top;
            while (top.getY() - ground.getY() < MAX_TREE && (world.isAir(ground) || isTree(world.getBlockState(ground)))) ground = ground.down();
            for (BlockPos pos = top; pos.getY() - ground.getY() >= MIN_HEIGHT; pos = pos.down()) {
                double score = pos.getY() - ground.getY() + random.nextDouble() * 8.0;
                if (score > best && this.isTargetPos(world, pos)) {
                    best = score;
                    this.targetPos = pos;
                }
            }
        }
        return best > 0.0;
    }
}
