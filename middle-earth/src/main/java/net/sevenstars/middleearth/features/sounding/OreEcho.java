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

public enum OreEcho {
    COAL(BlockTags.COAL_ORES, SoundsME.SOUNDING_COAL, SoundsME.SOUNDING_COAL),
    LEAD(BlockTagsME.LEAD_ORES, SoundsME.SOUNDING_LEAD, SoundsME.SOUNDING_COMMON_METAL),
    IRON(BlockTags.IRON_ORES, SoundsME.SOUNDING_IRON, SoundsME.SOUNDING_COMMON_METAL),
    COPPER(BlockTags.COPPER_ORES, SoundsME.SOUNDING_COPPER, SoundsME.SOUNDING_COMMON_METAL),
    TIN(BlockTagsME.TIN_ORES, SoundsME.SOUNDING_TIN, SoundsME.SOUNDING_COMMON_METAL),
    GOLD(BlockTags.GOLD_ORES, SoundsME.SOUNDING_GOLD, SoundsME.SOUNDING_PRECIOUS_METAL),
    SILVER(BlockTagsME.SILVER_ORES, SoundsME.SOUNDING_SILVER, SoundsME.SOUNDING_PRECIOUS_METAL),
    EMERALD(BlockTags.EMERALD_ORES, SoundsME.SOUNDING_EMERALD, SoundsME.SOUNDING_GEM),
    RUBY(BlockTagsME.RUBY_ORES, SoundsME.SOUNDING_RUBY, SoundsME.SOUNDING_GEM),
    SAPPHIRE(BlockTagsME.SAPPHIRE_ORES, SoundsME.SOUNDING_SAPPHIRE, SoundsME.SOUNDING_GEM),
    ADAMANT(BlockTagsME.ADAMANT_ORES, SoundsME.SOUNDING_ADAMANT, SoundsME.SOUNDING_ADAMANT),
    // Even the simplest hammer notices that mithril is something else
    MITHRIL(BlockTagsME.MITHRIL_ORES, SoundsME.SOUNDING_MITHRIL, SoundsME.SOUNDING_STRANGE, SoundsME.SOUNDING_STRANGE);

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
    public static SoundEvent getSound(BlockState state, Hearing hearing) {
        for (OreEcho echo : values()) {
            if (state.isIn(echo.ores))
                return echo.heardWith(hearing);
        }
        // Lapis, diamond, redstone and ores of other mods
        return state.isIn(ConventionalBlockTags.ORES) ? SoundsME.SOUNDING_ORE : null;
    }

    private SoundEvent heardWith(Hearing hearing) {
        return switch (hearing) {
            case ANY_ORE -> anyOreSound;
            case FAMILY -> familySound;
            case EACH_ORE -> sound;
        };
    }
}
