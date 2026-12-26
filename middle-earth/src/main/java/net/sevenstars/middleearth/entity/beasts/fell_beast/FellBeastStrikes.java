package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.entity.beasts.AbstractBeastEntity;
import net.sevenstars.middleearth.entity.npcs.NpcEntity;
import net.sevenstars.middleearth.resources.datas.common.DispositionType;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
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
    // blocks it can bite up and down from the air
    private static final double AIR_REACH = 3.0;
    private static final float BITE_ANGLE = 70.0F;
    // how much further out than its path in the markers a wing hits; the arc is drawn just as far
    static final float SWEEP_REACH = 1.25F;

    private final FellBeastEntity beast;
    private FellBeastAttack attack = FellBeastAttack.BITE;
    // since the blow began; it is over once this is the attack's last
    private int elapsed = this.attack.last;
    // left of a rider's bite in the air
    private int snapTicks;
    private int nextBite, swoopTicks;
    private final Set<LivingEntity> swept = new HashSet<>();

    FellBeastStrikes(FellBeastEntity beast) {
        this.beast = beast;
    }

    void start(FellBeastAttack attack) {
        this.attack = attack;
        this.elapsed = 0;
        this.swept.clear();
        this.announce(attack);
    }

    private void announce(FellBeastAttack attack) {
        this.beast.getEntityWorld().sendEntityStatus(this.beast, attack.status());
        this.beast.playSound(SoundEvents.ENTITY_RAVAGER_ATTACK, 2.0F, 0.6F);
    }

    void cancel() {
        this.elapsed = this.attack.last;
        this.snapTicks = 0;
    }

    boolean isStriking() {
        return this.elapsed < this.attack.last;
    }

    // not in mobTick, which stands still under a player
    void tick(ServerWorld world) {
        if (!this.beast.isAlive()) return;
        if (this.beast.getControllingPassenger() instanceof PlayerEntity rider) {
            this.swoop(world, rider);
            this.tickOrderedBite(world, rider);
        } else if (this.isStriking()) {
            this.elapsed++;
            if (this.attack.sweeps()) {
                if (this.elapsed >= this.attack.strike) this.sweep(world, this.elapsed - this.attack.strike);
            } else if (this.elapsed == this.attack.strike) {
                LivingEntity target = this.beast.getTarget();
                if (target != null && this.beast.isInAttackRange(target)) this.beast.tryAttack(world, target);
            }
        }
    }

    // hits everybody it is fighting whom the wing passes in this tick
    private void sweep(ServerWorld world, int tick) {
        if (tick == 0) this.beast.playSound(SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 2.0F, 0.5F);
        float from = sweepAngle(Math.max(tick - 1, 0)), to = sweepAngle(tick);
        for (LivingEntity foe : this.beast.fight.foesWithin(world, FellBeastMarkers.SWEEP[tick].horizontalLength() * SWEEP_REACH)) {
            // struck by thorns it may have given in
            if (this.beast.isImmobile()) return;
            float angle = this.beast.sideOf(foe) * this.attack.side;
            if (angle <= from && angle >= to && this.beast.canSee(foe) && this.swept.add(foe)) this.beast.tryAttack(world, foe);
        }
    }

    // degrees off its nose, positive on the side it sweeps with
    private static float sweepAngle(int tick) {
        return -FellBeastMarkers.SWEEP[tick].getYawAndPitch().y;
    }

    private Box biteBox() {
        return this.beast.getAttackBox(0.0).expand(0.0, this.beast.isFlying() ? AIR_REACH : 1.5, 0.0);
    }

    boolean canSnatch(LivingEntity target) {
        return this.biteBox().intersects(target.getBoundingBox());
    }

    // at once, as it is past by the next tick; a wild one has all its weight behind it
    void snatch(ServerWorld world, LivingEntity target) {
        this.announce(FellBeastAttack.FLY_BITE);
        EntityAttributeInstance damage = this.beast.getAttributeInstance(EntityAttributes.ATTACK_DAMAGE);
        if (!this.beast.isTame()) damage.updateModifier(SWOOP);
        this.beast.tryAttack(world, target);
        damage.removeModifier(SWOOP);
    }

    private void tickOrderedBite(ServerWorld world, PlayerEntity rider) {
        boolean ready = this.snapTicks > 0;
        if (ready) {
            this.snapTicks--;
        } else if (this.isStriking()) {
            this.elapsed++;
            ready = this.elapsed == this.attack.strike;
        }
        if (!ready) return;
        LivingEntity prey = this.findPrey(world, rider, entity -> true);
        if (prey == null) return;
        this.snapTicks = 0;
        this.beast.tryAttack(world, prey);
    }

    void bite() {
        if (this.beast.age < this.nextBite) return;
        this.nextBite = this.beast.age + BITE_COOLDOWN;
        if (this.beast.isFlying()) {
            this.snapTicks = SNAP_TIME;
            this.announce(FellBeastAttack.FLY_BITE);
        } else {
            this.start(FellBeastAttack.BITE);
        }
    }

    // bites whatever a dive brings it close to
    private void swoop(ServerWorld world, PlayerEntity rider) {
        this.swoopTicks = -this.beast.getLastMove().y > this.beast.getLastMove().length() * SWOOP_SLOPE ? AFTER_DIVE_TIME : this.swoopTicks - 1;
        if (!this.beast.isFlying() || this.swoopTicks <= 0 || this.beast.age < this.nextBite) return;
        LivingEntity prey = this.findPrey(world, rider, entity -> !isAlly(entity, rider));
        if (prey == null) return;
        this.nextBite = this.beast.age + BITE_COOLDOWN;
        this.announce(FellBeastAttack.FLY_BITE);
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
        return world.getEntitiesByClass(LivingEntity.class, this.biteBox(), prey ->
                        prey != this.beast && wanted.test(prey) && prey.canTakeDamage() && !this.beast.isConnectedThroughVehicle(prey)
                                && !(prey instanceof PlayerEntity player && !rider.shouldDamagePlayer(player))
                                && this.beast.angleTo(prey) < BITE_ANGLE)
                .stream().min(Comparator.comparingDouble(this.beast::squaredDistanceTo)).orElse(null);
    }
}
