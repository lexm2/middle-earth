package net.sevenstars.middleearth.features.watchstone;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.poi.PointOfInterest;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.block.special.LargeDoorBlock;
import net.sevenstars.middleearth.entity.npcs.NpcEntity;
import net.sevenstars.middleearth.exceptions.FactionIdentifierException;
import net.sevenstars.middleearth.resources.datas.factions.Faction;
import net.sevenstars.middleearth.resources.datas.factions.FactionLookup;
import net.sevenstars.middleearth.resources.persistent_datas.PlayerDataService;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

// What the stone counts as home, household and enemy
class HomeWatch {
    private static final int RADIUS = 16;
    private static final int HEIGHT = 12;
    private static final int CHASE_MARGIN = 8;
    private static final int GRUDGE_TICKS = 1200;
    private static final int IGNORE_TICKS = 1200;
    private static final TagKey<Block> GUARDED = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("guarded_by_watch_stone"));
    // Trolls and wargs are not vanilla's Monster
    private static final TagKey<EntityType<?>> HOSTILE_BEASTS = TagKey.of(RegistryKeys.ENTITY_TYPE, MiddleEarth.id("watch_stone_hostile_beasts"));

    private final ServerWorld world;
    private BlockPos post;
    @Nullable
    private final UUID owner;
    // Until when, in world time
    private final Map<UUID, Long> grudges = new HashMap<>();
    private final Map<UUID, Long> ignored = new HashMap<>();
    private final Map<BlockPos, Long> ignoredFires = new HashMap<>();

    HomeWatch(ServerWorld world, BlockPos post, @Nullable UUID owner) {
        this.world = world;
        this.post = post;
        this.owner = owner;
    }

    BlockPos getPost() {
        return post;
    }

    void moveTo(BlockPos post) {
        this.post = post;
    }

    Map<UUID, Long> getGrudges() {
        return grudges;
    }

    private static Box around(BlockPos post, int margin) {
        return new Box(post).expand(RADIUS + margin, HEIGHT + margin, RADIUS + margin);
    }

    private Box home() {
        return around(post, 0);
    }

    private Box reach() {
        return around(post, CHASE_MARGIN);
    }

    void forgetOld() {
        grudges.values().removeIf(until -> until < world.getTime());
        ignored.values().removeIf(until -> until < world.getTime());
        ignoredFires.values().removeIf(until -> until < world.getTime());
    }

    void ignore(LivingEntity entity) {
        ignored.put(entity.getUuid(), world.getTime() + IGNORE_TICKS);
    }

    void ignore(BlockPos fire) {
        ignoredFires.put(fire, world.getTime() + IGNORE_TICKS);
    }

    boolean isHousehold(Entity entity) {
        if(owner == null)
            return false;
        if(entity.getUuid().equals(owner) || entity instanceof VillagerEntity)
            return true;
        if(entity instanceof PlayerEntity player) {
            // By name, the owner can be offline
            Team team = player.getScoreboardTeam();
            return team != null && team == world.getScoreboard().getScoreHolderTeam(BondEffects.of(world.getServer(), owner).playerName);
        }
        if(entity instanceof Tameable pet) {
            LazyEntityReference<LivingEntity> petOwner = pet.getOwnerReference();
            return petOwner != null && petOwner.getUuid().equals(owner);
        }
        return false;
    }

    private boolean isOwnStone(Entity entity) {
        return entity instanceof WatchStoneEntity stone && stone.getWatch() == this;
    }

    private boolean mayFight(LivingEntity entity) {
        if(isOwnStone(entity) || !entity.isAlive() || entity.isInvulnerable() || ignored.containsKey(entity.getUuid()) || isHousehold(entity))
            return false;
        return !(entity instanceof PlayerEntity player) || player.canTakeDamage() && world.isPvpEnabled();
    }

    private boolean isThreat(LivingEntity entity) {
        if(!mayFight(entity))
            return false;
        if(grudges.containsKey(entity.getUuid()))
            return true;
        LivingEntity target = entity instanceof MobEntity mob ? targetOf(mob) : null;
        return target != null && (isOwnStone(target) || isHousehold(target) && home().intersects(target.getBoundingBox()));
    }

    // The mod's NPCs keep theirs in the brain
    @Nullable
    private static LivingEntity targetOf(MobEntity mob) {
        if(mob.getTarget() != null)
            return mob.getTarget();
        Optional<LivingEntity> memory = mob.getBrain().getOptionalMemory(MemoryModuleType.ATTACK_TARGET);
        return memory == null ? null : memory.orElse(null);
    }

    boolean isEnemy(LivingEntity entity, WatchStoneEntity stone) {
        // A long weapon also reaches through a wall
        if(stone.isInAttackRange(entity) && stone.canSee(entity))
            ignored.remove(entity.getUuid());
        if(isThreat(entity))
            return true;
        if(!mayFight(entity) || !home().intersects(entity.getBoundingBox()) || !stone.canSee(entity))
            return false;
        // Endermen and the like only when they start it
        if(entity instanceof Monster)
            return !(entity instanceof Angerable);
        if(entity.getType().isIn(HOSTILE_BEASTS))
            return !(entity instanceof Tameable beast) || beast.getOwnerReference() == null;
        return entity instanceof NpcEntity npc && isHostile(npc);
    }

    private boolean isHostile(NpcEntity npc) {
        Identifier npcFaction = npc.getFactionIdentifier();
        Faction faction = owner == null ? null : PlayerDataService.getPlayerFaction(world.getServer(), owner);
        if(faction == null || npcFaction == null)
            return false;
        try {
            return FactionLookup.getFactionById(world, npcFaction).isHostileToward(faction.getId());
        } catch (FactionIdentifierException exception) {
            return false;
        }
    }

    boolean isThreatened() {
        return !world.getEntitiesByClass(LivingEntity.class, reach(), this::isThreat).isEmpty();
    }

    @Nullable
    LivingEntity findEnemy(WatchStoneEntity stone) {
        return world.getEntitiesByClass(LivingEntity.class, reach(), entity -> isEnemy(entity, stone)).stream()
                .min(Comparator.comparing((LivingEntity entity) -> !(entity instanceof CreeperEntity))
                        .thenComparing(entity -> !stone.canSee(entity))
                        .thenComparingDouble(stone::squaredDistanceTo))
                .orElse(null);
    }

    boolean canChase(LivingEntity entity) {
        return mayFight(entity) && reach().intersects(entity.getBoundingBox());
    }

    // True when the stone should wake for it. One who was out of reach gets another look once they come close
    boolean holdAgainst(LivingEntity attacker, boolean close) {
        if(close)
            ignored.remove(attacker.getUuid());
        if(!canChase(attacker))
            return false;
        grudges.put(attacker.getUuid(), world.getTime() + GRUDGE_TICKS);
        return true;
    }

    // Fire next to something it can burn, so a hearth in a stone room is left alone
    @Nullable
    BlockPos findFire(Vec3d from) {
        Box home = home();
        List<BlockPos> fires = new ArrayList<>();
        for(ChunkPos pos : ChunkPos.stream(new ChunkPos(post.add(-RADIUS, 0, -RADIUS)), new ChunkPos(post.add(RADIUS, 0, RADIUS))).toList()) {
            if(!world.isChunkLoaded(pos.x, pos.z))
                continue;
            Chunk chunk = world.getChunk(pos.x, pos.z);
            chunk.forEachBlockMatchingPredicate(state -> state.isIn(BlockTags.FIRE), (fire, state) -> {
                if(home.contains(fire.toCenterPos()) && !ignoredFires.containsKey(fire) && canSpread(world, fire))
                    fires.add(fire.toImmutable());
            });
        }
        return fires.stream().min(Comparator.comparingDouble(fire -> from.squaredDistanceTo(fire.toCenterPos()))).orElse(null);
    }

    private static boolean canSpread(World world, BlockPos fire) {
        for(Direction direction : Direction.values()) {
            Block block = world.getBlockState(fire.offset(direction)).getBlock();
            if(FlammableBlockRegistry.getDefaultInstance().get(block).getBurnChance() > 0)
                return true;
        }
        return false;
    }

    // Every stone with this spot in its home: those awake can be anywhere their post lets them go
    private static void turnOn(ServerWorld world, BlockPos pos, LivingEntity attacker, boolean close, Predicate<HomeWatch> minds) {
        for(WatchStoneEntity stone : world.getEntitiesByType(WatchStone.ENTITY, around(pos, RADIUS + CHASE_MARGIN), stone -> minds.test(stone.getWatch())))
            stone.getWatch().holdAgainst(attacker, close);
        List<BlockPos> posts = world.getPointOfInterestStorage().getInSquare(type -> type.matchesKey(WatchStone.ASLEEP), pos, RADIUS + 1, PointOfInterestStorage.OccupationStatus.ANY)
                .map(PointOfInterest::getPos).filter(world::isPosLoaded).toList();
        for(BlockPos post : posts) {
            WatchStoneBlockEntity statue = WatchStoneBlock.statueAt(world, post);
            if(statue != null && minds.test(statue.getWatch()))
                statue.turnOn(attacker, close);
        }
    }

    // Most of what gets hurt is no one's household
    private static boolean canBeHousehold(LivingEntity entity) {
        return entity instanceof PlayerEntity || entity instanceof VillagerEntity || entity instanceof Tameable pet && pet.getOwnerReference() != null;
    }

    static void afterHurt(LivingEntity victim, DamageSource source) {
        if(!(victim.getEntityWorld() instanceof ServerWorld world) || !(source.getAttacker() instanceof LivingEntity attacker) || attacker == victim)
            return;
        if(victim instanceof WatchStoneEntity stone)
            stone.getWatch().holdAgainst(attacker, source.isDirect());
        else if(canBeHousehold(victim))
            turnOn(world, victim.getBlockPos(), attacker, source.isDirect(), watch -> watch.isHousehold(victim) && watch.home().intersects(victim.getBoundingBox()));
    }

    static void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
        if(!state.isIn(GUARDED) && !(state.getBlock() instanceof LargeDoorBlock) && !(blockEntity instanceof Inventory))
            return;
        if(world instanceof ServerWorld serverWorld)
            turnOn(serverWorld, pos, player, true, watch -> watch.home().contains(pos.toCenterPos()));
    }
}
