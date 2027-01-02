package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.sevenstars.middleearth.MiddleEarth;

import java.util.UUID;

// What the bond does to the player: the hearts that are gone and the pain that arrives
final class BondEffects {
    private static final RegistryKey<DamageType> DAMAGE_TYPE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, MiddleEarth.id("watch_stone"));
    private static final double HEALTH_GIVEN = 4;
    private static final float SHARE = 0.05f;
    private static final int PULSE_TICKS = 40;
    private static final float HEALTH_LEFT = 1;
    private static final Identifier MODIFIER = MiddleEarth.id("watch_stone");
    private static final int CHECK_RANGE = 32;
    private static final int CHECKS_MISSING = 15;

    private BondEffects() {
    }

    static StoneBond of(ServerPlayerEntity player) {
        return of(player.getEntityWorld().getServer(), player.getUuid());
    }

    static StoneBond of(MinecraftServer server, UUID player) {
        return StoneBonds.of(server).get(player);
    }

    static void bind(ServerPlayerEntity player, StoneBond.Stone stone) {
        StoneBonds.of(player.getEntityWorld().getServer()).change(player.getUuid(), bond -> {
            bond.stone = stone;
            bond.playerName = player.getNameForScoreboard();
            bond.missingFor = 0;
        });
        applyHearts(player);
    }

    static void changeStone(MinecraftServer server, UUID owner, StoneBond.Stone stone) {
        if(of(server, owner).isBoundTo(stone.id()))
            StoneBonds.of(server).change(owner, bond -> bond.stone = stone);
    }

    static void release(MinecraftServer server, UUID owner) {
        StoneBonds.of(server).change(owner, bond -> bond.stone = null);
        ServerPlayerEntity player = server.getPlayerManager().getPlayer(owner);
        if(player != null)
            applyHearts(player);
    }

    static void share(MinecraftServer server, UUID owner, UUID stone, float lost, boolean broke) {
        if(!of(server, owner).isBoundTo(stone))
            return;
        StoneBonds.of(server).change(owner, bond -> {
            bond.pain += lost * SHARE;
            bond.broke |= broke;
        });
    }

    // Dying drops the modifier and an offline player can have lost the stone, so also on join and respawn
    static void applyHearts(ServerPlayerEntity player) {
        EntityAttributeInstance maxHealth = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);
        if(of(player).hasStone())
            maxHealth.overwritePersistentModifier(new EntityAttributeModifier(MODIFIER, -HEALTH_GIVEN, EntityAttributeModifier.Operation.ADD_VALUE));
        else
            maxHealth.removeModifier(MODIFIER);
    }

    static void onJoin(ServerPlayerEntity player) {
        applyHearts(player);
        StoneBond bond = of(player);
        if(bond.hasStone() && !bond.playerName.equals(player.getNameForScoreboard()))
            StoneBonds.of(player.getEntityWorld().getServer()).change(player.getUuid(), changed -> changed.playerName = player.getNameForScoreboard());
        if(bond.pain > 0)
            player.sendMessage(WatchStone.message(bond.broke ? "broke_while_away" : "hurt_while_away"), false);
    }

    static void tick(MinecraftServer server) {
        for(ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            StoneBond bond = of(player);
            if(bond.pain > 0)
                hurt(player, bond, server.getTicks());
            if(bond.hasStone() && server.getTicks() % 20 == 0)
                checkStoneExists(player, bond);
        }
    }

    private static void hurt(ServerPlayerEntity player, StoneBond bond, int now) {
        if(!player.isAlive())
            return;
        if(player.canTakeDamage()) {
            // While a stronger hit still protects the player, this one would lift that protection
            if(now - bond.lastPulse < PULSE_TICKS || player.timeUntilRegen > 10)
                return;
            float amount = Math.min(bond.pain, player.getHealth() + player.getAbsorptionAmount() - HEALTH_LEFT);
            bond.lastPulse = now;
            // A player still loading into a world can't be hurt yet, so the pain waits
            if(amount > 0 && !player.damage(player.getEntityWorld(), player.getDamageSources().create(DAMAGE_TYPE), amount))
                return;
            if(amount > 0)
                playTo(player, SoundEvents.BLOCK_DEEPSLATE_BREAK, 1, 0.5f);
        }
        StoneBonds.of(player.getEntityWorld().getServer()).change(player.getUuid(), StoneBond::clearPain);
    }

    private static void checkStoneExists(ServerPlayerEntity player, StoneBond bond) {
        ServerWorld world = player.getEntityWorld();
        if(!canCheck(player, world, bond.stone.post()) || isThere(player, world, bond)) {
            bond.missingFor = 0;
            return;
        }
        if(++bond.missingFor < CHECKS_MISSING)
            return;
        // The game crashed after it woke and before it was saved. Gone since the start, a command took it away
        if(!bond.seenSinceStart) {
            BlockPos post = bond.stone.post().pos();
            BlockPos free = WatchStoneBlock.findRoom(world, post, pos -> WatchStoneBlock.hasRoom(world, pos));
            if(free != null) {
                WatchStoneBlock.set(world, free, WatchStonePhase.ASLEEP, bond.stone.yaw()).putBack(player.getUuid(), bond.stone);
                return;
            }
            ItemScatterer.spawn(world, post.getX(), post.getY(), post.getZ(), bond.stone.weapon());
        }
        release(world.getServer(), player.getUuid());
    }

    private static boolean canCheck(ServerPlayerEntity player, ServerWorld world, GlobalPos post) {
        return post.dimension() == world.getRegistryKey() && post.pos().isWithinDistance(player.getBlockPos(), CHECK_RANGE) && world.shouldTickEntityAt(post.pos());
    }

    private static boolean isThere(ServerPlayerEntity player, ServerWorld world, StoneBond bond) {
        BlockPos post = bond.stone.post().pos();
        WatchStoneBlockEntity statue = WatchStoneBlock.statueAt(world, post);
        boolean there = world.getEntity(bond.stone.id()) != null || statue != null && player.getUuid().equals(statue.getOwner()) && bond.stone.id().equals(statue.getBond());
        bond.seenSinceStart |= there;
        return there;
    }

    static void playTo(ServerPlayerEntity player, SoundEvent sound, float volume, float pitch) {
        player.networkHandler.sendPacket(new PlaySoundS2CPacket(Registries.SOUND_EVENT.getEntry(sound), SoundCategory.PLAYERS,
                player.getX(), player.getY(), player.getZ(), volume, pitch, player.getRandom().nextLong()));
    }
}
