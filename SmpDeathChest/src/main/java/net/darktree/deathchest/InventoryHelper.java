package net.darktree.deathchest;

import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;

import java.util.ArrayList;
import java.util.List;

@NullMarked
public class InventoryHelper {

	public record Slot(ItemStack stack, int index) {}

	private static void appendSlots(List<Slot> slots, Inventory inventory, int min, int max, boolean drop) {
		for (int i = min; i < max; i ++) {
			final ItemStack stack = inventory.getItem(i);
			final boolean add = (drop && !stack.is(SmpDeathChest.KEEP)) || (!drop && stack.is(SmpDeathChest.DROP));

			if (!stack.isEmpty() && add) {
				slots.add(new Slot(stack, i));
			}
		}
	}

	public static List<Slot> extractDroppedSlots(Inventory inventory) {
		final List<Slot> slots = new ArrayList<>();

		final int hotbarEnd = Inventory.getSelectionSize();
		final int mainEnd = inventory.getNonEquipmentItems().size();
		final int equipmentEnd = inventory.getContainerSize();

		appendSlots(slots, inventory, 0, hotbarEnd, SmpDeathChest.CONFIG.dropHotbar);
		appendSlots(slots, inventory, hotbarEnd, mainEnd, SmpDeathChest.CONFIG.dropInventory);
		appendSlots(slots, inventory, mainEnd, equipmentEnd, SmpDeathChest.CONFIG.dropEquipment);

		return slots;
	}

	public static Inventory moveDroppedSlotsIntoCopy(Inventory inventory) {
		final Inventory copy = new Inventory(inventory.player, new EntityEquipment());

		// move dropped stacks
		for (var slot : extractDroppedSlots(inventory)) {
			copy.setItem(slot.index(), slot.stack());
			inventory.setItem(slot.index(), ItemStack.EMPTY);
		}

		return copy;
	}

}
