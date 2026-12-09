package net.sevenstars.middleearth.features.npcs;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.sevenstars.middleearth.common.feature.Feature;
import net.sevenstars.middleearth.features.npcs.classes.NpcRegistry;
import net.sevenstars.middleearth.features.npcs.settlement.Residents;
import net.sevenstars.middleearth.features.npcs.wild.WildFolk;

public class Npcs implements Feature {
    @Override
    public void register() {
        Residents.register();
        WildFolk.register();
        // The schedule's tracks must exist before the server reads the timeline
        Feature.load(NpcSchedule.class);
        ServerLifecycleEvents.SERVER_STARTED.register(server -> NpcRegistry.validate(server.getRegistryManager()));
    }
}
