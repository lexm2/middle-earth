package net.sevenstars.middleearth.features.npcs.classes;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.features.npcs.classes.pools.BrigandNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.DalishNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.EreborNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.GoblinTownNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.GondorianNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.GundabadNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.IsengardNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.LorienNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.MordorNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.MoriaNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.RohirricNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.ShireNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.WildGoblinNpcClassPool;
import net.sevenstars.middleearth.features.npcs.classes.pools.WoodlandRealmNpcClassPool;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NpcRegistry {
    // Registration order, which translations follow.
    // Make sure each pool is fully populated by the time collect() reads it
    private static final List<NpcClassPool> POOLS = List.of(
            BrigandNpcClassPool.POOL,
            WildGoblinNpcClassPool.POOL,
            DalishNpcClassPool.POOL,
            GondorianNpcClassPool.POOL,
            RohirricNpcClassPool.POOL,
            ShireNpcClassPool.POOL,
            EreborNpcClassPool.POOL,
            LorienNpcClassPool.POOL,
            WoodlandRealmNpcClassPool.POOL,
            MordorNpcClassPool.POOL,
            GoblinTownNpcClassPool.POOL,
            MoriaNpcClassPool.POOL,
            GundabadNpcClassPool.POOL,
            IsengardNpcClassPool.POOL
    );

    // Every class, in registration order
    public static final Map<RegistryKey<NpcClass>, NpcClass> CLASSES = collect();

    private static Map<RegistryKey<NpcClass>, NpcClass> collect() {
        Map<RegistryKey<NpcClass>, NpcClass> all = new LinkedHashMap<>();
        for(NpcClassPool pool : POOLS) {
            pool.classes().forEach((key, npcClass) -> {
                if(all.put(key, npcClass) != null)
                    throw new IllegalStateException("NPC class " + key.getValue() + " is in two pools");
            });
        }
        return Collections.unmodifiableMap(all);
    }

    public static void bootstrap(Registerable<NpcClass> context) {
        CLASSES.forEach(context::register);
    }
}
