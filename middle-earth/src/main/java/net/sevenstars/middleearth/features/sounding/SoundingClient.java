package net.sevenstars.middleearth.features.sounding;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.sevenstars.middleearth.common.feature.ClientFeature;
import net.sevenstars.middleearth.features.sounding.network.SoundingPacket;

public class SoundingClient implements ClientFeature {
    @Override
    public void registerClient() {
        ClientPlayNetworking.registerGlobalReceiver(SoundingPacket.ID, SoundingPacket::process);
    }
}
