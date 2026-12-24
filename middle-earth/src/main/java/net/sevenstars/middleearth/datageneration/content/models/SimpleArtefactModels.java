package net.sevenstars.middleearth.datageneration.content.models;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.sevenstars.middleearth.item.items.weapons.artefacts.ArtefactGlow;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class SimpleArtefactModels {

    public record Artefact(Item artefact, boolean dualModel, @Nullable ArtefactGlow glow) {}

    public static List<Artefact> artefacts = new ArrayList<>(){

    };

}
