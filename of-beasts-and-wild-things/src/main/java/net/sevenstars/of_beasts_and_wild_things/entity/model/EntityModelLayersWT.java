package net.sevenstars.of_beasts_and_wild_things.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.ModelTransformer;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;
import net.sevenstars.of_beasts_and_wild_things.entity.deer.DeerEntityModel;
import net.sevenstars.of_beasts_and_wild_things.entity.heron.HeronModel;
import net.sevenstars.of_beasts_and_wild_things.entity.pheasant.PheasantEntityModel;
import net.sevenstars.of_beasts_and_wild_things.entity.raven.RavenModel;
import net.sevenstars.of_beasts_and_wild_things.entity.raven.ThrushModel;
import net.sevenstars.of_beasts_and_wild_things.entity.snail.SnailEntityModel;
import net.sevenstars.of_beasts_and_wild_things.entity.swan.SwanAdultModel;
import net.sevenstars.of_beasts_and_wild_things.entity.swan.SwanBabyModel;
import net.sevenstars.of_beasts_and_wild_things.entity.waterfowl.DuckModel;
import net.sevenstars.of_beasts_and_wild_things.entity.waterfowl.GooseModel;

@Environment(value= EnvType.CLIENT)
public class EntityModelLayersWT {
    public static final EntityModelLayer SNAIL = EntityModelLayersWT.registerEntityModelLayer("snail", SnailEntityModel.getTexturedModelData());
    public static final EntityModelLayer PHEASANT = EntityModelLayersWT.registerEntityModelLayer("pheasant", PheasantEntityModel.getTexturedModelData());
    public static final EntityModelLayer SWAN = EntityModelLayersWT.registerEntityModelLayer("swan", SwanAdultModel.getTexturedModelData());
    public static final EntityModelLayer SWAN_BABY = EntityModelLayersWT.registerEntityModelLayer("swan_baby", SwanBabyModel.getTexturedModelData());
    public static final EntityModelLayer DEER = EntityModelLayersWT.registerEntityModelLayer("deer", DeerEntityModel.getTexturedModelData());
    public static final EntityModelLayer DUCK = EntityModelLayersWT.registerEntityModelLayer("duck", DuckModel.getTexturedModelData());
    public static final EntityModelLayer GOOSE = EntityModelLayersWT.registerEntityModelLayer("goose", GooseModel.getTexturedModelData());
    public static final EntityModelLayer RAVEN = EntityModelLayersWT.registerEntityModelLayer("raven", RavenModel.getTexturedModelData());
    public static final EntityModelLayer THRUSH = EntityModelLayersWT.registerEntityModelLayer("thrush", ThrushModel.getTexturedModelData());
    public static final EntityModelLayer HERON = EntityModelLayersWT.registerEntityModelLayer("heron", HeronModel.getTexturedModelData().transform(ModelTransformer.scaling(0.9F)));

    private static EntityModelLayer registerEntityModelLayer(String registryName, TexturedModelData modelData) {
        EntityModelLayer entityModelLayer = new EntityModelLayer(OfBeastsAndWildThings.id(registryName), "main");
        EntityModelLayerRegistry.registerModelLayer(entityModelLayer, () -> modelData);
        return entityModelLayer;
    }

    public static void register() {
        OfBeastsAndWildThings.logRegistryMsg("Entity Model Layers");
    }
}
