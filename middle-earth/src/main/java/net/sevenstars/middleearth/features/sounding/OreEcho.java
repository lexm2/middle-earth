package net.sevenstars.middleearth.features.sounding;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvent;
import net.sevenstars.middleearth.sound.SoundsME;
import net.sevenstars.middleearth.utils.BlockTagsME;
import org.jetbrains.annotations.Nullable;

// Rarest first
public enum OreEcho {
    // Even the simplest hammer notices that mithril is something else
    MITHRIL(BlockTagsME.MITHRIL_ORES, SoundsME.SOUNDING_MITHRIL, SoundsME.SOUNDING_STRANGE, SoundsME.SOUNDING_STRANGE),
    ADAMANT(BlockTagsME.ADAMANT_ORES, SoundsME.SOUNDING_ADAMANT, SoundsME.SOUNDING_ADAMANT),
    RUBY(BlockTagsME.RUBY_ORES, SoundsME.SOUNDING_RUBY, SoundsME.SOUNDING_GEM),
    SAPPHIRE(BlockTagsME.SAPPHIRE_ORES, SoundsME.SOUNDING_SAPPHIRE, SoundsME.SOUNDING_GEM),
    EMERALD(BlockTags.EMERALD_ORES, SoundsME.SOUNDING_EMERALD, SoundsME.SOUNDING_GEM),
    GOLD(BlockTags.GOLD_ORES, SoundsME.SOUNDING_GOLD, SoundsME.SOUNDING_PRECIOUS_METAL),
    SILVER(BlockTagsME.SILVER_ORES, SoundsME.SOUNDING_SILVER, SoundsME.SOUNDING_PRECIOUS_METAL),
    IRON(BlockTags.IRON_ORES, SoundsME.SOUNDING_IRON, SoundsME.SOUNDING_COMMON_METAL),
    LEAD(BlockTagsME.LEAD_ORES, SoundsME.SOUNDING_LEAD, SoundsME.SOUNDING_COMMON_METAL),
    TIN(BlockTagsME.TIN_ORES, SoundsME.SOUNDING_TIN, SoundsME.SOUNDING_COMMON_METAL),
    COPPER(BlockTags.COPPER_ORES, SoundsME.SOUNDING_COPPER, SoundsME.SOUNDING_COMMON_METAL),
    COAL(BlockTags.COAL_ORES, SoundsME.SOUNDING_COAL, SoundsME.SOUNDING_COAL),
    // Lapis, diamond, redstone and ores of other mods. Last, the tag holds the ones above too
    OTHER(ConventionalBlockTags.ORES, SoundsME.SOUNDING_ORE, SoundsME.SOUNDING_ORE);

    private final TagKey<Block> ores;
    private final SoundEvent sound;
    private final SoundEvent familySound;
    private final SoundEvent anyOreSound;

    OreEcho(TagKey<Block> ores, SoundEvent sound, SoundEvent familySound) {
        this(ores, sound, familySound, SoundsME.SOUNDING_ORE);
    }

    OreEcho(TagKey<Block> ores, SoundEvent sound, SoundEvent familySound, SoundEvent anyOreSound) {
        this.ores = ores;
        this.sound = sound;
        this.familySound = familySound;
        this.anyOreSound = anyOreSound;
    }

    @Nullable
    public static OreEcho of(BlockState state) {
        for (OreEcho echo : values()) {
            if (state.isIn(echo.ores))
                return echo;
        }
        return null;
    }

    public SoundEvent heardWith(Hearing hearing) {
        return switch (hearing) {
            case ANY_ORE -> anyOreSound;
            case FAMILY -> familySound;
            case EACH_ORE -> sound;
        };
    }
}
