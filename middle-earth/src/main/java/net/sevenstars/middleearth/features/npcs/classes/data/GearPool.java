package net.sevenstars.middleearth.features.npcs.classes.data;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// What one gear slot can hold. A row is the stacks an item's looks make, one is picked evenly
public class GearPool {
    private static final int MAX_WEIGHT = 1000;
    private static final List<ItemStack> EMPTY_ROW = List.of(ItemStack.EMPTY);

    private final List<Weighted<List<ItemStack>>> rows = new ArrayList<>();

    GearPool() {
    }

    public GearPool add(ItemConvertible item, GearLook... looks) {
        return add(item, 1, looks);
    }

    public GearPool add(ItemConvertible item, int weight, GearLook... looks) {
        return addRow(stacksOf(item, looks), weight, "Gear row for " + item);
    }

    // One row of weight 1 for each item
    public GearPool addAll(ItemConvertible... items) {
        for(ItemConvertible item : items)
            add(item);
        return this;
    }

    // The other pool's rows, weights and all
    public GearPool include(GearPool other) {
        for(Weighted<List<ItemStack>> row : other.rows)
            addRow(row.value(), row.weight(), "Included gear row");
        return this;
    }

    // One row of weight 1 for each cape, after the other looks
    public GearPool addEach(ItemConvertible item, List<GearLook> capes, GearLook... looks) {
        for(GearLook cape : capes)
            add(item, with(looks, cape));
        return this;
    }

    // The bare item, then one row for each cape
    public GearPool addWithCapes(ItemConvertible item, List<GearLook> capes, GearLook... looks) {
        return addWithCapes(item, 1, capes, looks);
    }

    // The weight is the bare item's, caped rows weigh 1
    public GearPool addWithCapes(ItemConvertible item, int weight, List<GearLook> capes, GearLook... looks) {
        return add(item, weight, looks).addEach(item, capes, looks);
    }

    // One row for each colour, unlike GearLook.colors which shares one row between them
    public GearPool addColorRows(ItemConvertible item, List<Integer> colors, GearLook... looks) {
        return addColorRows(item, 1, colors, looks);
    }

    public GearPool addColorRows(ItemConvertible item, int weight, List<Integer> colors, GearLook... looks) {
        for(int color : colors)
            add(item, weight, with(looks, GearLook.color(color)));
        return this;
    }

    private static GearLook[] with(GearLook[] looks, GearLook extra) {
        GearLook[] all = Arrays.copyOf(looks, looks.length + 1);
        all[looks.length] = extra;
        return all;
    }

    // Empty slot
    public GearPool none() {
        return none(1);
    }

    public GearPool none(int weight) {
        return addRow(EMPTY_ROW, weight, "Empty gear row");
    }

    private static List<ItemStack> stacksOf(ItemConvertible item, GearLook[] looks) {
        List<ItemStack> stacks = List.of(new ItemStack(item));
        for(GearLook look : looks)
            stacks = stacks.stream().flatMap(stack -> look.variants(stack).stream()).toList();
        return stacks;
    }

    private GearPool addRow(List<ItemStack> stacks, int weight, String what) {
        checkWeight(weight);
        for(Weighted<List<ItemStack>> row : rows) {
            if(ItemStack.stacksEqual(row.value(), stacks))
                throw new IllegalArgumentException(what + " is written twice, give it a weight instead");
        }
        rows.add(new Weighted<>(stacks, weight));
        return this;
    }

    // A bare colour written where the weight goes
    private static void checkWeight(int weight) {
        if(weight < 1 || weight > MAX_WEIGHT)
            throw new IllegalArgumentException("Gear weight " + weight + " is out of range");
    }

    WeightedPool<List<ItemStack>> build(EquipmentSlot slot) {
        for(Weighted<List<ItemStack>> row : rows) {
            for(ItemStack stack : row.value()) {
                // Items that cannot be worn, like weapons and tools, fit any slot
                EquippableComponent equippable = stack.get(DataComponentTypes.EQUIPPABLE);
                if(equippable != null && equippable.slot() != slot)
                    throw new IllegalArgumentException(stack.getItem() + " is worn in " + equippable.slot().asString() + ", not " + slot.asString());
            }
        }
        return WeightedPool.of(rows);
    }
}
