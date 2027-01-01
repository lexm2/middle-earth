package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.block.BlockState;
import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

// Perches on a tree top or a branch: for a minute or two by day, and all night
class RoostGoal extends MoveToTargetPosGoal {
    private static final int NIGHT_INTERVAL = toGoalTicks(20);
    private static final int RANGE = 20, MAX_HEIGHT_DIFFERENCE = 24, MAX_TREE = 32, MIN_HEIGHT = 3, TRIES = 24;
    private static final int GIVE_UP_TICKS = 400;
    private static final int EXIT_RANGE = 8, CLEARANCE = 2, STEER_RANGE = 4;
    private static final int MAX_FAILED = 4;
    private final List<BlockPos> failed = new ArrayList<>();
    private final Deque<BlockPos> legs = new ArrayDeque<>();
    private boolean unreachable, wasNight;

    RoostGoal(RavenEntity raven) {
        super(raven, 1.0, RANGE);
        this.cooldown = this.getInterval(raven);
    }

    static boolean isTree(BlockState state) {
        return state.isIn(BlockTags.LEAVES) || state.isIn(BlockTags.LOGS);
    }

    @Override
    protected int getInterval(PathAwareEntity raven) {
        return raven.getEntityWorld().isNight() ? NIGHT_INTERVAL : longInterval(raven);
    }

    private static int longInterval(PathAwareEntity raven) {
        return toGoalTicks(800 + raven.getRandom().nextInt(800));
    }

    @Override
    public boolean canStart() {
        // the long daytime wait would run on after dusk
        boolean night = this.mob.getEntityWorld().isNight();
        if (night && !this.wasNight) this.cooldown = Math.min(this.cooldown, NIGHT_INTERVAL);
        this.wasNight = night;
        return !this.mob.isLeashed() && super.canStart() && this.planLegs();
    }

    @Override
    public void start() {
        this.unreachable = false;
        super.start();
    }

    // one search gets lost under a crown or behind a wall, so it flies out from under cover, up, across and down
    private boolean planLegs() {
        this.legs.clear();
        World world = this.mob.getEntityWorld();
        // its feet are inside the block on a dirt path or in water
        BlockPos from = BlockPos.ofFloored(this.mob.getX(), this.mob.getY() + 0.5, this.mob.getZ());
        while (!world.getFluidState(from).isEmpty()) from = from.up();
        if (isCovered(world, from)) {
            from = BlockPos.findClosest(from, EXIT_RANGE, 0, pos -> !isCovered(world, pos) && isFree(world, pos)).orElse(null);
            if (from == null) {
                this.skipPerch();
                return false;
            }
            this.legs.add(from);
        }
        int cruise = CLEARANCE + Math.max(from.getY(), world.getTopY(Heightmap.Type.MOTION_BLOCKING, this.targetPos.getX(), this.targetPos.getZ()));
        this.legs.add(from.withY(cruise));
        this.legs.add(this.targetPos.withY(cruise));
        this.legs.add(this.targetPos.up());
        return true;
    }

    private static boolean isCovered(World world, BlockPos pos) {
        return world.getTopY(Heightmap.Type.MOTION_BLOCKING, pos.getX(), pos.getZ()) > pos.getY();
    }

    @Override
    protected void startMovingToTarget() {
        Path path = this.mob.getNavigation().findPathTo(this.legs.getFirst(), 0);
        this.unreachable = path == null || !path.reachesTarget();
        if (!this.unreachable) this.mob.getNavigation().startMovingAlong(path, this.speed);
    }

    @Override
    protected BlockPos getTargetPos() {
        return this.legs.getFirst();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.hasReached()) {
            if (this.legs.size() == 1) return;
            this.legs.removeFirst();
            this.startMovingToTarget();
        } else if (this.mob.getNavigation().isIdle()) {
            BlockPos end = this.legs.getFirst();
            // a path can end just short of its target
            if (end.isWithinDistance(this.mob.getEntityPos(), STEER_RANGE)) {
                this.mob.getMoveControl().moveTo(end.getX() + 0.5, end.getY(), end.getZ() + 0.5, this.speed);
            } else if (this.tryingTime % 10 == 0) this.startMovingToTarget();
        }
    }

    // hasReached is about the current leg, and still true from the last one right after a leg ends
    private boolean isPerched() {
        return this.legs.size() == 1 && this.legs.getFirst().isWithinDistance(this.mob.getEntityPos(), this.getDesiredDistanceToTarget());
    }

    // tries another one soon, and rests after a few of them
    private void skipPerch() {
        this.failed.add(this.targetPos);
        this.cooldown = NIGHT_INTERVAL;
        if (this.failed.size() == MAX_FAILED) {
            this.failed.clear();
            this.cooldown = longInterval(this.mob);
        }
    }

    @Override
    public void stop() {
        super.stop();
        this.mob.getNavigation().stop();
        if (this.isPerched()) this.failed.clear();
        else if (this.unreachable || this.tryingTime >= GIVE_UP_TICKS) this.skipPerch();
    }

    @Override
    public boolean shouldContinue() {
        if (this.mob.isLeashed()) return false;
        return !this.unreachable && super.shouldContinue() && this.tryingTime < GIVE_UP_TICKS
                || this.isPerched() && this.mob.getEntityWorld().isNight() && this.isTargetPos(this.mob.getEntityWorld(), this.targetPos);
    }

    @Override
    public boolean shouldResetPath() {
        return false;
    }

    @Override
    protected boolean isTargetPos(WorldView world, BlockPos pos) {
        return isTree(world.getBlockState(pos)) && isFree(world, pos.up()) && isFree(world, pos.up(2));
    }

    private static boolean isFree(WorldView world, BlockPos pos) {
        return world.getBlockState(pos).getCollisionShape(world, pos).isEmpty();
    }

    private static BlockPos groundUnder(World world, BlockPos top) {
        BlockPos ground = top;
        while (top.getY() - ground.getY() < MAX_TREE && (world.isAir(ground) || isTree(world.getBlockState(ground)))) ground = ground.down();
        return ground;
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
            if (Math.abs(top.getY() - column.getY()) > MAX_HEIGHT_DIFFERENCE) continue;
            BlockPos ground = groundUnder(world, top);
            for (BlockPos pos = top; pos.getY() - ground.getY() >= MIN_HEIGHT; pos = pos.down()) {
                double score = pos.getY() - ground.getY() + random.nextDouble() * 8.0;
                if (score > best && this.isTargetPos(world, pos) && !this.failed.contains(pos)) {
                    best = score;
                    this.targetPos = pos;
                }
            }
        }
        return best > 0.0;
    }
}
