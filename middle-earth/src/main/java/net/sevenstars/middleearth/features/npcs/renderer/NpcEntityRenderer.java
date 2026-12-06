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
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.EquipmentModelData;
import net.minecraft.client.texture.SpriteAtlasTexture;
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
import net.sevenstars.middleearth.registries.AtlasesME;
import net.sevenstars.middleearth.utils.ItemTagsME;

import java.util.Map;
import java.util.WeakHashMap;

@Environment(EnvType.CLIENT)
public class NpcEntityRenderer extends BipedEntityRenderer<NpcEntity, NpcEntityRenderState, BipedEntityModel<NpcEntityRenderState>> {
    // Emissive eyes show at or below this light level
    private static final int EMISSIVE_EYES_LIGHT = 8;
    // In ticks
    private static final int BLINK_INTERVAL = 80;
    private static final int BLINK_DURATION = 3;

    // The sprite ids of a texture set, made once and not for every frame
    private final Map<NpcTextureData, Map<NpcRenderedPart, Identifier>> sprites = new WeakHashMap<>();

    public NpcEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new BipedEntityModel<>(context.getPart(EntityModelLayers.PLAYER)), 0.5f);
        features.removeIf(feature -> feature instanceof HeadFeatureRenderer || feature instanceof ElytraFeatureRenderer);
        SpriteAtlasTexture atlas = context.getSpriteAtlasTexture(AtlasesME.CHARACTER_TEXTURES);
        // Drawn in the order given, over one another
        features.addFirst(new NpcPartFeatureRenderer(this, atlas, getModel(), state -> true,
                NpcRenderedPart.BODY, NpcRenderedPart.HEAD, NpcRenderedPart.EYE, NpcRenderedPart.EYEBROW, NpcRenderedPart.SCAR, NpcRenderedPart.BEARD,
                NpcRenderedPart.CLOTHING_BASE, NpcRenderedPart.CLOTHING_OVER, NpcRenderedPart.CLOTHING_EXTRA, NpcRenderedPart.HAIR, NpcRenderedPart.EYE_EMISSIVE));
        EquipmentModelData<BipedEntityModel<NpcEntityRenderState>> armor = EquipmentModelData.mapToEntityModel(
                EntityModelLayers.PLAYER_EQUIPMENT, context.getEntityModels(), BipedEntityModel::new);
        addFeature(new ArmorFeatureRenderer<>(this, armor, armor, context.getEquipmentRenderer()));
        addFeature(new NpcPartFeatureRenderer(this, atlas, partModel(context, EntityModelLayersME.NPC_HAIR), state -> state.detailed && state.canShowHair, NpcRenderedPart.HAIR_ADDON));
        addFeature(new NpcPartFeatureRenderer(this, atlas, partModel(context, EntityModelLayersME.NPC_HAIR), state -> state.detailed && state.canShowBeard, NpcRenderedPart.BEARD_ADDON));
        addFeature(new NpcPartFeatureRenderer(this, atlas, partModel(context, EntityModelLayersME.NPC_EAR), state -> state.detailed && state.canShowEars, NpcRenderedPart.EAR));
        addFeature(new NpcPartFeatureRenderer(this, atlas, partModel(context, EntityModelLayersME.NPC_NOSE), state -> state.detailed, NpcRenderedPart.NOSE));
        addFeature(new NpcPartFeatureRenderer(this, atlas, partModel(context, EntityModelLayersME.NPC_FEET), state -> state.detailed && state.canShowFeet, NpcRenderedPart.FEET));
    }

    private static BipedEntityModel<NpcEntityRenderState> partModel(EntityRendererFactory.Context context, EntityModelLayer layer) {
        return new BipedEntityModel<>(context.getPart(layer));
    }

    @Override
    public NpcEntityRenderState createRenderState() {
        return new NpcEntityRenderState();
    }

    @Override
    public void updateRenderState(NpcEntity npc, NpcEntityRenderState state, float tickDelta) {
        super.updateRenderState(npc, state, tickDelta);
        NpcTextureData textures = npc.getTextures().orElse(null);
        state.sprites = textures == null ? Map.of() : sprites.computeIfAbsent(textures, NpcTextureData::sprites);
        state.simplified = ClientConfigME.ENABLE_SIMPLIFIED_CHARACTER_RENDERING && state.sprites.containsKey(NpcRenderedPart.SIMPLIFIED_SKIN);
        state.emissiveEyes = textures != null && textures.emissiveEyes() && npc.getEntityWorld().getLightLevel(npc.getBlockPos()) <= EMISSIVE_EYES_LIGHT;
        state.blinking = npc.age % BLINK_INTERVAL >= BLINK_INTERVAL - BLINK_DURATION;
        state.detailed = state.within(ClientConfigME.LOD_NPC_FEATURES_DISTANCE);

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
