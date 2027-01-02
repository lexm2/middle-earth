package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// The held touch that passes hearts into the stone, or takes them back
class HeartRitual {
    // The client repeats a held use every 4 ticks
    static final int LET_GO_TICKS = 10;
    private static final int TAKING_TICKS = 60;
    private static final int FIRST_BEAT = 8;
    private static final int SLOWER_BY = 3;
    // Any slower and a fed player heals faster than it drains
    private static final int SLOWEST_BEAT = 14;
    private static final float HEART = 2;
    private static final float HEALTH_LEFT = 1;

    // Not ticked by the stone, it can be broken or unloaded halfway
    private static final Map<UUID, HeartRitual> HELD = new HashMap<>();

    private final WatchStoneBlockEntity stone;
    private final ServerPlayerEntity player;
    private final WatchStonePhase phase;
    // It stays until the hand lets go, or holding on after the giving would take it all back
    private boolean over;
    private int age;
    private int lastTouch;
    private int nextBeat = FIRST_BEAT;
    private int beats;
    private float drained;
    private float lastHealth;
    private int lastHurtTime;

    private HeartRitual(WatchStoneBlockEntity stone, ServerPlayerEntity player) {
        this.stone = stone;
        this.player = player;
        phase = stone.getPhase();
        lastHealth = player.getHealth();
        lastHurtTime = player.hurtTime;
    }

    static void touch(WatchStoneBlockEntity stone, ServerPlayerEntity player, boolean isNewTap) {
        HeartRitual held = HELD.get(player.getUuid());
        if(held != null && held.stone == stone && held.player == player) {
            held.lastTouch = held.age;
            return;
        }
        // Still holding on after it gave the statue a weapon
        if(!isNewTap)
            return;
        if(held != null)
            held.cancel();
        HeartRitual ritual = new HeartRitual(stone, player);
        String refusal = refusal(stone, player);
        if(refusal != null) {
            WatchStone.tell(player, refusal);
            ritual.over = true;
        }
        HELD.put(player.getUuid(), ritual);
    }

    @Nullable
    private static String refusal(WatchStoneBlockEntity stone, ServerPlayerEntity player) {
        if(stone.getPhase().hasHearts())
            return player.getUuid().equals(stone.getOwner()) ? null : "not_yours";
        if(BondEffects.of(player).hasStone())
            return "has_stone";
        if(player.getEntityWorld().getDimension().hasFixedTime())
            return "never_night";
        if(!player.getEntityWorld().isNight())
            return "not_night";
        return player.getHealth() < player.getMaxHealth() ? "not_whole" : null;
    }

    static void tickAll() {
        HELD.values().removeIf(ritual -> !ritual.tick());
    }

    // Before the player is saved
    static void onLeave(ServerPlayerEntity player) {
        HeartRitual held = HELD.remove(player.getUuid());
        if(held != null)
            held.cancel();
    }

    static void cancelAll() {
        HELD.values().forEach(HeartRitual::cancel);
        HELD.clear();
    }

    private void cancel() {
        if(!over && player.isAlive())
            player.heal(drained);
        over = true;
    }

    // False once the hand is gone
    private boolean tick() {
        age++;
        if(!player.isAlive() || player.isRemoved())
            return false;
        boolean letGo = age - lastTouch > LET_GO_TICKS;
        if(letGo || wasHit() || stone.isRemoved() || stone.getPhase() != phase)
            cancel();
        if(!over)
            beat();
        lastHealth = player.getHealth();
        lastHurtTime = player.hurtTime;
        return !letGo;
    }

    // Golden hearts can take all of it
    private boolean wasHit() {
        return player.getHealth() < lastHealth || player.hurtTime > lastHurtTime;
    }

    private void beat() {
        if(phase.hasHearts())
            take();
        else if(age >= nextBeat)
            give();
    }

    private void give() {
        float after = Math.max(HEALTH_LEFT, player.getHealth() - HEART);
        drained += player.getHealth() - after;
        player.setHealth(after);
        beats++;
        nextBeat = age + Math.min(SLOWEST_BEAT, FIRST_BEAT + SLOWER_BY * beats);
        BondEffects.playTo(player, SoundEvents.ENTITY_WARDEN_HEARTBEAT, 1 + beats * 0.2f, 1);
        if(after > HEALTH_LEFT)
            return;
        over = true;
        stone.receiveHearts(player);
    }

    private void take() {
        if(age % 20 == 0)
            BondEffects.playTo(player, SoundEvents.ENTITY_WARDEN_HEARTBEAT, 1, 1);
        if(age < TAKING_TICKS)
            return;
        over = true;
        stone.returnHearts();
    }
}
