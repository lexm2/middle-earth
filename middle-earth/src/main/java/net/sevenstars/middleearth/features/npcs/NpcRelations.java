package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.entity.EntityTypeTagsME;
import net.sevenstars.middleearth.entity.beasts.cave_troll.CaveTrollEntity;
import net.sevenstars.middleearth.resources.StateSaverAndLoader;
import net.sevenstars.middleearth.resources.datas.common.AffinityLevel;
import net.sevenstars.middleearth.resources.datas.common.DispositionType;
import net.sevenstars.middleearth.resources.datas.factions.Faction;

import java.util.Optional;

public final class NpcRelations {
    // How the npc regards the other. A grudge makes an enemy, standing decides the rest
    public static AffinityLevel regards(NpcEntity npc, Entity other) {
        // A mount is judged by its rider
        Entity rider = other.getControllingPassenger();
        Entity judged = rider != null && rider != other ? rider : other;
        if(judged == npc)
            return AffinityLevel.ALLY;
        if(standsApart(npc) || judged instanceof NpcEntity otherNpc && standsApart(otherNpc))
            return AffinityLevel.NEUTRAL;
        // The blow may have come from the mount
        long now = npc.getEntityWorld().getTime();
        if(npc.alarm().hasGrudgeAgainst(judged, now) || npc.alarm().hasGrudgeAgainst(other, now))
            return AffinityLevel.HOSTILE;
        return standing(npc, judged);
    }

    // A prisoner takes no side, nor does an npc that has no class yet (a bare summon's first tick)
    private static boolean standsApart(NpcEntity npc) {
        return npc.getIdentity().isEmpty() || npc.isPrisoner();
    }

    // By faction and kind
    private static AffinityLevel standing(NpcEntity npc, Entity other) {
        Faction own = npc.getFaction().orElseThrow();
        if(other instanceof NpcEntity otherNpc)
            return ofFaction(own, otherNpc.getFaction().orElseThrow().getId());
        if(other instanceof PlayerEntity player)
            return ofPlayer(own, player);
        return ofCreature(own, other);
    }

    // A player with no faction rewards a kill, so does an enemy of the npc's faction
    public static boolean rewards(NpcEntity npc, PlayerEntity player) {
        Faction own = npc.getFaction().orElseThrow();
        return playerFaction(player).map(faction -> ofFaction(own, faction) == AffinityLevel.HOSTILE).orElse(true);
    }

    private static Optional<Identifier> playerFaction(PlayerEntity player) {
        return Optional.ofNullable(StateSaverAndLoader.getPlayerState(player).getFaction());
    }

    private static AffinityLevel ofPlayer(Faction own, PlayerEntity player) {
        if(player.getEntityWorld().isClient() || !player.canTakeDamage())
            return AffinityLevel.NEUTRAL;
        // Good factions leave a player with no faction alone
        return playerFaction(player).map(faction -> ofFaction(own, faction))
                .orElse(own.getDisposition() == DispositionType.GOOD ? AffinityLevel.NEUTRAL : AffinityLevel.HOSTILE);
    }

    private static AffinityLevel ofFaction(Faction own, Identifier other) {
        return own.getId().equals(other) ? AffinityLevel.ALLY : own.affinityToward(other);
    }

    private static AffinityLevel ofCreature(Faction own, Entity other) {
        if(other instanceof CaveTrollEntity caveTroll && !caveTroll.isTame())
            return AffinityLevel.HOSTILE;
        EntityType<?> type = other.getType();
        if(own.isFriendlyTo(type))
            return AffinityLevel.FRIENDLY;
        // Not every monster is in the tag, so go by class too
        if(type.isIn(EntityTypeTagsME.NPC_ENEMIES) || other instanceof HostileEntity)
            return AffinityLevel.HOSTILE;
        return AffinityLevel.NEUTRAL;
    }
}
