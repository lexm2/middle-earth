package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.sevenstars.middleearth.MiddleEarth;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

// Server side: the wild beast as a boss. An evil player baits it with meat, beats it, and feeds it while it lies there
class FellBeastFight {
    private static final double BAR_RANGE = 100.0, LEASH = 110.0, BLAST_RANGE = 8.0, STENCH_RANGE = 6.0;
    private static final float WEARY_SHARE = 0.25F, ARROWS_TO_LAND = 50.0F, HURT_TO_FLY = 40.0F, BLAST_SHARE = 0.25F;
    private static final int MEAT = 8, YIELD_TIME = 1200;
    private static final int LEASH_TIME = 200, CALM_TIME = 600, UNREACHABLE_TIME = 200, DOWN_TIME = 200, LEAP_TIME = 30, BLAST_TIME = 200;
    // blocks of open air it needs to come down through
    private static final double OPEN_ABOVE = 10.0;

    private final FellBeastEntity beast;
    private final ServerBossBar bar;
    private final Set<UUID> attackers = new HashSet<>();
    // by id, as a player who dies or logs back in is a new entity
    private UUID baiter;
    private Difficulty difficulty;
    private boolean sheltered;
    private float arrowDamage, groundDamage;
    private Vec3d footing;
    private int leashTicks, calmTicks, unreachableTicks, wedgedTicks, yieldTicks, fed, downUntil;
    private int nextBlast = BLAST_TIME / 2;

    FellBeastFight(FellBeastEntity beast) {
        this.beast = beast;
        this.bar = new ServerBossBar(beast.getType().getName(), BossBar.Color.RED, BossBar.Style.PROGRESS);
    }

    boolean hunts(ServerPlayerEntity player) {
        return this.isBaiter(player) || !FellBeastEntity.isEvilPlayer(player);
    }

    boolean isBaiter(Entity entity) {
        return entity != null && entity.getUuid().equals(this.baiter);
    }

    boolean isBusy() {
        return this.baiter != null || this.beast.getTarget() != null;
    }

    boolean isWeary() {
        return !this.beast.isTame() && this.beast.getHealth() < this.beast.getMaxHealth() * WEARY_SHARE;
    }

    boolean mustLand() {
        return !this.keepsAway() && (this.isWeary() || this.arrowDamage >= ARROWS_TO_LAND);
    }

    boolean isHeldDown() {
        return !this.keepsAway() && (this.isWeary() || this.beast.age < this.downUntil);
    }

    // from somebody it can't get at, or can't even see, until they come out
    boolean keepsAway() {
        return this.beast.getTarget() == null ? !this.attackers.isEmpty() : this.sheltered;
    }

    // had enough of a fight on the ground
    boolean wantsAir() {
        return this.groundDamage >= HURT_TO_FLY || this.isWedged();
    }

    void onLanded() {
        if (this.arrowDamage >= ARROWS_TO_LAND) this.downUntil = this.beast.age + DOWN_TIME;
        this.arrowDamage = this.groundDamage = 0.0F;
    }

    void tick(ServerWorld world) {
        // it may have been removed earlier this tick, and the bar would come back
        if (this.beast.isTame() || this.beast.isRemoved()) return;
        this.tickBar();
        if (!this.beast.isAlive()) return;
        if (this.beast.hasYielded()) {
            if (--this.yieldTicks <= 0) this.recover();
            return;
        }
        this.suitDifficulty(world.getDifficulty());
        this.watchBaiter(world);
        this.watchFight();
        if (this.beast.age % 20 == 0) this.stink(world);
        this.blastWhenClose();
    }

    // not in the attack goal, which stops while the target is sheltered, and on a slope that comes and goes
    private void blastWhenClose() {
        LivingEntity target = this.beast.getTarget();
        if (--this.nextBlast > 0 || target == null || this.beast.isFlying() || this.beast.strikes.isStriking() || !this.beast.isInRange(target, BLAST_RANGE)) return;
        this.nextBlast = BLAST_TIME;
        this.beast.strikes.start(FellBeastAttack.WING_BLAST);
    }

    private void tickBar() {
        boolean yielded = this.beast.hasYielded();
        this.bar.setPercent(yielded ? (float) this.yieldTicks / YIELD_TIME : this.beast.getHealth() / this.beast.getMaxHealth());
        this.bar.setColor(yielded ? BossBar.Color.YELLOW : BossBar.Color.RED);
        if (this.beast.age % 10 != 0) return;
        this.bar.setName(this.beast.getDisplayName());
        for (ServerPlayerEntity player : List.copyOf(this.bar.getPlayers())) {
            if (!player.isInRange(this.beast, BAR_RANGE)) this.bar.removePlayer(player);
        }
        // only those who will be told when it goes out of their sight
        for (ServerPlayerEntity player : PlayerLookup.tracking(this.beast)) {
            if (player.isInRange(this.beast, BAR_RANGE)) this.bar.addPlayer(player);
        }
    }

    void hideBar() {
        this.bar.clearPlayers();
    }

    void hideBarFrom(ServerPlayerEntity player) {
        this.bar.removePlayer(player);
    }

    private void watchBaiter(ServerWorld world) {
        if (this.baiter == null) return;
        ServerPlayerEntity player = world.getServer().getPlayerManager().getPlayer(this.baiter);
        boolean away = player != null && (player.getEntityWorld() != world || !player.isInRange(this.beast, LEASH));
        this.leashTicks = away ? this.leashTicks + 1 : 0;
        if (player != null && player.isAlive() && this.leashTicks < LEASH_TIME) return;
        if (this.isBaiter(this.beast.getTarget())) this.beast.setTarget(null);
        this.baiter = null;
        if (this.beast.getTarget() == null) this.reset();
    }

    private void watchFight() {
        LivingEntity target = this.beast.getTarget();
        boolean fighting = target != null && target.isAlive();
        if (!fighting) this.sheltered = false;
        else if (this.beast.age % 10 == 0) this.sheltered = !this.canComeDownOn(target);
        this.calmTicks = fighting && !this.sheltered || this.baiter != null ? 0 : this.calmTicks + 1;
        if (this.calmTicks == CALM_TIME) this.reset();
        this.leapIfWedged(target);
        // or it could be shot from a ledge or a hole in safety
        boolean stuck = this.keepsAway() || fighting && (this.isWedged() || this.isOutOfReach(target));
        // runs down slowly, or popping out for a quick shot would stop it from healing
        this.unreachableTicks = MathHelper.clamp(this.unreachableTicks + (stuck ? 1 : -1), 0, UNREACHABLE_TIME + 60);
        if (this.unreachableTicks >= UNREACHABLE_TIME && this.beast.age % 4 == 0) this.beast.heal(this.keepsAway() ? 2.0F : 1.0F);
    }

    // it is wide enough to get caught between rocks its path goes through
    private void leapIfWedged(LivingEntity target) {
        Vec3d spot = this.beast.getEntityPos();
        boolean waiting = target == null || !this.beast.isOnGround() || this.beast.isFlying() || this.beast.strikes.isStriking() || this.beast.isInAttackRange(target);
        if (waiting || this.footing == null || spot.squaredDistanceTo(this.footing) > 1.0) {
            // a leap that lands where it began doesn't count as getting away
            if (this.beast.isOnGround() || this.beast.isFlying()) {
                this.footing = spot;
                this.wedgedTicks = 0;
            }
            return;
        }
        if (++this.wedgedTicks % LEAP_TIME == 0) this.leapAt(target);
    }

    private void leapAt(LivingEntity target) {
        Vec3d to = target.getEntityPos().subtract(this.beast.getEntityPos()).getHorizontal().normalize().multiply(0.6);
        this.beast.setVelocity(to.x, 0.8, to.z);
    }

    // whether it can come down beside the target and get at it, so not when that hides in a hole or under a roof
    private boolean canComeDownOn(LivingEntity target) {
        World world = this.beast.getEntityWorld();
        for (double y = 0.0; y < target.getHeight(); y += 0.75) {
            for (double x = -3.0; x <= 3.0; x += 1.5) {
                for (double z = -3.0; z <= 3.0; z += 1.5) {
                    Vec3d spot = target.getEntityPos().add(x, y + 0.01, z);
                    Box body = this.beast.getDimensions(this.beast.getPose()).getBoxAt(spot);
                    if (!world.isSpaceEmpty(this.beast, body.stretch(0.0, OPEN_ABOVE, 0.0))) continue;
                    HitResult hit = world.raycast(new RaycastContext(spot.add(0.0, this.beast.getStandingEyeHeight(), 0.0), target.getEyePos(),
                            RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this.beast));
                    if (hit.getType() == HitResult.Type.MISS) return true;
                }
            }
        }
        return false;
    }

    boolean isWedged() {
        return this.wedgedTicks >= LEAP_TIME;
    }

    private boolean isOutOfReach(LivingEntity target) {
        if (this.beast.isFlying() || !this.isHeldDown() || this.beast.isInAttackRange(target)) return false;
        Path path = this.beast.getNavigation().getCurrentPath();
        return path == null || !path.reachesTarget();
    }

    // easy is meant for one player in good armour, the rest for more of them
    private void suitDifficulty(Difficulty difficulty) {
        if (difficulty == this.difficulty) return;
        this.difficulty = difficulty;
        // the game halves a mob's damage to players on easy and adds half on hard, so these come to 16, 20 and 24
        switch (difficulty) {
            case HARD -> this.beast.setStrength(500.0, 16.0);
            case NORMAL -> this.beast.setStrength(400.0, 20.0);
            default -> this.beast.setStrength(300.0, 30.0);
        }
    }

    private void reset() {
        this.baiter = null;
        this.attackers.clear();
        this.arrowDamage = this.groundDamage = 0.0F;
        this.leashTicks = this.calmTicks = this.unreachableTicks = this.wedgedTicks = this.downUntil = 0;
        this.beast.setAttacker(null);
        this.beast.setHealth(this.beast.getMaxHealth());
    }

    private boolean isFoe(LivingEntity entity) {
        if (!this.beast.canTarget(entity)) return false;
        if (entity == this.beast.getTarget()) return true;
        return entity instanceof ServerPlayerEntity player ? this.hunts(player) || this.attackers.contains(player.getUuid())
                : entity instanceof MobEntity mob && mob.getTarget() == this.beast;
    }

    private List<LivingEntity> foesWithin(ServerWorld world, double range) {
        return world.getEntitiesByClass(LivingEntity.class, this.beast.getBoundingBox().expand(range),
                entity -> this.beast.isInRange(entity, range) && this.isFoe(entity));
    }

    private void stink(ServerWorld world) {
        for (LivingEntity foe : this.foesWithin(world, STENCH_RANGE)) {
            foe.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 60), this.beast);
        }
    }

    void blast(ServerWorld world) {
        this.beast.playSound(SoundEvents.ENTITY_BREEZE_WIND_BURST.value(), 3.0F, 0.6F);
        world.spawnParticles(ParticleTypes.GUST, this.beast.getX(), this.beast.getBodyY(0.5), this.beast.getZ(), 6, 2.5, 0.5, 2.5, 0.0);
        float damage = (float) this.beast.getAttributeBaseValue(EntityAttributes.ATTACK_DAMAGE) * BLAST_SHARE;
        for (LivingEntity foe : this.foesWithin(world, BLAST_RANGE)) {
            // only a blow that counts in full sends its push to a player
            foe.timeUntilRegen = 0;
            if (!foe.damage(world, world.getDamageSources().mobAttack(this.beast), damage)) continue;
            foe.takeKnockback(2.0, this.beast.getX() - foe.getX(), this.beast.getZ() - foe.getZ());
            foe.addVelocity(0.0, 0.3, 0.0);
        }
    }

    void onHurt(DamageSource source, float lost) {
        if (source.getAttacker() instanceof PlayerEntity player) {
            this.attackers.add(player.getUuid());
            this.calmTicks = 0;
        }
        if (!this.beast.isFlying()) this.groundDamage += lost;
        else if (source.isIn(DamageTypeTags.IS_PROJECTILE)) this.arrowDamage += lost;
        // instead of dying
        if (this.beast.isDead() && this.isBaiter(source.getAttacker()) && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) this.giveIn();
    }

    private void giveIn() {
        this.beast.setHealth(1.0F);
        this.beast.extinguish();
        this.beast.collapse();
        this.yieldTicks = YIELD_TIME;
        this.fed = 0;
        if (this.beast.getEntityWorld().getPlayerByUuid(this.baiter) instanceof ServerPlayerEntity player) tell(player, "yields", MEAT);
    }

    private void recover() {
        this.reset();
        this.beast.fly();
    }

    // whether it takes the meat
    boolean offerMeat(ServerPlayerEntity player) {
        if (this.beast.hasYielded()) {
            if (!this.isBaiter(player)) return false;
            if (++this.fed < MEAT) tell(player, "fed", this.fed, MEAT);
            else this.beast.tame();
            return true;
        }
        if (this.isBusy()) return false;
        this.reset();
        this.baiter = player.getUuid();
        this.beast.setTarget(player);
        tell(player, "baited");
        return true;
    }

    static void tell(ServerPlayerEntity player, String key, Object... args) {
        player.sendMessage(Text.translatable("alert.%s.fell_beast.%s".formatted(MiddleEarth.MOD_ID, key), args), true);
    }
}
