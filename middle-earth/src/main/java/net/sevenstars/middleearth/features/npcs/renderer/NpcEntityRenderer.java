package net.sevenstars.middleearth.features.npcs.renderer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.feature.ElytraFeatureRenderer;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.EquipmentModelData;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.config.ClientConfigME;
import net.sevenstars.middleearth.entity.EntityModelLayersME;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.NpcRenderedPart;
import net.sevenstars.middleearth.features.npcs.NpcTextureData;
import net.sevenstars.middleearth.item.DataComponentTypesME;
import net.sevenstars.middleearth.utils.ItemTagsME;

import java.util.Map;

@Environment(EnvType.CLIENT)
public class NpcEntityRenderer extends BipedEntityRenderer<NpcEntity, NpcEntityRenderState, BipedEntityModel<NpcEntityRenderState>> {
    // Emissive eyes show at or below this light level
    private static final int EMISSIVE_EYES_LIGHT = 8;
    // In ticks
    private static final int BLINK_INTERVAL = 80;
    private static final int BLINK_DURATION = 3;

    public NpcEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new BipedEntityModel<>(context.getPart(EntityModelLayers.PLAYER)), 0.5f);
        features.removeIf(feature -> feature instanceof HeadFeatureRenderer || feature instanceof ElytraFeatureRenderer);
        features.addFirst(new NpcBodyFeatureRenderer(this));
        EquipmentModelData<BipedEntityModel<NpcEntityRenderState>> armor = EquipmentModelData.mapToEntityModel(
                EntityModelLayers.PLAYER_EQUIPMENT, context.getEntityModels(), BipedEntityModel::new);
        addFeature(new ArmorFeatureRenderer<>(this, armor, armor, context.getEquipmentRenderer()));
        addFeature(new NpcPartFeatureRenderer(this, context.getEntityModels(), EntityModelLayersME.NPC_HAIR, NpcRenderedPart.HAIR_ADDON, state -> state.canShowHair));
        addFeature(new NpcPartFeatureRenderer(this, context.getEntityModels(), EntityModelLayersME.NPC_HAIR, NpcRenderedPart.BEARD_ADDON, state -> state.canShowBeard));
        addFeature(new NpcPartFeatureRenderer(this, context.getEntityModels(), EntityModelLayersME.NPC_EAR, NpcRenderedPart.EAR, state -> state.canShowEars));
        addFeature(new NpcPartFeatureRenderer(this, context.getEntityModels(), EntityModelLayersME.NPC_NOSE, NpcRenderedPart.NOSE, state -> true));
        addFeature(new NpcPartFeatureRenderer(this, context.getEntityModels(), EntityModelLayersME.NPC_FEET, NpcRenderedPart.FEET, state -> state.canShowFeet));
    }

    @Override
    public NpcEntityRenderState createRenderState() {
        return new NpcEntityRenderState();
    }

    @Override
    public void updateRenderState(NpcEntity npc, NpcEntityRenderState state, float tickDelta) {
        super.updateRenderState(npc, state, tickDelta);
        NpcTextureData textures = npc.getTextures().orElse(null);
        state.parts = textures == null ? Map.of() : textures.parts();
        state.simplified = ClientConfigME.ENABLE_SIMPLIFIED_CHARACTER_RENDERING && state.parts.containsKey(NpcRenderedPart.SIMPLIFIED_SKIN);
        state.emissiveEyes = textures != null && textures.emissiveEyes() && npc.getEntityWorld().getLightLevel(npc.getBlockPos()) <= EMISSIVE_EYES_LIGHT;
        state.blinking = npc.age % BLINK_INTERVAL >= BLINK_INTERVAL - BLINK_DURATION;

        ItemStack helmet = npc.getEquippedStack(EquipmentSlot.HEAD);
        var attachment = helmet.get(DataComponentTypesME.HELMET_ATTACHMENT_DATA);
        boolean hoodDown = attachment == null || attachment.down();
        state.canShowEars = helmet.isEmpty() || helmet.isIn(ItemTagsME.CHARACTER_HELMET_SHOW_EARS) && hoodDown;
        state.canShowHair = helmet.isEmpty() || !helmet.isIn(ItemTagsME.CHARACTER_HELMET_HIDE_HAIR) && hoodDown;
        state.canShowBeard = helmet.isEmpty() || !helmet.isIn(ItemTagsME.CHARACTER_HELMET_HIDE_BEARD);
        state.canShowFeet = npc.getEquippedStack(EquipmentSlot.FEET).isEmpty();

        // armour and held items are skipped past this distance
        if(!state.within(ClientConfigME.LOD_NPC_ARMOR_DISTANCE)) {
            state.equippedHeadStack = ItemStack.EMPTY;
            state.equippedChestStack = ItemStack.EMPTY;
            state.equippedLegsStack = ItemStack.EMPTY;
            state.equippedFeetStack = ItemStack.EMPTY;
            state.leftHandItemState.clear();
            state.rightHandItemState.clear();
        }
    }

    @Override
    protected BipedEntityModel.ArmPose getArmPose(NpcEntity npc, Arm arm) {
        BipedEntityModel.ArmPose pose = super.getArmPose(npc, arm);
        return pose == BipedEntityModel.ArmPose.EMPTY && !npc.getStackInArm(arm).isEmpty() ? BipedEntityModel.ArmPose.ITEM : pose;
    }

    // Lower by half a block on a mount
    @Override
    protected void setupTransforms(NpcEntityRenderState state, MatrixStack matrices, float bodyYaw, float baseHeight) {
        if(state.hasVehicle && !state.isInPose(EntityPose.SLEEPING))
            matrices.translate(0, -0.5f / baseHeight, 0);
        super.setupTransforms(state, matrices, bodyYaw, baseHeight);
    }

    // The body is drawn by its feature, from the atlas
    @Override
    protected RenderLayer getRenderLayer(NpcEntityRenderState state, boolean showBody, boolean translucent, boolean showOutline) {
        return null;
    }

    // Everything is drawn from the atlas, never from a single texture
    @Override
    public Identifier getTexture(NpcEntityRenderState state) {
        return null;
    }
}
