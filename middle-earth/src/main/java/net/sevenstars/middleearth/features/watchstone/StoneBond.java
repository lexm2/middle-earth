package net.sevenstars.middleearth.features.watchstone;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.GlobalPos;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

// A player's side of the bond. Changed through StoneBonds, so that it is saved
class StoneBond {
    static final Codec<StoneBond> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Stone.CODEC.optionalFieldOf("stone").forGetter(bond -> Optional.ofNullable(bond.stone)),
            Codec.STRING.optionalFieldOf("player_name", "").forGetter(bond -> bond.playerName),
            Codec.FLOAT.optionalFieldOf("pain", 0f).forGetter(bond -> bond.pain),
            Codec.BOOL.optionalFieldOf("broke", false).forGetter(bond -> bond.broke)
    ).apply(instance, StoneBond::new));

    // With all it takes to put the statue back
    record Stone(UUID id, GlobalPos post, BlockState block, StatuePose pose, ItemStack weapon, float scale, float yaw) {
        static final Codec<Stone> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Uuids.INT_STREAM_CODEC.fieldOf("id").forGetter(Stone::id),
                GlobalPos.CODEC.fieldOf("post").forGetter(Stone::post),
                BlockState.CODEC.fieldOf("block").forGetter(Stone::block),
                StatuePose.CODEC.fieldOf("pose").forGetter(Stone::pose),
                // Another mod's can be gone, and that should not cost the whole bond
                ItemStack.OPTIONAL_CODEC.lenientOptionalFieldOf("weapon", ItemStack.EMPTY).forGetter(Stone::weapon),
                Codec.FLOAT.fieldOf("scale").forGetter(Stone::scale),
                Codec.FLOAT.fieldOf("yaw").forGetter(Stone::yaw)
        ).apply(instance, Stone::new));
    }

    @Nullable
    Stone stone;
    // Teams go by name, and the player can be offline
    String playerName = "";
    float pain;
    boolean broke;
    // Not saved
    int lastPulse;
    int missingFor;
    boolean seenSinceStart;

    StoneBond() {
    }

    private StoneBond(Optional<Stone> stone, String playerName, float pain, boolean broke) {
        this.stone = stone.orElse(null);
        this.playerName = playerName;
        this.pain = pain;
        this.broke = broke;
    }

    boolean isEmpty() {
        return stone == null && pain == 0;
    }

    boolean hasStone() {
        return stone != null;
    }

    boolean isBoundTo(UUID id) {
        return stone != null && stone.id.equals(id);
    }

    // A cloned statue has the same id, but stands elsewhere
    boolean isBoundTo(UUID id, GlobalPos post) {
        return isBoundTo(id) && stone.post.equals(post);
    }

    void clearPain() {
        pain = 0;
        broke = false;
    }
}
