package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.NpcSchedule;
import net.sevenstars.middleearth.features.npcs.Refuge;

import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.Optional;
import java.util.function.ToDoubleFunction;

// Away from the enemy, then back to the refuge. Vanilla's flee goal flees the nearest of a class, not a given enemy
public class FleeGoal extends Goal {
    private static final double SPEED = 1.0;
    // Blocks from the enemy: within NEAR it hops away, beyond CLEAR it is clear
    private static final double NEAR = 16;
    private static final double CLEAR = 24;
    // Blocks one hop may reach across and up or down, as vanilla's flee goal
    private static final int HOP = 16;
    private static final int HOP_Y = 7;
    // Blocks a hop's path must gain: vanilla hands back a path to the nearest point it can reach
    private static final double GAIN = 3;
    private static final int TRIES = 5;
    // Hops in a row with nowhere found that count as cornered: one miss is not
    private static final int MISSES = 3;
    // Ticks between tries while it stands with nowhere picked
    private static final int RETRY_INTERVAL = 5;

    private final NpcEntity npc;
    private int ticks;
    private int lastHop;
    private int misses;

    public FleeGoal(NpcEntity npc) {
        this.npc = npc;
        setControls(EnumSet.of(Control.MOVE));
    }

    @Override
    public boolean canStart() {
        LivingEntity enemy = npc.getTarget();
        return fleeing(enemy) && footed() && (near(enemy) || !home());
    }

    @Override
    public boolean shouldContinue() {
        LivingEntity enemy = npc.getTarget();
        return fleeing(enemy) && (npc.squaredDistanceTo(enemy) < CLEAR * CLEAR || !home());
    }

    @Override
    public void start() {
        ticks = 0;
        misses = 0;
        // Drops the home point, which vanilla's picker keeps to
        NpcSchedule.setHome(npc);
        hop();
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    // A hop is walked to its end before the next, as vanilla's flee goal does
    @Override
    public void tick() {
        if(++ticks - lastHop >= RETRY_INTERVAL && npc.getNavigation().isIdle() && footed())
            hop();
    }

    @Override
    public void stop() {
        npc.getNavigation().stop();
    }

    private boolean fleeing(@Nullable LivingEntity enemy) {
        return enemy != null && enemy.isAlive() && npc.stance() == NpcEntity.Stance.FLEE;
    }

    private boolean near(LivingEntity enemy) {
        return npc.squaredDistanceTo(enemy) < NEAR * NEAR;
    }

    // With no refuge, anywhere clear will do
    private boolean home() {
        return npc.refuge().map(refuge -> refuge.holds(npc)).orElse(true);
    }

    // In the air it has no path to judge: knocked back by a blow, or on a hop
    private boolean footed() {
        return npc.isOnGround() || npc.isTouchingWater() || npc.isClimbing();
    }

    private void hop() {
        lastHop = ticks;
        LivingEntity enemy = npc.getTarget();
        Optional<Refuge> refuge = npc.refuge();
        boolean goesBack = refuge.isPresent() && !near(enemy) && !refuge.get().holds(npc);
        Path path = goesBack ? back(enemy, refuge.get()) : away(enemy, refuge);
        if(path != null) {
            misses = 0;
            npc.getNavigation().startMovingAlong(path, SPEED);
        } else if(near(enemy) && ++misses >= MISSES)
            npc.corner();
    }

    private @Nullable Path away(LivingEntity enemy, Optional<Refuge> refuge) {
        Path path = pathTo(pos -> onItsSide(pos, enemy) && refuge.map(r -> r.keeps(npc, pos)).orElse(true) ? pos.getSquaredDistance(enemy.getEntityPos()) : Double.NEGATIVE_INFINITY);
        return path != null && distance(path, enemy.getEntityPos()) >= npc.distanceTo(enemy) + GAIN ? path : null;
    }

    // Nearest the middle, clear of the enemy
    private @Nullable Path back(LivingEntity enemy, Refuge refuge) {
        Path path = pathTo(pos -> onItsSide(pos, enemy) && refuge.keeps(npc, pos) && pos.getSquaredDistance(enemy.getEntityPos()) >= NEAR * NEAR
                ? -pos.getSquaredDistance(refuge.centre()) : Double.NEGATIVE_INFINITY);
        return path != null && distance(path, refuge.centre()) + GAIN <= Math.sqrt(npc.squaredDistanceTo(refuge.centre())) && distance(path, enemy.getEntityPos()) >= NEAR ? path : null;
    }

    // So the way there does not pass the enemy
    private boolean onItsSide(BlockPos pos, LivingEntity enemy) {
        return pos.getSquaredDistance(npc.getEntityPos()) < pos.getSquaredDistance(enemy.getEntityPos());
    }

    // Vanilla's picker never keeps a spot scored minus infinity, and misses often
    private @Nullable Path pathTo(ToDoubleFunction<BlockPos> score) {
        Vec3d spot = null;
        for(int i = 0; i < TRIES && spot == null; i++)
            spot = FuzzyTargeting.find(npc, HOP, HOP_Y, score);
        Path path = spot == null ? null : npc.getNavigation().findPathTo(BlockPos.ofFloored(spot), 0);
        return path == null || path.getEnd() == null ? null : path;
    }

    private static double distance(Path path, Vec3d to) {
        return Math.sqrt(path.getEnd().getBlockPos().getSquaredDistance(to));
    }
}
