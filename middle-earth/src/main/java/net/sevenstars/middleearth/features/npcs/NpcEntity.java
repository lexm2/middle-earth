package net.sevenstars.middleearth.features.npcs;

import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttackRangeComponent;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.sevenstars.middleearth.features.npcs.ai.FleeGoal;
import net.sevenstars.middleearth.features.npcs.ai.GoHomeGoal;
import net.sevenstars.middleearth.features.npcs.ai.MeleeGoal;
import net.sevenstars.middleearth.features.npcs.ai.OpenGoal;
import net.sevenstars.middleearth.features.npcs.ai.RangedGoal;
import net.sevenstars.middleearth.features.npcs.ai.RestGoal;
import net.sevenstars.middleearth.features.npcs.ai.RetaliateGoal;
import net.sevenstars.middleearth.features.npcs.ai.ShieldGoal;
import net.sevenstars.middleearth.features.npcs.ai.SightTargetGoal;
import net.sevenstars.middleearth.features.npcs.ai.StandGoal;
import net.sevenstars.middleearth.features.npcs.ai.StrollGoal;
import net.sevenstars.middleearth.features.npcs.ai.ThreatGoal;
import net.sevenstars.middleearth.features.npcs.ai.WorkGoal;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.Mount;
import net.sevenstars.middleearth.features.npcs.jobs.NpcJob;
import net.sevenstars.middleearth.features.npcs.jobs.NpcJobs;
import net.sevenstars.middleearth.features.npcs.pathing.NpcMoveControl;
import net.sevenstars.middleearth.features.npcs.pathing.NpcNavigation;
import net.sevenstars.middleearth.features.npcs.pathing.Openable;
import net.sevenstars.middleearth.features.npcs.settlement.Residents;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;
import net.sevenstars.middleearth.resources.datas.attributes.AttributeRoll;
import net.sevenstars.middleearth.resources.datas.common.AffinityLevel;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;
import net.sevenstars.middleearth.resources.datas.factions.Faction;
import net.sevenstars.middleearth.resources.datas.races.Race;
import net.sevenstars.middleearth.features.npcs.texturepresets.TexturePresetDataPool;

import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

public class NpcEntity extends PathAwareEntity {
    private static final TrackedData<Optional<NpcIdentity>> IDENTITY = DataTracker.registerData(NpcEntity.class, NpcTrackedData.NPC_IDENTITY);
    private static final TrackedData<Optional<NpcTextureData>> TEXTURES = DataTracker.registerData(NpcEntity.class, NpcTrackedData.NPC_TEXTURE_DATA);
    private static final String IDENTITY_KEY = "Identity";
    private static final String TEXTURES_KEY = "Textures";
    private static final String HOUSEHOLD_KEY = "Household";
    private static final String WILD_HOME_KEY = "WildHome";

    // Goal speeds, multiplied with the speed attribute
    public static final double WALK_SPEED = 0.6;
    public static final double RUN_SPEED = 1.0;

    // Tall races stay narrow enough for ladders and doors
    private static final float MAXIMUM_WIDTH = 0.6f;

    private final NpcAlarm alarm = new NpcAlarm();
    private final NpcParty party = new NpcParty();
    private NpcHousehold household = NpcHousehold.EMPTY;
    // Born wild here, null for an egg, summon or household NPC
    private @Nullable BlockPos wildHome;
    // Enemy it stands against once cornered
    private @Nullable LivingEntity cornered;
    private Race.Intelligence band = Race.Intelligence.RASH;

    public enum Stance { FIGHT, FLEE, STAND }

    public NpcEntity(EntityType<NpcEntity> type, World world) {
        super(type, world);
        moveControl = new NpcMoveControl(this);
    }

    @Override
    protected EntityNavigation createNavigation(World world) {
        return new NpcNavigation(this, world);
    }

    @Override
    protected void initGoals() {
        // Villager's goals with a fight put before the day, speeds scaled for the lower speed attribute
        goalSelector.add(0, new SwimGoal(this));
        // Out of fire and the like, never from a blow
        goalSelector.add(1, new EscapeDangerGoal(this, 1.25, DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES));
        // Flee and stand are for commoners, ranged for archers and crossbows
        goalSelector.add(2, new FleeGoal(this));
        goalSelector.add(3, new RangedGoal(this));
        // Shield runs beside the melee goal
        goalSelector.add(4, new ShieldGoal(this));
        goalSelector.add(4, new MeleeGoal(this));
        goalSelector.add(4, new StandGoal(this));
        goalSelector.add(4, new OpenGoal(this));
        goalSelector.add(5, new RestGoal(this));
        goalSelector.add(6, new GoHomeGoal(this));
        goalSelector.add(6, new WorkGoal(this));
        goalSelector.add(7, new StrollGoal(this));
        goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
        goalSelector.add(8, new LookAroundGoal(this));
        targetSelector.add(1, new RetaliateGoal(this));
        targetSelector.add(2, new ThreatGoal(this));
        targetSelector.add(2, new SightTargetGoal(this));
    }

    public static DefaultAttributeContainer.Builder setAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.FOLLOW_RANGE, 32.0)
                .add(EntityAttributes.ATTACK_DAMAGE, 1.0)
                // Lifts the swim push over vanilla's 0.003 velocity floor, to a villager's swim speed
                .add(EntityAttributes.WATER_MOVEMENT_EFFICIENCY, 0.25);
    }

    private static @Nullable NpcEntity create(ServerWorld world, BlockPos pos, Consumer<NpcEntity> setUp) {
        return NpcEntityTypes.NPC.spawn(world, setUp, pos, SpawnReason.EVENT, true, false);
    }

    // Set up before it enters the world. A resident has a bed and never rides
    public static @Nullable NpcEntity spawn(ServerWorld world, RegistryEntry<NpcClass> npcClass, Optional<RegistryEntry<NpcJob>> job, NpcHousehold household, BlockPos pos) {
        return create(world, pos, npc -> {
            npc.setUp(npcClass, job, household.bed().isEmpty());
            npc.setHousehold(household);
        });
    }

    public static @Nullable NpcEntity spawn(ServerWorld world, RegistryEntry<NpcClass> npcClass, BlockPos pos) {
        return spawn(world, npcClass, Optional.empty(), NpcHousehold.EMPTY, pos);
    }

    // Anchor and party are set before setUp, which spawns the mount and passengers
    public static @Nullable NpcEntity spawnWild(ServerWorld world, RegistryEntry<NpcClass> npcClass, BlockPos pos, @Nullable NpcEntity leader) {
        return create(world, pos, npc -> {
            npc.wildHome = leader == null ? pos : leader.wildHome;
            if(leader != null)
                npc.party.follow(leader);
            npc.setUp(npcClass, Optional.empty(), true);
        });
    }

    public NpcAlarm alarm() {
        return alarm;
    }

    public NpcParty party() {
        return party;
    }

    public NpcHousehold household() {
        return household;
    }

    public boolean isWild() {
        return wildHome != null;
    }

    public boolean isResident() {
        return household.bed().isPresent();
    }

    // Turns wild where it stands, the next setHome anchors it there
    public void leave() {
        household = NpcHousehold.EMPTY;
        wildHome = getBlockPos();
    }

    public @Nullable BlockPos wildHome() {
        return wildHome;
    }

    public void setHousehold(NpcHousehold household) {
        this.household = household;
        NpcTerritory.setHome(this);
    }

    public Optional<NpcIdentity> getIdentity() {
        return dataTracker.get(IDENTITY);
    }

    public Optional<NpcTextureData> getTextures() {
        return dataTracker.get(TEXTURES);
    }

    public void setUp(RegistryEntry<NpcClass> entry, Optional<RegistryEntry<NpcJob>> job, boolean mounted) {
        ServerWorld world = (ServerWorld) getEntityWorld();
        DynamicRegistryManager registries = world.getRegistryManager();
        NpcClass npcClass = entry.value();
        TexturePresetDataPool textures = registries.getOrThrow(DynamicRegistriesME.TEXTURE_PRESETS).getOrThrow(npcClass.texture()).value();
        EntityCategories category = textures.randomCategory(random);
        dataTracker.set(IDENTITY, Optional.of(new NpcIdentity(entry, category, job)));
        dataTracker.set(TEXTURES, Optional.of(NpcTextureData.roll(textures.roll(category, random), random)));

        List<AttributeRoll> rolls = new ArrayList<>(getRace().orElseThrow().npcAttributes(category));
        rolls.addAll(npcClass.attributes());
        AttributeRoll.apply(rolls, this);

        Gear gear = npcClass.gear().get(random);
        if(job.isPresent())
            gear = gear.replacedBy(job.get().value().gear());
        gear.equip(this);
        setHealth(getMaxHealth());
        if(mounted)
            npcClass.mount().ifPresent(mount -> mount.spawn(world, this));
    }

    public boolean isPrisoner() {
        return getJob().filter(job -> job.matchesKey(NpcJobs.PRISONER)).isPresent();
    }

    public Optional<RegistryEntry<NpcClass>> getNpcClass() {
        return getIdentity().map(NpcIdentity::npcClass);
    }

    public Optional<RegistryEntry<NpcJob>> getJob() {
        return getIdentity().flatMap(NpcIdentity::job);
    }

    public Optional<Race> getRace() {
        return fromClass(DynamicRegistriesME.RACE, NpcClass::race);
    }

    public Optional<Faction> getFaction() {
        return fromClass(DynamicRegistriesME.FACTION, NpcClass::faction);
    }

    private <T> Optional<T> fromClass(RegistryKey<Registry<T>> registry, Function<NpcClass, RegistryKey<T>> key) {
        return getNpcClass().map(entry -> getRegistryManager().getOrThrow(registry).getOrThrow(key.apply(entry.value())).value());
    }

    private RegistryEntry<NpcClass> randomClass() {
        return getRegistryManager().getOrThrow(DynamicRegistriesME.NPC_CLASS).getRandom(random).orElseThrow();
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(IDENTITY, Optional.empty());
        builder.add(TEXTURES, Optional.empty());
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        getIdentity().ifPresent(identity -> view.put(IDENTITY_KEY, NpcIdentity.CODEC, identity));
        getTextures().ifPresent(textures -> view.put(TEXTURES_KEY, NpcTextureData.CODEC, textures));
        view.put(HOUSEHOLD_KEY, NpcHousehold.CODEC, household);
        if(wildHome != null)
            view.put(WILD_HOME_KEY, BlockPos.CODEC, wildHome);
        party.write(view);
    }

    @Override
    protected void readCustomData(ReadView view) {
        super.readCustomData(view);
        view.read(IDENTITY_KEY, NpcIdentity.CODEC).ifPresent(identity -> dataTracker.set(IDENTITY, Optional.of(identity)));
        view.read(TEXTURES_KEY, NpcTextureData.CODEC).ifPresent(textures -> dataTracker.set(TEXTURES, Optional.of(textures)));
        household = view.read(HOUSEHOLD_KEY, NpcHousehold.CODEC).orElse(NpcHousehold.EMPTY);
        wildHome = view.read(WILD_HOME_KEY, BlockPos.CODEC).orElse(null);
        party.read(view);
    }

    // Vanilla calls this for every egg use, after initialize and before the NPC enters the world
    @Override
    protected void copyComponentsFrom(ComponentsAccess from) {
        super.copyComponentsFrom(from);
        RegistryEntry<NpcClass> entry = from.get(NpcComponents.NPC_CLASS);
        setUp(entry == null ? randomClass() : entry, Optional.empty(), true);
    }

    // Only hostile mobs and players end a swing themselves: without this the arm never comes back and never swings again
    @Override
    public void tickMovement() {
        tickHandSwing();
        super.tickMovement();
    }

    @Override
    protected void mobTick(ServerWorld world) {
        super.mobTick(world);
        if(isOncePerSecondTick()) {
            Residents.check(world, this);
            NpcTerritory.setHome(this);
        }
    }

    // Once a second, staggered between NPCs
    public boolean isOncePerSecondTick() {
        return (age + getId()) % 20 == 0;
    }

    // Vanilla lets an open trapdoor over a vanilla ladder be climbed; this also takes the mod's ladders
    @Override
    public boolean isClimbing() {
        return super.isClimbing() || Openable.of(getEntityWorld(), getBlockPos()) == Openable.HATCH && Openable.isOpen(getBlockStateAtPos());
    }

    // A bare summon has no class yet. A resident's class gone from data frees the bed for a new roll
    @Override
    public void tick() {
        super.tick();
        if(getIdentity().isEmpty() && getEntityWorld() instanceof ServerWorld world) {
            if(isResident()) {
                Residents.vacate(world, this, world.getTime());
                discard();
            } else
                setUp(randomClass(), Optional.empty(), true);
        }
    }

    @Override
    protected EntityDimensions getBaseDimensions(EntityPose pose) {
        EntityDimensions base = super.getBaseDimensions(pose);
        float width = base.width() * getScale();
        return width > MAXIMUM_WIDTH ? base.scaled(MAXIMUM_WIDTH / width, 1) : base;
    }

    @Override
    protected Text getDefaultName() {
        return getIdentity().<Text>map(identity -> {
            // A trade replaces the class name and takes the faction's
            Optional<RegistryEntry<NpcJob>> trade = identity.job().filter(job -> job.value().category() == NpcJob.Category.TRADE);
            if(trade.isPresent())
                return Text.translatable(NpcJob.nameKey(trade.get().getKey().orElseThrow()),
                        Text.translatable(identity.npcClass().value().faction().getValue().toTranslationKey("faction")));
            return Text.translatable(NpcClass.nameKey(identity.npcClass().getKey().orElseThrow()));
        }).orElseGet(super::getDefaultName);
    }

    // Commoners have a timid routine
    public boolean isFighter() {
        return getIdentity().filter(identity -> !identity.routine().timid()).isPresent();
    }

    // A commoner fights only a neutral that struck it
    public Stance stance() {
        LivingEntity target = getTarget();
        if(isFighter() || target != null && !NpcRelations.isEnemy(this, target))
            return Stance.FIGHT;
        return target != null && target == cornered ? Stance.STAND : Stance.FLEE;
    }

    public void corner() {
        cornered = getTarget();
        judgeRisk();
    }

    // Home is set on the first target and the last. Allies are called whichever goal took it
    @Override
    public void setTarget(@Nullable LivingEntity target) {
        boolean fighting = getTarget() != null;
        super.setTarget(target);
        judgeRisk();
        if(fighting != (target != null))
            NpcTerritory.setHome(this);
        if(target != null && getEntityWorld() instanceof ServerWorld world)
            alarm.call(world, this, target);
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        return NpcTerritory.withinReach(this, target) && NpcRelations.regards(this, target) == AffinityLevel.HOSTILE && super.canTarget(target);
    }

    // Cached for the path maker. Race band only while fighting, careful when fleeing, rash with no target
    private void judgeRisk() {
        band = getTarget() == null ? Race.Intelligence.RASH
                : stance() == Stance.FIGHT ? getRace().map(Race::getIntelligence).orElse(Race.Intelligence.RASH)
                : Race.Intelligence.CAREFUL;
    }

    @Override
    public int getSafeFallDistance() {
        return switch(band) {
            case RECKLESS -> getEntityWorld().getHeight();
            case RASH -> super.getSafeFallDistance();
            case CAREFUL -> getSafeFallDistance(0);
        };
    }

    @Override
    public float getPathfindingPenalty(PathNodeType type) {
        return switch(band) {
            case RECKLESS -> type == PathNodeType.LAVA ? 0 : super.getPathfindingPenalty(type);
            case RASH -> super.getPathfindingPenalty(type);
            case CAREFUL -> type == PathNodeType.DAMAGE_FIRE ? -1 : super.getPathfindingPenalty(type);
        };
    }

    public static boolean isRanged(ItemStack stack) {
        return stack.getItem() instanceof RangedWeaponItem;
    }

    public boolean holdsRanged() {
        return isRanged(getMainHandStack());
    }

    // Infinite arrows, vanilla loads a crossbow only from this
    @Override
    public ItemStack getProjectileType(ItemStack weapon) {
        return isRanged(weapon) ? new ItemStack(Items.ARROW) : ItemStack.EMPTY;
    }

    // A spear's minimum reach is for players, a mob walks right up and could never strike
    // Main hand, so a raised shield does not shorten it
    @Override
    public boolean isInAttackRange(LivingEntity entity) {
        AttackRangeComponent range = getMainHandStack().get(DataComponentTypes.ATTACK_RANGE);
        return range == null ? super.isInAttackRange(entity) : getAttackBox(range.getEffectiveMaxRange(this)).intersects(entity.getBoundingBox());
    }

    @Override
    protected boolean isInSameTeam(Entity other) {
        return NpcRelations.regards(this, other).isFriendly();
    }

    // Grudges outlast vanilla memory, friends are forgiven
    @Override
    public void setAttacker(@Nullable LivingEntity attacker) {
        super.setAttacker(attacker);
        if(attacker != null && getEntityWorld() instanceof ServerWorld world && !NpcRelations.regards(this, attacker).isFriendly())
            alarm.bearGrudge(attacker, world.getTime());
    }

    @Override
    public ItemStack getPickBlockStack() {
        return getNpcClass().map(NpcItems::npcEgg).orElse(ItemStack.EMPTY);
    }

    @Override
    protected int getExperienceToDrop(ServerWorld world) {
        return getNpcClass().map(entry -> entry.value().experience().get(random)).orElse(0);
    }

    @Override
    protected void drop(ServerWorld world, DamageSource source) {
        if(source.getAttacker() instanceof PlayerEntity player && NpcRelations.rewards(this, player))
            super.drop(world, source);
    }

    // Vanilla disables a shield by axe for players alone
    @Override
    protected void takeShieldHit(ServerWorld world, LivingEntity attacker) {
        super.takeShieldHit(world, attacker);
        ItemStack shield = getBlockingItem();
        float seconds = attacker.getWeaponDisableBlockingForSeconds();
        if(shield != null && seconds > 0)
            shield.get(DataComponentTypes.BLOCKS_ATTACKS).applyShieldCooldown(world, this, seconds, shield);
    }

    // middle-earth:dale.peasant rolls middle-earth:entities/dale.peasant
    @Override
    protected void dropLoot(ServerWorld world, DamageSource source, boolean causedByPlayer) {
        getNpcClass().ifPresent(entry -> dropLoot(world, source, causedByPlayer,
                RegistryKey.of(RegistryKeys.LOOT_TABLE, entry.getKey().orElseThrow().getValue().withPrefixedPath("entities/"))));
    }

    // Worn gear never drops
    @Override
    protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
    }

    @Override
    public void onDeath(DamageSource source) {
        if(getVehicle() instanceof LivingEntity mount && mount.getControllingPassenger() == this)
            Mount.release(mount);
        super.onDeath(source);
    }

    @Override
    protected void onRemoval(ServerWorld world, RemovalReason reason) {
        super.onRemoval(world, reason);
        // A discard does not wake a sleeper, leaving the bed taken
        if(isSleeping())
            wakeUp();
        // Only the rider takes its tame mount, which would otherwise stay for good
        if(reason == RemovalReason.DISCARDED && isWild() && getVehicle() instanceof MobEntity mount && mount.getControllingPassenger() == this)
            mount.discard();
    }

    // Beside the bed, not vanilla's pick of a crate top
    @Override
    public void wakeUp() {
        BlockPos bed = getSleepingPosition().orElse(null);
        Direction facing = getSleepingDirection();
        super.wakeUp();
        if(bed != null && facing != null)
            Residents.standBeside(getEntityWorld(), bed, facing).ifPresent(stand -> setPosition(Vec3d.ofBottomCenter(stand)));
    }

    // Not on chunk unload. A dimension change reaches neither onRemoval nor death
    @Override
    public void onRemove(RemovalReason reason) {
        super.onRemove(reason);
        if((reason.shouldDestroy() || reason == RemovalReason.CHANGED_DIMENSION) && getEntityWorld() instanceof ServerWorld world)
            Residents.vacate(world, this, world.getTime() + household.respawnDelay());
    }

    @Override
    public void tickRiding() {
        super.tickRiding();
        if(getControllingVehicle() instanceof PathAwareEntity mount)
            bodyYaw = mount.bodyYaw;
    }

    @Override
    public boolean shouldControlVehicles() {
        return true;
    }

    // Only wild NPCs go. Vanilla's rule would keep wild riders and lose egg NPCs
    @Override
    public boolean cannotDespawn() {
        return !isWild();
    }

    // A lead would overwrite the home point every tick
    @Override
    public boolean canBeLeashed() {
        return false;
    }

    @Override
    public boolean canUsePortals(boolean allowVehicles) {
        return false;
    }

    // Stops boats and minecarts picking it up, Mount forces past this
    @Override
    protected boolean canStartRiding(Entity entity) {
        return false;
    }
}
