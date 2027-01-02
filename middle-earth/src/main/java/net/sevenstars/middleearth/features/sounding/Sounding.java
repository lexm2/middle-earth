package net.sevenstars.middleearth.features.sounding;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.sevenstars.middleearth.common.feature.Feature;
import net.sevenstars.middleearth.features.sounding.network.SoundingPacket;

public class Sounding implements Feature {
    @Override
    public void register() {
        Feature.load(SoundingItems.class);

        PayloadTypeRegistry.playS2C().register(SoundingPacket.ID, SoundingPacket.CODEC);
    }
}
