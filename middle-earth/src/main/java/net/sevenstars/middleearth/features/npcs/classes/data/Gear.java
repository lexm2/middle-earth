package net.sevenstars.middleearth.features.npcs.classes.data;

import com.mojang.serialization.Codec;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Util;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.dynamic.Codecs;
import net.sevenstars.middleearth.item.utils.TwoHandedItems;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Each slot draws a row from its own weighted pool, in the order the slots were added, then one of the row's stacks.
// The stacks are shared, so copy one before handing it to an npc
public record Gear(Map<EquipmentSlot, WeightedPool<List<ItemStack>>> slots) {
    // Optional codec: an empty stack is a weighted "nothing"
    public static final Codec<Gear> CODEC = Codec.unboundedMap(EquipmentSlot.CODEC, WeightedPool.createNonEmptyCodec(Codecs.nonEmptyList(ItemStack.OPTIONAL_CODEC.listOf())))
            .<Gear>xmap(Gear::new, Gear::slots);

    // No slots
    public static final Gear EMPTY = new Gear(Map.of());

    public Gear {
        slots = Collections.unmodifiableMap(new LinkedHashMap<>(slots));
    }

    // A slot the other gear lists replaces this one's, so each slot is equipped once
    public Gear replacedBy(Gear other) {
        Map<EquipmentSlot, WeightedPool<List<ItemStack>>> merged = new LinkedHashMap<>(slots);
        merged.putAll(other.slots);
        return new Gear(merged);
    }

    // The off hand stays empty next to a two-handed weapon
    public void equip(LivingEntity entity) {
        slots.forEach((slot, pool) -> {
            if(slot != EquipmentSlot.OFFHAND)
                entity.equipStack(slot, pick(pool, entity).copy());
        });
        WeightedPool<List<ItemStack>> offHand = slots.get(EquipmentSlot.OFFHAND);
        if(offHand != null && !TwoHandedItems.isTwoHanded(entity.getMainHandStack()))
            entity.equipStack(EquipmentSlot.OFFHAND, pick(offHand, entity).copy());
    }

    private static ItemStack pick(WeightedPool<List<ItemStack>> pool, LivingEntity entity) {
        return Util.getRandom(pool.get(entity.getRandom()), entity.getRandom());
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GearPool pool() {
        return new GearPool();
    }

    public static class Builder {
        private final Map<EquipmentSlot, WeightedPool<List<ItemStack>>> slots = new LinkedHashMap<>();

        private Builder() {
        }

        public Builder add(EquipmentSlot slot, ItemConvertible item, GearLook... looks) {
            return add(slot, pool().add(item, looks));
        }

        // One of the items, evenly
        public Builder anyOf(EquipmentSlot slot, ItemConvertible... items) {
            return add(slot, pool().addAll(items));
        }

        public Builder none(EquipmentSlot slot) {
            return add(slot, pool().none());
        }

        // One piece in each of the four armour slots
        public Builder armor(ItemConvertible head, ItemConvertible chest, ItemConvertible legs, ItemConvertible feet) {
            return add(EquipmentSlot.HEAD, head)
                    .add(EquipmentSlot.CHEST, chest)
                    .add(EquipmentSlot.LEGS, legs)
                    .add(EquipmentSlot.FEET, feet);
        }

        public Builder add(EquipmentSlot slot, GearPool pool) {
            if(slots.put(slot, pool.build(slot)) != null)
                throw new IllegalStateException("Gear slot " + slot.asString() + " is set twice");
            return this;
        }

        public Gear build() {
            return new Gear(slots);
        }
    }
}
