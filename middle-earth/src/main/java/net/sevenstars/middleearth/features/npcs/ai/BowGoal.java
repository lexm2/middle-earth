package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.item.items.weapons.ranged.CustomLongbowWeaponItem;

import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

// Vanilla's BowAttackGoal for an npc with any bow, aiming with a lead: the stock goal takes only a hostile mob holding the vanilla bow
// TODO swap to a melee weapon when the enemy closes in
public class BowGoal extends Goal {
    private static final double SPEED = 1.0;
    // In blocks
    private static final float RANGE = 16;
    private static final float SQUARED_RANGE = RANGE * RANGE;
    private static final int BOW_DRAW_TICKS = 20;
    private static final int LONGBOW_DRAW_TICKS = 30;
    private static final float BOW_POWER = 1.5f;
    private static final float LONGBOW_POWER = 2.5f;
    // Blocks a tick at power 1
    private static final float ARROW_SPEED = 1.6f;
    // Ticks between shots, as a skeleton's
    private static final int INTERVAL = 40;
    private static final int INTERVAL_HARD = 20;
    // Blocks past a friend's side that still count as in the line: vanilla's 0.3 for any arrow hit, then 0.5 for the spread
    private static final double PADDING = 0.8;
    // Ticks between looks along the line while a friend is in it
    private static final int HOLD_INTERVAL = 5;

    private final NpcEntity npc;
    private int cooldown = -1;
    private int targetSeeingTicker;
    private boolean movingToLeft;
    private boolean backward;
    private int combatTicks = -1;
    // A friend was in the line at the last look; held counts down to the next
    private boolean blocked;
    private int held;

    public BowGoal(NpcEntity npc) {
        this.npc = npc;
        setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    private boolean holdsBow() {
        return npc.getMainHandStack().getItem() instanceof BowItem;
    }

    @Override
    public boolean canStart() {
        return npc.getTarget() != null && holdsBow() && npc.isFighter();
    }

    @Override
    public boolean shouldContinue() {
        return (canStart() || !npc.getNavigation().isIdle()) && holdsBow();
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
        blocked = false;
        held = 0;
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
            npc.getNavigation().startMovingTo(target, SPEED);
            combatTicks = -1;
        }
        if(combatTicks >= 20) {
            // Held for a friend, it keeps circling one way to find a clear line
            if(!blocked && npc.getRandom().nextFloat() < 0.3)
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
            // The strafe is steered by the mount's heading, not the rider's
            if(npc.getControllingVehicle() instanceof MobEntity mount)
                mount.lookAtEntity(target, 30, 30);
            npc.lookAtEntity(target, 30, 30);
        } else
            npc.getLookControl().lookAt(target, 30, 30);
        if(npc.isUsingItem()) {
            boolean longbow = npc.getMainHandStack().getItem() instanceof CustomLongbowWeaponItem;
            if(!canSee && targetSeeingTicker < -60) {
                npc.clearActiveItem();
                blocked = false;
                held = 0;
            }
            else if(canSee && npc.getItemUseTime() >= (longbow ? LONGBOW_DRAW_TICKS : BOW_DRAW_TICKS) && --held <= 0) {
                Vec3d from = npc.getEyePos();
                Vec3d ahead = target.getBoundingBox().getCenter().subtract(from);
                LivingEntity friend = friendInTheWay(from, ahead, target);
                if(friend != null) {
                    // Left of a heading (x, z) is (z, -x)
                    boolean friendOnLeft = (friend.getX() - from.x) * ahead.z - (friend.getZ() - from.z) * ahead.x > 0;
                    movingToLeft = !friendOnLeft;
                    blocked = true;
                    held = HOLD_INTERVAL;
                } else {
                    blocked = false;
                    npc.clearActiveItem();
                    shoot(target, longbow ? LONGBOW_POWER : BOW_POWER);
                }
            }
        } else if(--cooldown <= 0 && targetSeeingTicker >= -60)
            npc.setCurrentHand(Hand.MAIN_HAND);
    }

    // Near the straight line to the target's middle, the arc not followed. Its own mount or rider is never in the way
    private @Nullable LivingEntity friendInTheWay(Vec3d from, Vec3d ahead, LivingEntity target) {
        Box line = new Box(from, from.add(ahead)).expand(PADDING);
        for(LivingEntity other : getServerWorld(npc).getEntitiesByClass(LivingEntity.class, line, other -> other != npc && other != target
                && other.isAlive() && !other.isSpectator() && !npc.isConnectedThroughVehicle(other))) {
            if(inTheLine(other, from, ahead) && npc.isTeammate(other))
                return other;
        }
        return null;
    }

    // The point of the line nearest its middle, inside its padded box. Its whole box is not cast against: one beside the target would take in the line's end
    private static boolean inTheLine(LivingEntity other, Vec3d from, Vec3d ahead) {
        double along = other.getBoundingBox().getCenter().subtract(from).dotProduct(ahead) / ahead.lengthSquared();
        return along > 0 && along < 1 && other.getBoundingBox().expand(PADDING).contains(from.add(ahead.multiply(along)));
    }

    // A skeleton's spread on easy and normal, none on hard
    private void shoot(LivingEntity target, float power) {
        ServerWorld world = getServerWorld(npc);
        boolean hard = world.getDifficulty() == Difficulty.HARD;
        ItemStack arrow = new ItemStack(Items.ARROW);
        PersistentProjectileEntity projectile = ProjectileUtil.createArrowProjectile(npc, arrow, 1, npc.getMainHandStack());
        float speed = ARROW_SPEED * power;
        Vec3d aim = ArrowAim.solve(projectile.getEntityPos(), target, speed, projectile.getFinalGravity());
        ProjectileEntity.spawnWithVelocity(projectile, world, arrow, aim.x, aim.y, aim.z, speed, hard ? 0 : 14 - world.getDifficulty().getId() * 4);
        npc.playSound(SoundEvents.ENTITY_ARROW_SHOOT, 1, 1 / (npc.getRandom().nextFloat() * 0.4f + 0.8f));
        cooldown = hard ? INTERVAL_HARD : INTERVAL;
    }
}
