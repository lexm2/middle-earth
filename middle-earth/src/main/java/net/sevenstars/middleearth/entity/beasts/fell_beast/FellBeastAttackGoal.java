package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.util.math.MathHelper;

// The blow lands partway into the animation, see FellBeastEntity.tickAttack
public class FellBeastAttackGoal extends MeleeAttackGoal {
    private static final int COOLDOWN = 45;
    private final FellBeastEntity beast;
    private int cooldown;

    public FellBeastAttackGoal(FellBeastEntity beast) {
        super(beast, 1.3, true);
        this.beast = beast;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.cooldown > 0) this.cooldown--;
        // or it walks on until the target is inside its neck
        LivingEntity target = this.beast.getTarget();
        if (this.beast.isStriking() || target != null && this.beast.isInAttackRange(target)) this.beast.getNavigation().stop();
    }

    @Override
    protected void attack(LivingEntity target) {
        if (this.cooldown > 0 || !this.canAttack(target)) return;
        this.cooldown = COOLDOWN;
        FellBeastAttack attack = this.pickAttack(target);
        this.beast.startAttack(attack, attack.strike);
    }

    // the claw on the target's side, or mostly a bite when it stands in front
    private FellBeastAttack pickAttack(LivingEntity target) {
        float side = MathHelper.subtractAngles(this.beast.bodyYaw, this.beast.yawTo(target.getX(), target.getZ()));
        if (Math.abs(side) < 20.0F && this.beast.getRandom().nextInt(3) > 0) return FellBeastAttack.BITE;
        return side > 0.0F ? FellBeastAttack.RIGHT_CLAW : FellBeastAttack.LEFT_CLAW;
    }
}
