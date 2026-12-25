package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.GoalSelector;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.PrioritizedGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.entity.beasts.AbstractBeastEntity;
import net.sevenstars.middleearth.entity.npcs.NpcEntity;
import net.sevenstars.middleearth.resources.datas.common.DispositionType;
import net.sevenstars.middleearth.resources.datas.factions.Faction;
import net.sevenstars.middleearth.resources.persistent_datas.PlayerDataService;
import net.sevenstars.middleearth.utils.ItemTagsME;
import net.sevenstars.middleearth.utils.SpawnUtil;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class FellBeastEntity extends HostileEntity {
    private static final TrackedData<Byte> MODE = DataTracker.registerData(FellBeastEntity.class, TrackedDataHandlerRegistry.BYTE);
    private static final TrackedData<Boolean> TAME = DataTracker.registerData(FellBeastEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final byte GROUNDED = 0, FLYING = 1, FLARING = 2, BEATING = 3, YIELDED = 4;
    // the neck reaches well past the hitbox
    private static final double REACH = 2.5;
    private static final double TAME_HEALTH = 120.0, TAME_DAMAGE = 12.0, WILD_ARMOR = 10.0, TAME_ARMOR = 6.0;
    private static final EntityAttributeModifier SWOOP = new EntityAttributeModifier(MiddleEarth.id("fell_beast_swoop"), 0.3, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE);
    // about a stack of meat from nearly dead to full
    private static final float MEAL = 2.0F;
    private static final int WILD_XP = 100, TAME_XP = 5;
    // tried many times a second on the peaks, so this is about one every few nights
    private static final int SPAWN_CHANCE = 250;
    private static final double SPAWN_SPACING = 256.0;
    // it climbs by itself this long after leaving the ground
    private static final int TAKE_OFF_TIME = 20;
    // a rider's bite in the air stays ready this long, as one tick is too hard to time
    private static final int SNAP_TIME = 10, BITE_COOLDOWN = 30;
    // longer than any move of its own, even a few of the rider's that arrive at once
    private static final double TELEPORT = 8.0;
    // it may still bite this long after the rider pulls out of a dive
    private static final int AFTER_DIVE_TIME = 40;
    private static final float BITE_ANGLE = 70.0F, SAFE_IMPACT = 1.0F, FAST_IMPACT = 2.0F, IMPACT_DAMAGE = 40.0F, VIEW_TURN = 4.5F;
    // sinking for each block it moves
    private static final double SWOOP_SLOPE = 0.2;

    // only ticks on the client
    final FellBeastMotion motion = new FellBeastMotion();

    private final FellBeastMoveControl wings = new FellBeastMoveControl(this);
    FellBeastFight fight = new FellBeastFight(this);
    private FellBeastAttack attack = FellBeastAttack.BITE;
    private int attackTicks, airTicks, nextBite, swoopTicks;
    private List<FellBeastWingEntity> wingParts = List.of();
    // set while the superclass is being made, so it must not have a value here
    private FellBeastFlightGoal flightGoal;
    private Vec3d lastSpot, lastMove = Vec3d.ZERO, moveBefore = Vec3d.ZERO, moveOlder = Vec3d.ZERO;

    public FellBeastEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.moveControl = this.wings;
        this.experiencePoints = WILD_XP;
    }

    public static DefaultAttributeContainer.Builder setAttributes() {
        // health and damage as on normal, the fight suits them to the difficulty
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.MAX_HEALTH, 400.0)
                .add(EntityAttributes.ARMOR, WILD_ARMOR)
                .add(EntityAttributes.ARMOR_TOUGHNESS, 4.0)
                .add(EntityAttributes.ATTACK_DAMAGE, 20.0)
                .add(EntityAttributes.ATTACK_KNOCKBACK, 1.0)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.25)
                .add(EntityAttributes.STEP_HEIGHT, 1.5)
                .add(EntityAttributes.FOLLOW_RANGE, 100.0)
                .add(EntityAttributes.CAMERA_DISTANCE, 12.0);
    }

    @Override
    protected void initGoals() {
        this.flightGoal = new FellBeastFlightGoal(this);
        this.goalSelector.add(0, this.flightGoal);
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new FellBeastAttackGoal(this));
        this.goalSelector.add(3, new WanderAroundFarGoal(this, 0.7) {
            // a tame one waits where it was left
            @Override
            public boolean canStart() {
                return !FellBeastEntity.this.isTame() && super.canStart();
            }
        });
        this.goalSelector.add(4, new LookAtEntityGoal(this, PlayerEntity.class, 24.0F));
        this.goalSelector.add(5, new LookAroundGoal(this));
        this.targetSelector.add(0, new RevengeGoal(this));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true,
                (target, world) -> !this.isTame() && target instanceof ServerPlayerEntity player && this.fight.hunts(player)));
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(MODE, GROUNDED);
        builder.add(TAME, false);
    }

    public static boolean canSpawn(EntityType<FellBeastEntity> type, ServerWorldAccess access, SpawnReason reason, BlockPos pos, Random random) {
        if (reason != SpawnReason.NATURAL) return SpawnUtil.canSpawn(pos, access, reason);
        ServerWorld world = access.toServerWorld();
        return random.nextInt(SPAWN_CHANCE) == 0 && world.getDifficulty() != Difficulty.PEACEFUL && world.isNight()
                && world.isSkyVisible(pos) && SpawnUtil.canSpawn(pos, access, reason)
                && world.getEntitiesByType(type, beast -> !beast.isTame() && beast.getBlockPos().isWithinDistance(pos, SPAWN_SPACING)).isEmpty();
    }

    public boolean isFlying() {
        byte mode = this.dataTracker.get(MODE);
        return mode != GROUNDED && mode != YIELDED;
    }

    // beaten by the player who baited it, and waiting to be fed
    public boolean hasYielded() {
        return this.dataTracker.get(MODE) == YIELDED;
    }

    void collapse() {
        // they stand still while it lies there, and would take up again where they were
        this.stopGoals(this.goalSelector);
        this.stopGoals(this.targetSelector);
        this.wings.rest(0.0F);
        if (this.isFlying()) this.touchDown();
        this.attackTicks = 0;
        this.dataTracker.set(MODE, YIELDED);
    }

    private void stopGoals(GoalSelector goals) {
        goals.getGoals().forEach(PrioritizedGoal::stop);
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.hasYielded();
    }

    public boolean isFlaring() {
        return this.dataTracker.get(MODE) == FLARING;
    }

    void fly() {
        this.dataTracker.set(MODE, FLYING);
    }

    boolean isRiderBeating() {
        return this.dataTracker.get(MODE) == BEATING;
    }

    void setFlaring(boolean flaring) {
        this.dataTracker.set(MODE, flaring ? FLARING : FLYING);
    }

    void touchDown() {
        this.dataTracker.set(MODE, GROUNDED);
        this.setVelocity(this.getVelocity().multiply(0.3));
    }

    public boolean isTame() {
        return this.dataTracker.get(TAME);
    }

    boolean isPlunging() {
        return this.lastMove.y < -1.0;
    }

    boolean isHanging() {
        return this.lastMove.lengthSquared() < 0.01;
    }

    boolean isTakingOff() {
        return this.airTicks < TAKE_OFF_TIME;
    }

    // only the server knows factions
    static boolean servesEvil(Entity entity) {
        return entity instanceof ServerPlayerEntity player && PlayerDataService.getPlayerDisposition(player, player.getEntityWorld()) == DispositionType.EVIL;
    }

    private static boolean isEvil(Faction faction) {
        return faction != null && faction.getDisposition() == DispositionType.EVIL;
    }

    float yawTo(double x, double z) {
        return new Vec3d(x - this.getX(), 0.0, z - this.getZ()).getYawAndPitch().y;
    }

    // degrees off its nose, to either side
    float angleTo(Entity target) {
        return MathHelper.angleBetween(this.getYaw(), this.yawTo(target.getX(), target.getZ()));
    }

    Vec3d ahead(double distance) {
        return this.getEntityPos().add(this.getRotationVector(0.0F, this.getYaw()).multiply(distance));
    }

    void startAttack(FellBeastAttack attack) {
        this.startAttack(attack, attack.strike);
    }

    // ticks until the blow lands, or that a rider's bite in the air stays ready
    void startAttack(FellBeastAttack attack, int ticks) {
        this.attack = attack;
        this.attackTicks = ticks;
        this.getEntityWorld().sendEntityStatus(this, attack.status());
        this.playSound(SoundEvents.ENTITY_RAVAGER_ATTACK, 2.0F, 0.6F);
    }

    boolean isStriking() {
        return this.attackTicks > 0;
    }

    // not in mobTick, which stands still under a player
    private void tickAttack(ServerWorld world) {
        if (!this.isAlive()) return;
        if (this.getControllingPassenger() instanceof PlayerEntity rider) {
            this.swoop(world, rider);
            this.tickOrderedBite(world, rider);
        } else if (this.attackTicks > 0 && --this.attackTicks == 0) {
            if (this.attack == FellBeastAttack.WING_BLAST) {
                this.fight.blast(world);
                return;
            }
            LivingEntity target = this.getTarget();
            if (target != null && this.isInAttackRange(target)) this.strike(world, target);
        }
    }

    // a wild one in the air has all its weight behind the blow
    private void strike(ServerWorld world, LivingEntity target) {
        EntityAttributeInstance damage = this.getAttributeInstance(EntityAttributes.ATTACK_DAMAGE);
        if (this.isFlying() && !this.isTame()) damage.updateModifier(SWOOP);
        this.tryAttack(world, target);
        damage.removeModifier(SWOOP);
    }

    private void tickOrderedBite(ServerWorld world, PlayerEntity rider) {
        if (this.attackTicks == 0 || --this.attackTicks > 0 && !this.isFlying()) return;
        LivingEntity prey = this.findPrey(world, rider, entity -> true);
        if (prey == null) return;
        this.attackTicks = 0;
        this.tryAttack(world, prey);
    }

    // on the rider's order
    public void bite() {
        if (this.age < this.nextBite) return;
        if (this.isFlying()) this.startBite(FellBeastAttack.FLY_BITE, SNAP_TIME);
        else this.startBite(FellBeastAttack.BITE, FellBeastAttack.BITE.strike);
    }

    private void startBite(FellBeastAttack attack, int ticks) {
        this.nextBite = this.age + BITE_COOLDOWN;
        this.startAttack(attack, ticks);
    }

    // bites whatever a dive brings it close to
    private void swoop(ServerWorld world, PlayerEntity rider) {
        this.swoopTicks = -this.lastMove.y > this.lastMove.length() * SWOOP_SLOPE ? AFTER_DIVE_TIME : this.swoopTicks - 1;
        if (!this.isFlying() || this.swoopTicks <= 0 || this.age < this.nextBite) return;
        LivingEntity prey = this.findPrey(world, rider, entity -> !this.isAlly(entity, rider));
        if (prey == null) return;
        this.startBite(FellBeastAttack.FLY_BITE, 0);
        this.tryAttack(world, prey);
    }

    private boolean isAlly(LivingEntity entity, PlayerEntity rider) {
        return servesEvil(entity)
                || entity instanceof NpcEntity npc && isEvil(npc.getFaction())
                || entity instanceof AbstractBeastEntity mount && mount.getDisposition() == DispositionType.EVIL
                || entity instanceof FellBeastEntity beast && beast.isTame()
                || entity instanceof Tameable pet && pet.getOwner() == rider;
    }

    private LivingEntity findPrey(ServerWorld world, PlayerEntity rider, Predicate<LivingEntity> wanted) {
        return world.getEntitiesByClass(LivingEntity.class, this.getAttackBox(0.0).expand(0.0, this.isFlying() ? 3.0 : 1.5, 0.0), prey ->
                        prey != this && wanted.test(prey) && prey.canTakeDamage() && !this.isConnectedThroughVehicle(prey)
                                && !(prey instanceof PlayerEntity player && !rider.shouldDamagePlayer(player))
                                && this.angleTo(prey) < BITE_ANGLE)
                .stream().min(Comparator.comparingDouble(this::squaredDistanceTo)).orElse(null);
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        boolean feeding = stack.isIn(ItemTagsME.FELL_BEAST_FOOD) && (!this.isTame() || this.getHealth() < this.getMaxHealth());
        boolean mounting = this.isTame() && !this.hasPassengers() && !player.shouldCancelInteraction();
        if (!feeding && !mounting) return super.interactMob(player, hand);
        if (player instanceof ServerPlayerEntity serverPlayer) {
            if (!servesEvil(serverPlayer)) FellBeastFight.tell(serverPlayer, "not_evil");
            else if (feeding) this.feed(serverPlayer, stack);
            else player.startRiding(this);
        }
        return ActionResult.SUCCESS;
    }

    private void feed(ServerPlayerEntity player, ItemStack stack) {
        if (this.isTame()) {
            this.heal(MEAL);
        } else {
            if (player.isInCreativeMode()) this.tame();
            else if (!this.fight.offerMeat(player)) return;
            player.getEntityWorld().spawnParticles(this.isTame() ? ParticleTypes.HEART : ParticleTypes.SMOKE,
                    this.getX(), this.getBodyY(1.0), this.getZ(), 12, 1.5, 0.5, 1.5, 0.02);
        }
        this.playSound(SoundEvents.ENTITY_HORSE_EAT, 2.0F, 0.6F);
        stack.decrementUnlessCreative(1, player);
    }

    void tame() {
        this.setTame();
        if (this.hasYielded()) this.dataTracker.set(MODE, GROUNDED);
        this.setHealth(this.getMaxHealth());
        this.stopGoals(this.targetSelector);
        this.setTarget(null);
        this.setAttacker(null);
        // it holds no grudges, and has no bar
        this.fight.hideBar();
        this.fight = new FellBeastFight(this);
    }

    private void setTame() {
        this.dataTracker.set(TAME, true);
        this.setStrength(TAME_HEALTH, TAME_DAMAGE);
        this.getAttributeInstance(EntityAttributes.ARMOR).setBaseValue(TAME_ARMOR);
        this.getAttributeInstance(EntityAttributes.ARMOR_TOUGHNESS).setBaseValue(0.0);
        this.experiencePoints = TAME_XP;
    }

    // keeps the share of its health it has left
    void setStrength(double health, double damage) {
        float share = this.getHealth() / this.getMaxHealth();
        this.getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue(health);
        this.getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue(damage);
        this.setHealth(share * this.getMaxHealth());
    }

    @Override
    protected void applyDamage(ServerWorld world, DamageSource source, float amount) {
        float health = this.getHealth();
        super.applyDamage(world, source, amount);
        if (!this.isTame()) this.fight.onHurt(source, health - this.getHealth());
    }

    // others can still finish it off, but not fire or a stray blow from the one who beat it
    @Override
    public boolean isInvulnerableTo(ServerWorld world, DamageSource source) {
        return super.isInvulnerableTo(world, source) || this.hasYielded() && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)
                && (source.getAttacker() == null || this.fight.isBaiter(source.getAttacker()));
    }

    @Override
    public void remove(RemovalReason reason) {
        super.remove(reason);
        this.fight.hideBar();
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        return super.canTarget(target) && !(this.isTame() && servesEvil(target));
    }

    // or nobody could sleep near it
    @Override
    public boolean isAngryAt(ServerWorld world, PlayerEntity player) {
        return !this.isTame() && super.isAngryAt(world, player);
    }

    @Override
    public boolean cannotDespawn() {
        return this.isTame() || this.fight.isBusy() || super.cannotDespawn();
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return this.isTame() && this.getFirstPassenger() instanceof PlayerEntity player ? player : super.getControllingPassenger();
    }

    // vanilla kicks a rider who floats too long without this
    @Override
    public boolean isFlyingVehicle() {
        return this.isFlying();
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return super.canAddPassenger(passenger) && (!(passenger instanceof ServerPlayerEntity) || servesEvil(passenger));
    }

    @Override
    protected void addPassenger(Entity passenger) {
        super.addPassenger(passenger);
        // its goals stand still under a player
        if (passenger instanceof ServerPlayerEntity) {
            this.setTarget(null);
            this.getNavigation().stop();
            this.attackTicks = 0;
        } else if (this.getEntityWorld().isClient() && this.isFlying()) {
            this.wings.takeOver(this.lastMove);
        }
    }

    @Override
    protected void removePassenger(Entity passenger) {
        super.removePassenger(passenger);
        if (!(passenger instanceof ServerPlayerEntity) || !this.isFlying() || !this.isAlive() || this.isRemoved()) return;
        this.wings.loseRider();
        // the goal may still hold the landing it was on before the ride
        this.flightGoal.start();
    }

    // the rider's client moves it, the server decides when it takes off and lands
    @Override
    protected void tickControlled(PlayerEntity rider, Vec3d input) {
        super.tickControlled(rider, input);
        if (rider instanceof ServerPlayerEntity player) this.obey(player.getPlayerInput());
        else if (this.isLogicalSideForUpdatingMovement()) this.wings.ride(rider);
    }

    // the left and right keys turn the view, and it follows; done here as boats do, or the camera stutters
    @Override
    protected void updatePassengerPosition(Entity passenger, PositionUpdater positionUpdater) {
        super.updatePassengerPosition(passenger, positionUpdater);
        if (!this.isLogicalSideForUpdatingMovement() || !(passenger instanceof PlayerEntity rider)) return;
        rider.setYaw(rider.getYaw() - Math.signum(rider.sidewaysSpeed) * VIEW_TURN);
        rider.setHeadYaw(rider.getYaw());
    }

    private boolean isNearGround() {
        return !this.getEntityWorld().isSpaceEmpty(this, this.getBoundingBox().stretch(0.0, -5.0, 0.0));
    }

    private void obey(PlayerInput keys) {
        int ahead = (keys.forward() ? 1 : 0) - (keys.backward() ? 1 : 0);
        this.wings.readKeys(keys.jump(), ahead);
        if (!this.isFlying()) {
            if (keys.jump() && (this.isOnGround() || this.isTouchingWater())) this.fly();
            return;
        }
        boolean slow = this.lastMove.length() < FellBeastMoveControl.LANDING_SPEED;
        boolean settling = this.wings.isSettling();
        boolean landing = settling || slow && ahead == 0 && !keys.jump() && !this.isTakingOff();
        if (landing && slow && this.isOnGround()) this.touchDown();
        else if (settling || landing && this.isNearGround()) this.setFlaring(true);
        else this.dataTracker.set(MODE, this.wings.isBeating() ? BEATING : FLYING);
    }

    @Override
    protected Vec3d getControlledMovementInput(PlayerEntity rider, Vec3d input) {
        float forward = rider.forwardSpeed;
        return new Vec3d(0.0, 0.0, forward < 0.0F ? forward * 0.25F : forward);
    }

    @Override
    protected float getSaddledSpeed(PlayerEntity rider) {
        // about as fast as it walks by itself
        return (float) this.getAttributeValue(EntityAttributes.MOVEMENT_SPEED) * 0.32F;
    }

    @Override
    protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
        return this.motion.seat.multiply(scaleFactor).rotateY((180.0F - this.bodyYaw) * MathHelper.RADIANS_PER_DEGREE);
    }

    @Override
    protected Box getAttackBox(double range) {
        return super.getAttackBox(range + REACH);
    }

    @Override
    public void handleStatus(byte status) {
        FellBeastAttack attack = FellBeastAttack.fromStatus(status);
        if (attack == null) super.handleStatus(status);
        else this.motion.attack(attack, this.age);
    }

    @Override
    public void tick() {
        this.trackMove();
        // before the rider's keys, which would make a crash a landing; a wild one knows how to land
        if (this.isTame() && this.getEntityWorld() instanceof ServerWorld world) this.tickImpact(world);
        super.tick();
        this.airTicks = this.isFlying() ? this.airTicks + 1 : 0;
        if (this.getEntityWorld() instanceof ServerWorld world) {
            this.tickAttack(world);
            this.fight.tick(world);
            this.tickWings(world);
        }
        else this.motion.tick(this);
    }

    // moved from here too, as one out at the edge of the ticking chunks would hang in the air
    private void tickWings(ServerWorld world) {
        boolean airborne = this.isFlying() && this.isAlive();
        if (airborne == this.wingParts.isEmpty() || this.wingParts.stream().anyMatch(Entity::isRemoved)) {
            this.wingParts.forEach(Entity::discard);
            this.wingParts = airborne ? FellBeastWingEntity.spawnAll(this, world) : List.of();
        }
        this.wingParts.forEach(wing -> wing.follow(this));
    }

    // the rider's client moves it between ticks, so lastX and the velocity know nothing of it here
    private void trackMove() {
        Vec3d spot = this.getEntityPos(), move = this.lastSpot == null ? Vec3d.ZERO : spot.subtract(this.lastSpot);
        this.lastSpot = spot;
        this.moveOlder = this.moveBefore;
        this.moveBefore = this.lastMove;
        this.lastMove = this.isFlying() && move.length() < TELEPORT ? move : Vec3d.ZERO;
    }

    // a crash is a sudden loss of speed towards something solid
    private void tickImpact(ServerWorld world) {
        // its moves may skip a tick on the way here
        Vec3d fastest = this.moveBefore.lengthSquared() > this.moveOlder.lengthSquared() ? this.moveBefore : this.moveOlder;
        Vec3d lost = fastest.subtract(this.lastMove);
        double impact = Math.min(lost.length(), FAST_IMPACT);
        if (!this.isFlying() || impact < SAFE_IMPACT || world.isSpaceEmpty(this, this.getBoundingBox().offset(lost.normalize().multiply(0.5)))) return;

        this.lastMove = this.moveBefore = this.moveOlder = Vec3d.ZERO;
        boolean ground = -lost.y > lost.horizontalLength();
        this.playSound(SoundEvents.ENTITY_GENERIC_BIG_FALL, 2.0F, 0.6F);
        this.damage(world, ground ? this.getDamageSources().fall() : this.getDamageSources().flyIntoWall(), (float) (impact - SAFE_IMPACT) * IMPACT_DAMAGE);
        if (ground) this.touchDown();
    }

    // the move control sets the whole velocity while flying, so no gravity or drag
    @Override
    public void travel(Vec3d input) {
        if (this.isFlying() && this.isAlive()) this.move(MovementType.SELF, this.getVelocity());
        else super.travel(input);
    }

    @Override
    public boolean handleFallDamage(double distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        view.putBoolean("Flying", this.isFlying());
        // the loot table reads this
        view.putBoolean("Tame", this.isTame());
        view.putBoolean("Yielded", this.hasYielded());
    }

    @Override
    protected void readCustomData(ReadView view) {
        super.readCustomData(view);
        if (view.getBoolean("Tame", false)) this.setTame();
        else if (view.getBoolean("Yielded", false)) this.setHealth(this.getMaxHealth());
        boolean flying = view.getBoolean("Flying", false);
        if (flying == this.isFlying()) return;
        if (flying) this.fly();
        else this.touchDown();
    }

    // vanilla voices until it gets its own
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_PHANTOM_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_RAVAGER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_RAVAGER_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 3.0F;
    }

    @Override
    public float getSoundPitch() {
        return super.getSoundPitch() * 0.6F;
    }
}
