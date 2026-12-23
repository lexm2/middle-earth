package net.sevenstars.middleearth.resources.datas.races;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.sevenstars.middleearth.resources.datas.common.RaceType;
import net.sevenstars.middleearth.resources.datas.attributes.AttributeRoll;
import net.sevenstars.middleearth.resources.persistent_datas.PlayerDataService;

public class RaceUtil {

    public static void updateRace(PlayerEntity player, Race race, boolean shouldHeal){
        reset(player);

        // [SET]
        if(race != null){
            PlayerDataService.setRace(player, player.getEntityWorld(), race.getId());
        }

        if(shouldHeal)
            player.heal(player.getMaxHealth());
    }


    public static RaceType getRaceType(PlayerEntity player){
        Race race = PlayerDataService.getPlayerRace(player, player.getEntityWorld());
        if(race != null)
            return race.getRaceType();
        else
            return null;
    }

    public static void initializeRace(ServerPlayerEntity player) {
        Race race = PlayerDataService.getPlayerRace(player, player.getEntityWorld());
        updateRace(player, race, false);
    }

    public static void reset(PlayerEntity player) {
        AttributeRoll.reverse(player);
    }
}
