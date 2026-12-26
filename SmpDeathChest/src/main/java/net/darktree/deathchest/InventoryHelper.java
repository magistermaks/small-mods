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

	private static void appendSlots(List<Slot> slots, Inventory inventory, int min, int max) {
		for (int i = min; i < max; i ++) {
			final ItemStack stack = inventory.getItem(i);

			if (!stack.isEmpty()) {
				slots.add(new Slot(stack, i));
			}
		}
	}

	public static List<Slot> extractDroppedSlots(Inventory inventory) {
		final List<Slot> slots = new ArrayList<>();

		final int hotbarEnd = Inventory.getSelectionSize();
		final int mainEnd = inventory.getNonEquipmentItems().size();
		final int equipmentEnd = inventory.getContainerSize();

		if (SmpDeathChest.CONFIG.dropHotbar) {
			appendSlots(slots, inventory, 0, hotbarEnd);
		}

		if (SmpDeathChest.CONFIG.dropInventory) {
			appendSlots(slots, inventory, hotbarEnd, mainEnd);
		}

		if (SmpDeathChest.CONFIG.dropEquipment) {
			appendSlots(slots, inventory, mainEnd, equipmentEnd);
		}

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
