package net.sevenstars.middleearth.registries;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Identifier;
import net.sevenstars.api.registries.AtlasRegistryiesAPI;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.client.TexturedRenderLayersME;

/**
 * Middle-earth mod atlases<br>
 */
public class AtlasesME {
    public static final Identifier CHARACTER_TEXTURES = MiddleEarth.id("character_textures");

    public static Identifier getAtlasPath(Identifier atlasIdentifier) {
        return MiddleEarth.idFilePath("textures", "atlas", String.format("%s.png", atlasIdentifier.getPath()));
    }

    @Environment(EnvType.CLIENT)
    public static SpriteAtlasTexture getAtlasFromPath(Identifier atlasPath){
        MinecraftClient client = MinecraftClient.getInstance();
        return (SpriteAtlasTexture) client.getTextureManager().getTexture(atlasPath);
    }

    public static void registerAtlas(){
        AtlasRegistryiesAPI.injectAtlas(TexturedRenderLayersME.CHARACTER_ATLAS_TEXTURES, CHARACTER_TEXTURES);
        AtlasRegistryiesAPI.injectAtlas(MiddleEarth.id("sprites"), MiddleEarth.id("sprites"));
    }
}
