package net.sevenstars.middleearth.resources.datas.biome_events.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

import java.util.Optional;

public class BroadcastData {
    public static class Fields {
        public static final String DISTANCE = "distance";
        public static final String LANG_KEY = "lang_key";
    }

    public static final Codec<BroadcastData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.optionalFieldOf(BroadcastData.Fields.DISTANCE).forGetter(data -> data.distance),
            Identifier.CODEC.optionalFieldOf(BroadcastData.Fields.LANG_KEY).forGetter(data -> data.langKey)
    ).apply(instance, BroadcastData::new));

    private static final int DEFAULT_DISTANCE = 200;

    private final Optional<Integer> distance;
    private final Optional<Identifier> langKey;

    private BroadcastData(Optional<Integer> distance, Optional<Identifier> langKey) {
        this.distance = distance;
        this.langKey = langKey;
    }

    public static BroadcastData of(int distance, Identifier langKey) {
        return new BroadcastData(Optional.of(distance), Optional.of(langKey));
    }

    public void broadcastMessage(ServerWorld world, BlockPos pos){
        if(langKey.isEmpty())
            return;
        Text message = Text.translatable(langKey.get().toTranslationKey("biome_event"));
        for(ServerPlayerEntity player : world.getPlayers()) {
            if(pos.isWithinDistance(player.getEntityPos(), distance.orElse(DEFAULT_DISTANCE)))
                player.sendMessage(message, true);
        }
    }
}
