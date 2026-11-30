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
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.item.items.weapons.ranged.CustomLongbowWeaponItem;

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

    private final NpcEntity npc;
    private int cooldown = -1;
    private int targetSeeingTicker;
    private boolean movingToLeft;
    private boolean backward;
    private int combatTicks = -1;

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
            if(npc.getRandom().nextFloat() < 0.3)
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
            if(!canSee && targetSeeingTicker < -60)
                npc.clearActiveItem();
            else if(canSee && npc.getItemUseTime() >= (longbow ? LONGBOW_DRAW_TICKS : BOW_DRAW_TICKS)) {
                npc.clearActiveItem();
                shoot(target, longbow ? LONGBOW_POWER : BOW_POWER);
            }
        } else if(--cooldown <= 0 && targetSeeingTicker >= -60)
            npc.setCurrentHand(Hand.MAIN_HAND);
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
