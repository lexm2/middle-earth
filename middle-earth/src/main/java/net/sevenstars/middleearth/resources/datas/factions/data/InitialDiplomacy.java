package net.sevenstars.middleearth.resources.datas.factions.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.resources.datas.common.AffinityLevel;

public record InitialDiplomacy(Identifier faction, AffinityLevel affinity) {

    public static final Codec<InitialDiplomacy> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        Codec.STRING.fieldOf("faction").forGetter(diplomacy -> diplomacy.faction().toString()),
        Codec.STRING.fieldOf("affinity").forGetter(diplomacy -> diplomacy.affinity().toString())
    ).apply(instance, (faction, affinity) -> new InitialDiplomacy(MiddleEarth.ofId(faction), AffinityLevel.valueOf(affinity))));
}
