package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.entity.beasts.AbstractBeastEntity;
import net.sevenstars.middleearth.entity.npcs.NpcEntity;
import net.sevenstars.middleearth.resources.datas.common.DispositionType;

import java.util.Comparator;
import java.util.function.Predicate;

// Server side: its blows, which land partway into the animation, and the bites it makes for a rider
class FellBeastStrikes {
    private static final EntityAttributeModifier SWOOP = new EntityAttributeModifier(MiddleEarth.id("fell_beast_swoop"), 0.5, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE);
    // a rider's bite in the air stays ready this long, as one tick is too hard to time
    private static final int SNAP_TIME = 10, BITE_COOLDOWN = 30;
    // it may still bite this long after the rider pulls out of a dive
    private static final int AFTER_DIVE_TIME = 40;
    // sinking for each block it moves
    private static final double SWOOP_SLOPE = 0.2;
    private static final float BITE_ANGLE = 70.0F;

    private final FellBeastEntity beast;
    private FellBeastAttack attack = FellBeastAttack.BITE;
    private int attackTicks, nextBite, swoopTicks;

    FellBeastStrikes(FellBeastEntity beast) {
        this.beast = beast;
    }

    void start(FellBeastAttack attack) {
        this.start(attack, attack.strike);
    }

    // ticks until the blow lands, or that a rider's bite in the air stays ready
    private void start(FellBeastAttack attack, int ticks) {
        this.attack = attack;
        this.attackTicks = ticks;
        this.beast.getEntityWorld().sendEntityStatus(this.beast, attack.status());
        this.beast.playSound(SoundEvents.ENTITY_RAVAGER_ATTACK, 2.0F, 0.6F);
    }

    void cancel() {
        this.attackTicks = 0;
    }

    boolean isStriking() {
        return this.attackTicks > 0;
    }

    // not in mobTick, which stands still under a player
    void tick(ServerWorld world) {
        if (!this.beast.isAlive()) return;
        if (this.beast.getControllingPassenger() instanceof PlayerEntity rider) {
            this.swoop(world, rider);
            this.tickOrderedBite(world, rider);
        } else if (this.attackTicks > 0 && --this.attackTicks == 0) {
            LivingEntity target = this.beast.getTarget();
            if (target != null && this.beast.isInAttackRange(target)) this.strike(world, target);
        }
    }

    // at once, as it is past by the next tick
    void snatch(LivingEntity target) {
        this.start(FellBeastAttack.FLY_BITE, 0);
        this.strike((ServerWorld) this.beast.getEntityWorld(), target);
    }

    // a wild one in the air has all its weight behind the blow
    private void strike(ServerWorld world, LivingEntity target) {
        EntityAttributeInstance damage = this.beast.getAttributeInstance(EntityAttributes.ATTACK_DAMAGE);
        if (this.beast.isFlying() && !this.beast.isTame()) damage.updateModifier(SWOOP);
        this.beast.tryAttack(world, target);
        damage.removeModifier(SWOOP);
    }

    private void tickOrderedBite(ServerWorld world, PlayerEntity rider) {
        if (this.attackTicks == 0) return;
        boolean ready = --this.attackTicks == 0 || this.attack == FellBeastAttack.FLY_BITE;
        if (!ready) return;
        LivingEntity prey = this.findPrey(world, rider, entity -> true);
        if (prey == null) return;
        this.attackTicks = 0;
        this.beast.tryAttack(world, prey);
    }

    void bite() {
        if (this.beast.age < this.nextBite) return;
        if (this.beast.isFlying()) this.startBite(FellBeastAttack.FLY_BITE, SNAP_TIME);
        else this.startBite(FellBeastAttack.BITE, FellBeastAttack.BITE.strike);
    }

    private void startBite(FellBeastAttack attack, int ticks) {
        this.nextBite = this.beast.age + BITE_COOLDOWN;
        this.start(attack, ticks);
    }

    // bites whatever a dive brings it close to
    private void swoop(ServerWorld world, PlayerEntity rider) {
        this.swoopTicks = -this.beast.getLastMove().y > this.beast.getLastMove().length() * SWOOP_SLOPE ? AFTER_DIVE_TIME : this.swoopTicks - 1;
        if (!this.beast.isFlying() || this.swoopTicks <= 0 || this.beast.age < this.nextBite) return;
        LivingEntity prey = this.findPrey(world, rider, entity -> !isAlly(entity, rider));
        if (prey == null) return;
        this.startBite(FellBeastAttack.FLY_BITE, 0);
        this.beast.tryAttack(world, prey);
    }

    private static boolean isAlly(LivingEntity entity, PlayerEntity rider) {
        return FellBeastEntity.isEvilPlayer(entity)
                || entity instanceof NpcEntity npc && FellBeastEntity.isEvil(npc.getFaction())
                || entity instanceof AbstractBeastEntity mount && mount.getDisposition() == DispositionType.EVIL
                || entity instanceof FellBeastEntity other && other.isTame()
                || entity instanceof Tameable pet && pet.getOwner() == rider;
    }

    private LivingEntity findPrey(ServerWorld world, PlayerEntity rider, Predicate<LivingEntity> wanted) {
        return world.getEntitiesByClass(LivingEntity.class, this.beast.getAttackBox(0.0).expand(0.0, this.beast.isFlying() ? 3.0 : 1.5, 0.0), prey ->
                        prey != this.beast && wanted.test(prey) && prey.canTakeDamage() && !this.beast.isConnectedThroughVehicle(prey)
                                && !(prey instanceof PlayerEntity player && !rider.shouldDamagePlayer(player))
                                && this.beast.angleTo(prey) < BITE_ANGLE)
                .stream().min(Comparator.comparingDouble(this.beast::squaredDistanceTo)).orElse(null);
    }
}
