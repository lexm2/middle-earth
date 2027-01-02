package net.sevenstars.middleearth.features.watchstone;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.LongDoorInteractGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Identifier;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.sevenstars.middleearth.MiddleEarth;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class WatchStoneEntity extends PathAwareEntity {
    private static final TrackedData<Integer> MOOD = DataTracker.registerData(WatchStoneEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<BlockState> STONE = DataTracker.registerData(WatchStoneEntity.class, TrackedDataHandlerRegistry.BLOCK_STATE);
    // The one it strikes as a statue
    private static final TrackedData<Integer> STATUE_POSE = DataTracker.registerData(WatchStoneEntity.class, TrackedDataHandlerRegistry.INTEGER);

    public static final float MAX_HEALTH = 100;
    // For someone to leave its post, before it looks for another
    static final int PATIENCE_TICKS = 200;
    private static final int UNREACHABLE_TICKS = 200;
    // As long as their animations
    private static final int WAKING_TICKS = 20;
    private static final int SETTLING_TICKS = 24;
    private static final int COLLAPSING_TICKS = 35;
    // The client shows a new block a moment late, so it stays until then
    private static final int LINGERING_TICKS = 5;
    // Further than where it starts a blow, or a target can stand where none lands
    private static final double BLOW_MARGIN = 0.37;
    private static final double LINE_WIDTH = 0.4;
    // Cosine of 30 degrees
    private static final double FACING = 0.87;
    private static final Identifier STYLE_MODIFIER = MiddleEarth.id("watch_stone_style");
    // When the foot comes down in its animation
    static final int STAMP_LANDS = 8;
    private static final byte BLOW_STATUS = EntityStatuses.PLAY_ATTACK_SOUND;
    private static final byte STAMP_STATUS = EntityStatuses.SET_SHEEP_EAT_GRASS_TIMER_OR_PRIME_TNT_MINECART;
    private static final Codec<Map<UUID, Long>> GRUDGES_CODEC = Codec.unboundedMap(Uuids.STRING_CODEC, Codec.LONG);

    // Lingering: a statue again, and about to vanish
    public enum Mood {
        AWAKE, WAKING, SETTLING, COLLAPSING, LINGERING
    }

    public final AnimationState waking = new AnimationState();
    public final AnimationState settling = new AnimationState();
    public final AnimationState collapsing = new AnimationState();
    public final AnimationState striking = new AnimationState();
    public final AnimationState stamping = new AnimationState();

    @Nullable
    private UUID owner;
    @Nullable
    private HomeWatch watch;
    private float postYaw;
    private int moodTicks;
    @Nullable
    private BlockPos settlingOn;
    private int lastProgress;
    private int blowLandsIn;
    @Nullable
    private Entity blowTarget;

    public WatchStoneEntity(EntityType<? extends WatchStoneEntity> type, World world) {
        super(type, world);
        getNavigation().setCanOpenDoors(true);
        // It does that itself, also without mob loot
        setEquipmentDropChance(EquipmentSlot.MAINHAND, 0);
    }

    public static DefaultAttributeContainer.Builder setAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH)
                // 20 leaves a zombie standing, its skin is worth a little armor
                .add(EntityAttributes.ATTACK_DAMAGE, 21)
                .add(EntityAttributes.ATTACK_KNOCKBACK, 1.5)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1)
                .add(EntityAttributes.EXPLOSION_KNOCKBACK_RESISTANCE, 1)
                // A sprinting player's pace
                .add(EntityAttributes.MOVEMENT_SPEED, 0.36)
                .add(EntityAttributes.STEP_HEIGHT, 1)
                .add(EntityAttributes.FOLLOW_RANGE, 48);
    }

    void leavePost(WatchStoneBlockEntity statue) {
        setUuid(statue.getBond());
        owner = statue.getOwner();
        watch = statue.getWatch();
        dataTracker.set(STONE, statue.getStone());
        dataTracker.set(STATUE_POSE, statue.getPose().ordinal());
        getAttributeInstance(EntityAttributes.SCALE).setBaseValue(statue.getScale());
        equipStack(EquipmentSlot.MAINHAND, statue.getWeapon().copy());
        setHealth(statue.getHealth());
        setCustomName(statue.getCustomName());
        postYaw = statue.getYaw();
        refreshPositionAndAngles(watch.getPost(), postYaw, 0);
        face(postYaw);
        setMood(Mood.WAKING);
        lastProgress = age;
    }

    void face(float yaw) {
        setYaw(yaw);
        setBodyYaw(yaw);
        setHeadYaw(yaw);
    }

    @Override
    protected void initGoals() {
        goalSelector.add(1, new LongDoorInteractGoal(this, true));
        goalSelector.add(2, new StoneAttackGoal(this));
        goalSelector.add(3, new StampFireGoal(this));
        goalSelector.add(4, new ReturnToPostGoal(this));
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(MOOD, Mood.AWAKE.ordinal());
        builder.add(STONE, Blocks.BLACKSTONE.getDefaultState());
        builder.add(STATUE_POSE, StatuePose.FOLDED.ordinal());
    }

    @Override
    public void onTrackedDataSet(TrackedData<?> data) {
        super.onTrackedDataSet(data);
        // Lingering keeps the pose it has
        if(!MOOD.equals(data) || !getEntityWorld().isClient() || getMood() == Mood.LINGERING)
            return;
        waking.setRunning(getMood() == Mood.WAKING, age);
        settling.setRunning(getMood() == Mood.SETTLING, age);
        collapsing.setRunning(getMood() == Mood.COLLAPSING, age);
        if(!isAwake()) {
            striking.stop();
            stamping.stop();
        }
    }

    @Override
    public void handleStatus(byte status) {
        switch(status) {
            case BLOW_STATUS -> striking.start(age);
            case STAMP_STATUS -> stamping.start(age);
            default -> super.handleStatus(status);
        }
    }

    public Mood getMood() {
        return Mood.values()[dataTracker.get(MOOD)];
    }

    private boolean isAwake() {
        return getMood() == Mood.AWAKE || getMood() == Mood.WAKING;
    }

    private void setMood(Mood mood) {
        dataTracker.set(MOOD, mood.ordinal());
        moodTicks = 0;
    }

    public BlockState getStone() {
        return dataTracker.get(STONE);
    }

    public StatuePose getStatuePose() {
        // A command can change what it holds
        return StatuePose.values()[dataTracker.get(STATUE_POSE)].fitting(getMainHandStack());
    }

    @Nullable
    UUID getOwner() {
        return owner;
    }

    float getPostYaw() {
        return postYaw;
    }

    HomeWatch getWatch() {
        if(watch == null)
            watch = new HomeWatch((ServerWorld)getEntityWorld(), getBlockPos(), owner);
        return watch;
    }

    private void chip(int particles) {
        ((ServerWorld)getEntityWorld()).spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK, getStone()),
                getX(), getBodyY(0.6), getZ(), particles, 0.3, 0.4, 0.3, 0.05);
    }

    // Removed by a command or the like, and not because it is a statue again
    @Override
    protected void onRemoval(ServerWorld world, RemovalReason reason) {
        super.onRemoval(world, reason);
        if(getMood() != Mood.LINGERING && owner != null && BondEffects.of(world.getServer(), owner).isBoundTo(getUuid()))
            BondEffects.release(world.getServer(), owner);
    }

    // While the hearts are in the statue
    void vanish() {
        setMood(Mood.LINGERING);
        discard();
    }

    // Fighting and going back

    @Override
    public void tick() {
        super.tick();
        if(!(getEntityWorld() instanceof ServerWorld world) || !isAlive())
            return;
        moodTicks++;
        switch(getMood()) {
            case WAKING -> {
                if(moodTicks == 2)
                    chip(30);
                if(moodTicks >= WAKING_TICKS)
                    setMood(Mood.AWAKE);
            }
            case SETTLING -> {
                // Someone stepped in, so it gets up again
                if(moodTicks >= SETTLING_TICKS && !turnToStone(world, settlingOn, WatchStonePhase.ASLEEP))
                    setMood(Mood.WAKING);
            }
            case COLLAPSING -> {
                // Then once a second, until there is room
                if(moodTicks >= COLLAPSING_TICKS && (moodTicks - COLLAPSING_TICKS) % 20 == 0 && turnToStone(world, findPost(moodTicks > PATIENCE_TICKS), WatchStonePhase.BROKEN))
                    chip(80);
            }
            case LINGERING -> {
                if(moodTicks >= LINGERING_TICKS)
                    discard();
            }
            case AWAKE -> {
            }
        }
        if(age % 20 == 0 && getMood() != Mood.LINGERING && isLeftover(world))
            vanish();
    }

    // After a crash, both it and the statue it had become can be loaded
    private boolean isLeftover(ServerWorld world) {
        BlockPos post = getWatch().getPost();
        WatchStoneBlockEntity statue = world.isPosLoaded(post) ? WatchStoneBlock.statueAt(world, post) : null;
        return statue != null && getUuid().equals(statue.getBond());
    }

    void settle(BlockPos post) {
        settlingOn = post;
        refreshPositionAndAngles(post.toBottomCenterPos(), postYaw, 0);
        face(postYaw);
        setMood(Mood.SETTLING);
        playSound(getStone().getSoundGroup().getPlaceSound(), 1, 0.7f);
    }

    private boolean turnToStone(ServerWorld world, @Nullable BlockPos post, WatchStonePhase phase) {
        if(post == null || !WatchStoneBlock.hasRoom(world, post) || WatchStoneBlock.isOccupied(world, post, this))
            return false;
        getWatch().moveTo(post);
        WatchStoneBlock.set(world, post, phase, postYaw).takeOver(this);
        setMood(Mood.LINGERING);
        return true;
    }

    // Its old one, or close to it if that was built over or someone won't leave it
    @Nullable
    BlockPos findPost(boolean skipOccupied) {
        World world = getEntityWorld();
        BlockPos post = getWatch().getPost();
        return WatchStoneBlock.findRoom(world, post, pos -> WatchStoneBlock.hasRoom(world, pos) && !(skipOccupied && WatchStoneBlock.isOccupied(world, pos, this)));
    }

    @Override
    protected void mobTick(ServerWorld world) {
        super.mobTick(world);
        if(blowLandsIn > 0 && --blowLandsIn == 0)
            landBlow(world);
        if(age % 10 == 0)
            pickTarget();
    }

    private void pickTarget() {
        getWatch().forgetOld();
        LivingEntity target = getTarget();
        if(target != null && target.isAlive() && age - lastProgress > UNREACHABLE_TICKS)
            getWatch().ignore(target);
        LivingEntity next = getWatch().findEnemy(this);
        if(next != target)
            lastProgress = age;
        setTarget(next);
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        return super.canTarget(target) && getWatch().canChase(target);
    }

    FightingStyle getStyle() {
        return FightingStyle.of(getMainHandStack());
    }

    @Override
    public boolean isInAttackRange(LivingEntity entity) {
        return getAttackBox(getStyle().reach).intersects(entity.getBoundingBox());
    }

    // Well within reach, so that a blow also gets those around its target
    boolean isCloseTo(LivingEntity entity) {
        return getAttackBox(getStyle().reach / 2).intersects(entity.getBoundingBox());
    }

    boolean isFacing(LivingEntity entity) {
        Vec3d away = flatOffsetTo(entity);
        return away.dotProduct(Vec3d.fromPolar(0, getHeadYaw())) >= away.length() * FACING;
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        blowLandsIn = getStyle().lands;
        blowTarget = target;
        world.sendEntityStatus(this, BLOW_STATUS);
        return true;
    }

    private void landBlow(ServerWorld world) {
        FightingStyle style = getStyle();
        // The one part of vanilla's blow that can be scaled, enchantments come on top
        getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).updateModifier(
                new EntityAttributeModifier(STYLE_MODIFIER, style.strength - 1, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        for(LivingEntity other : findStruck(world, style)) {
            // An axe takes the shield down with its hit
            boolean blocking = other.isBlocking();
            boolean hit = super.tryAttack(world, other);
            // A shield in the way is no reason to give up
            if(hit || blocking)
                lastProgress = age;
            // As much as an iron golem
            if(hit && style == FightingStyle.SLAM)
                other.addVelocity(0, 0.4 * Math.max(0, 1 - other.getAttributeValue(EntityAttributes.KNOCKBACK_RESISTANCE)), 0);
        }
        blowTarget = null;
        playSound(style.sound, 1, 0.6f);
    }

    private List<LivingEntity> findStruck(ServerWorld world, FightingStyle style) {
        Box around = getAttackBox(style.reach + BLOW_MARGIN).expand(0, 0.5, 0);
        return world.getEntitiesByClass(LivingEntity.class, around,
                other -> isHitBy(style, other) && (other == getTarget() || getWatch().isEnemy(other, this)) && canSee(other));
    }

    private boolean isHitBy(FightingStyle style, LivingEntity other) {
        Vec3d facing = Vec3d.fromPolar(0, getHeadYaw());
        Vec3d away = flatOffsetTo(other);
        double ahead = away.dotProduct(facing);
        return switch(style) {
            case FISTS, SWEEP -> ahead > 0;
            case CHOP, STAB -> ahead > 0 && other == blowTarget;
            case THRUST -> ahead > 0 && away.subtract(facing.multiply(ahead)).length() < LINE_WIDTH + other.getWidth() / 2;
            case SLAM -> true;
        };
    }

    private Vec3d flatOffsetTo(Entity other) {
        return other.getEntityPos().subtract(getEntityPos()).getHorizontal();
    }

    // Vanilla's goes the way it faces, and a slam also hits those behind it
    @Override
    public void knockbackTarget(Entity target, float strength, Vec3d attackerVelocity) {
        if(strength > 0 && target instanceof LivingEntity other)
            other.takeKnockback(strength, getX() - other.getX(), getZ() - other.getZ());
    }

    // Lunge wears the spear and throws it forward, once for everyone it hits
    @Override
    public void useAttackEnchantmentEffects() {
    }

    void startStamp() {
        getEntityWorld().sendEntityStatus(this, STAMP_STATUS);
    }

    // Damage

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        if(source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY))
            return super.damage(world, source, amount);
        if(getMood() == Mood.COLLAPSING || getMood() == Mood.LINGERING)
            return false;
        float share = StoneSkin.share(source);
        return share > 0 && super.damage(world, source, amount * share);
    }

    @Override
    protected void applyDamage(ServerWorld world, DamageSource source, float amount) {
        float before = getHealth();
        super.applyDamage(world, source, amount);
        if(source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY))
            return;
        boolean broke = getHealth() <= 0;
        if(owner != null)
            BondEffects.share(world.getServer(), owner, getUuid(), before - getHealth(), broke);
        if(broke)
            fallBroken();
    }

    @Override
    protected void dropInventory(ServerWorld world) {
        super.dropInventory(world);
        // The statue has it when it lingers
        ItemStack weapon = getMainHandStack();
        if(getMood() == Mood.LINGERING || EnchantmentHelper.hasAnyEnchantmentsWith(weapon, EnchantmentEffectComponentTypes.PREVENT_EQUIPMENT_DROP))
            return;
        dropStack(world, weapon);
        equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
    }

    private void fallBroken() {
        setHealth(1);
        setTarget(null);
        blowLandsIn = 0;
        blowTarget = null;
        getNavigation().stop();
        setMood(Mood.COLLAPSING);
        chip(80);
        playSound(getStone().getSoundGroup().getBreakSound(), 2, 0.5f);
    }

    @Override
    public boolean canHaveStatusEffect(StatusEffectInstance effect) {
        return false;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return getStone().getSoundGroup().getHitSound();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return getStone().getSoundGroup().getBreakSound();
    }

    // Not like other mobs

    // Its poses hold the weapon in the right
    @Override
    public boolean isLeftHanded() {
        return false;
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || !isAwake();
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void pushAwayFrom(Entity entity) {
    }

    @Override
    public boolean isPushedByFluids() {
        return false;
    }

    @Override
    public boolean cannotDespawn() {
        return true;
    }

    @Override
    public boolean canBeLeashed() {
        return false;
    }

    @Override
    protected boolean canStartRiding(Entity entity) {
        return false;
    }

    @Override
    public boolean canUsePortals(boolean allowVehicles) {
        return false;
    }

    @Override
    public ItemStack getPickBlockStack() {
        return new ItemStack(getStone().getBlock());
    }

    // Saving

    @Override
    public boolean shouldSave() {
        return getMood() != Mood.LINGERING && super.shouldSave();
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        view.put("stone", BlockState.CODEC, getStone());
        view.put("statue_pose", StatuePose.CODEC, getStatuePose());
        view.putFloat("post_yaw", postYaw);
        view.putNullable("owner", Uuids.INT_STREAM_CODEC, owner);
        // The client has no watch, and F3+I asks it for this too
        if(watch != null) {
            view.put("post", BlockPos.CODEC, watch.getPost());
            view.put("grudges", GRUDGES_CODEC, watch.getGrudges());
        }
        view.putBoolean("collapsing", getMood() == Mood.COLLAPSING);
    }

    @Override
    protected void readCustomData(ReadView view) {
        super.readCustomData(view);
        view.read("stone", BlockState.CODEC).ifPresent(stone -> dataTracker.set(STONE, stone));
        view.read("statue_pose", StatuePose.CODEC).ifPresent(pose -> dataTracker.set(STATUE_POSE, pose.ordinal()));
        postYaw = view.getFloat("post_yaw", getYaw());
        owner = view.read("owner", Uuids.INT_STREAM_CODEC).orElse(null);
        // Without one it keeps the spot it is summoned at, which is not known yet
        BlockPos post = view.read("post", BlockPos.CODEC).orElse(null);
        if(post != null && getEntityWorld() instanceof ServerWorld world) {
            watch = new HomeWatch(world, post, owner);
            view.read("grudges", GRUDGES_CODEC).ifPresent(watch.getGrudges()::putAll);
        }
        if(view.getBoolean("collapsing", false))
            setMood(Mood.COLLAPSING);
    }
}
