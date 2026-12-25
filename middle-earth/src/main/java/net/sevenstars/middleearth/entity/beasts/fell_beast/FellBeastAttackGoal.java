package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.util.math.MathHelper;

// The blow lands partway into the animation, see FellBeastStrikes
public class FellBeastAttackGoal extends MeleeAttackGoal {
    private static final int COOLDOWN = 32, WEARY_COOLDOWN = 25;
    // a mob's pace goes by the square of this: nearly a sprint, and past one when weary
    private static final double CHASE = 1.75, WEARY_CHASE = 2.2;
    private final FellBeastEntity beast;
    private int cooldown;

    public FellBeastAttackGoal(FellBeastEntity beast) {
        super(beast, CHASE, true);
        this.beast = beast;
    }

    @Override
    public boolean canStart() {
        return !this.beast.fight.keepsAway() && super.canStart();
    }

    @Override
    public boolean shouldContinue() {
        return !this.beast.fight.keepsAway() && super.shouldContinue();
    }

    @Override
    public void tick() {
        super.tick();
        this.beast.getNavigation().setSpeed(this.beast.fight.isWeary() ? WEARY_CHASE : CHASE);
        if (this.cooldown > 0) this.cooldown--;
        // or it walks on until the target is inside its neck; it does follow one that backs off from a blow
        LivingEntity target = this.beast.getTarget();
        if (target != null && this.beast.isInAttackRange(target)) this.beast.getNavigation().stop();
    }

    @Override
    protected void attack(LivingEntity target) {
        if (this.cooldown > 0 || this.beast.strikes.isStriking() || !this.canAttack(target)) return;
        // desperate once it can no longer fly
        this.cooldown = this.beast.fight.isWeary() ? WEARY_COOLDOWN : COOLDOWN;
        this.beast.strikes.start(this.pickAttack(target));
    }

    // the claw on the target's side, or mostly a bite when it stands in front
    private FellBeastAttack pickAttack(LivingEntity target) {
        float side = MathHelper.subtractAngles(this.beast.bodyYaw, this.beast.yawTo(target.getX(), target.getZ()));
        if (Math.abs(side) < 20.0F && this.beast.getRandom().nextInt(3) > 0) return FellBeastAttack.BITE;
        return side > 0.0F ? FellBeastAttack.RIGHT_CLAW : FellBeastAttack.LEFT_CLAW;
    }
}
