package net.sevenstars.middleearth.features.npcs.classes.data;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.collection.WeightedPool;

import java.util.ArrayList;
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
        checkWeight(weight);
        List<ItemStack> stacks = List.of(new ItemStack(item));
        for(GearLook look : looks)
            stacks = stacks.stream().flatMap(stack -> look.variants(stack).stream()).toList();
        for(Weighted<List<ItemStack>> row : rows) {
            if(ItemStack.stacksEqual(row.value(), stacks))
                throw new IllegalArgumentException("Gear row for " + item + " is written twice, give it a weight instead");
        }
        rows.add(new Weighted<>(stacks, weight));
        return this;
    }

    // Empty slot
    public GearPool none() {
        return none(1);
    }

    public GearPool none(int weight) {
        checkWeight(weight);
        for(Weighted<List<ItemStack>> row : rows) {
            if(ItemStack.stacksEqual(row.value(), EMPTY_ROW))
                throw new IllegalArgumentException("Empty gear row is written twice, give it a weight instead");
        }
        rows.add(new Weighted<>(EMPTY_ROW, weight));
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
