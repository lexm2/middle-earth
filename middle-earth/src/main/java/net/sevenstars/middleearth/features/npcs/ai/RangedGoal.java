package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.item.utils.RangedWeaponTypesME;

import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

// Vanilla's bow and crossbow goals take only a hostile mob with the vanilla weapon. This takes any, and leads
// A crossbow is shot as a bow is, vanilla's own shooting would wear it down
// TODO swap to a melee weapon when the enemy closes in
public class RangedGoal extends Goal {
    // In blocks
    private static final float RANGE = 16;
    private static final float SQUARED_RANGE = RANGE * RANGE;
    // Ticks between shots, as a skeleton's
    private static final int INTERVAL = 40;
    private static final int INTERVAL_HARD = 20;
    // Blocks of margin for a friend in the line: vanilla's 0.3 hit, then 0.5 spread
    private static final double PADDING = 0.8;
    // Ticks between looks along the line while a friend is in it
    private static final int HOLD_INTERVAL = 5;
    // Ticks between searches while closing in, plus a wait after one that falls short
    private static final int REPATH = 25;
    private static final int REPATH_SPREAD = 10;
    private static final int UNREACHED = 20;
    // Blocks a search may cover: follow range 32 and room to go round
    private static final int LENGTH = 48;

    private final NpcEntity npc;
    private int cooldown = -1;
    private int targetSeeingTicker;
    private boolean movingToLeft;
    private boolean backward;
    private int combatTicks = -1;
    // Ticks to the next look along the line, above zero while a friend is in it
    private int held;
    // Ticks to the next search for a way closer
    private int repath;

    public RangedGoal(NpcEntity npc) {
        this.npc = npc;
        setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    private boolean fightsAtRange() {
        return npc.holdsRanged() && npc.stance() == NpcEntity.Stance.FIGHT;
    }

    @Override
    public boolean canStart() {
        return npc.getTarget() != null && fightsAtRange();
    }

    @Override
    public boolean shouldContinue() {
        return (npc.getTarget() != null || !npc.getNavigation().isIdle()) && fightsAtRange();
    }

    @Override
    public void start() {
        npc.setAttacking(true);
    }

    @Override
    public void stop() {
        npc.setAttacking(false);
        targetSeeingTicker = 0;
        cooldown = -1;
        held = 0;
        repath = 0;
        combatTicks = -1;
        backward = false;
        movingToLeft = false;
        npc.clearActiveItem();
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        LivingEntity target = npc.getTarget();
        if(target == null)
            return;
        double squaredDistance = npc.squaredDistanceTo(target.getX(), target.getY(), target.getZ());
        boolean canSee = npc.getVisibilityCache().canSee(target);
        if(canSee != targetSeeingTicker > 0)
            targetSeeingTicker = 0;
        if(canSee)
            targetSeeingTicker++;
        else
            targetSeeingTicker--;
        if(squaredDistance <= SQUARED_RANGE && targetSeeingTicker >= 20) {
            npc.getNavigation().stop();
            combatTicks++;
        } else {
            if(--repath <= 0)
                closeIn(target);
            combatTicks = -1;
        }
        if(combatTicks >= 20) {
            // Held for a friend, keeps circling one way
            if(held <= 0 && npc.getRandom().nextFloat() < 0.3)
                movingToLeft = !movingToLeft;
            if(npc.getRandom().nextFloat() < 0.3)
                backward = !backward;
            combatTicks = 0;
        }
        if(combatTicks > -1) {
            if(squaredDistance > SQUARED_RANGE * 0.75f)
                backward = false;
            else if(squaredDistance < SQUARED_RANGE * 0.25f)
                backward = true;
            npc.getMoveControl().strafeTo(backward ? -0.5f : 0.5f, movingToLeft ? 0.5f : -0.5f);
            // The strafe follows the mount's heading
            if(npc.getControllingVehicle() instanceof MobEntity mount)
                mount.lookAtEntity(target, 30, 30);
            npc.lookAtEntity(target, 30, 30);
        } else
            npc.getLookControl().lookAt(target, 30, 30);
        if(npc.isUsingItem()) {
            RangedWeaponTypesME type = RangedWeaponTypesME.of(npc.getMainHandStack());
            if(!canSee && targetSeeingTicker < -60) {
                npc.clearActiveItem();
                held = 0;
            }
            else if(canSee && npc.getItemUseTime() >= type.drawTicks && --held <= 0) {
                Vec3d from = npc.getEyePos();
                Vec3d ahead = target.getBoundingBox().getCenter().subtract(from);
                LivingEntity friend = friendInTheWay(from, ahead, target);
                if(friend != null) {
                    // Left of a heading (x, z) is (z, -x)
                    boolean friendOnLeft = (friend.getX() - from.x) * ahead.z - (friend.getZ() - from.z) * ahead.x > 0;
                    movingToLeft = !friendOnLeft;
                    held = HOLD_INTERVAL;
                } else {
                    npc.clearActiveItem();
                    shoot(target, type.arrowSpeed);
                }
            }
        } else if(--cooldown <= 0 && targetSeeingTicker >= -60)
            npc.setCurrentHand(Hand.MAIN_HAND);
    }

    // A failed search, as when knocked into the air, keeps the old path
    private void closeIn(LivingEntity target) {
        EntityNavigation navigation = npc.getNavigation();
        Path path = navigation.findPathTo(target.getBlockPos(), 1, LENGTH);
        if(path == null) {
            repath = 1;
            return;
        }
        navigation.startMovingAlong(path, NpcEntity.RUN_SPEED);
        repath = REPATH + npc.getRandom().nextInt(REPATH_SPREAD) + (path.reachesTarget() ? 0 : UNREACHED);
    }

    // Arc ignored. Own mount and rider never count
    private @Nullable LivingEntity friendInTheWay(Vec3d from, Vec3d ahead, LivingEntity target) {
        Box line = new Box(from, from.add(ahead)).expand(PADDING);
        for(LivingEntity other : getServerWorld(npc).getEntitiesByClass(LivingEntity.class, line, other -> other != npc && other != target
                && other.isAlive() && !other.isSpectator() && !npc.isConnectedThroughVehicle(other))) {
            if(inTheLine(other, from, ahead) && npc.isTeammate(other))
                return other;
        }
        return null;
    }

    // Not a box cast: one beside the target would take in the line's end
    private static boolean inTheLine(LivingEntity other, Vec3d from, Vec3d ahead) {
        double along = other.getBoundingBox().getCenter().subtract(from).dotProduct(ahead) / ahead.lengthSquared();
        return along > 0 && along < 1 && other.getBoundingBox().expand(PADDING).contains(from.add(ahead.multiply(along)));
    }

    // Skeleton spread
    private void shoot(LivingEntity target, float speed) {
        ServerWorld world = getServerWorld(npc);
        boolean hard = world.getDifficulty() == Difficulty.HARD;
        ItemStack arrow = new ItemStack(Items.ARROW);
        PersistentProjectileEntity projectile = ProjectileUtil.createArrowProjectile(npc, arrow, 1, npc.getMainHandStack());
        Vec3d aim = ArrowAim.solve(projectile.getEntityPos(), target, speed, projectile.getFinalGravity());
        ProjectileEntity.spawnWithVelocity(projectile, world, arrow, aim.x, aim.y, aim.z, speed, hard ? 0 : 14 - world.getDifficulty().getId() * 4);
        ItemStack weapon = npc.getMainHandStack();
        // Spends the loaded bolt
        if(CrossbowItem.isCharged(weapon)) {
            weapon.set(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.DEFAULT);
            npc.playSound(SoundEvents.ITEM_CROSSBOW_SHOOT, 1, 1 / (npc.getRandom().nextFloat() * 0.5f + 1.8f) + 0.53f);
        } else
            npc.playSound(SoundEvents.ENTITY_ARROW_SHOOT, 1, 1 / (npc.getRandom().nextFloat() * 0.4f + 0.8f));
        cooldown = hard ? INTERVAL_HARD : INTERVAL;
    }
}
