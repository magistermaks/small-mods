package net.darktree.deathchest;

import net.darktree.deathchest.mixin.InventoryAccessor;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;

import java.util.ArrayList;
import java.util.List;

@NullMarked
public class InventoryHelper {

	public record Slot(ItemStack stack, int index) {}

	public static List<Slot> extractDroppedSlots(Inventory inventory) {
		final List<Slot> slots = new ArrayList<>();
		final InventoryAccessor accessor = (InventoryAccessor) inventory;

		for (int i = Inventory.getSelectionSize(); i < accessor.getItems().size(); i ++) {
			final ItemStack stack = inventory.getItem(i);

			if (!stack.isEmpty()) {
				slots.add(new Slot(stack, i));
			}
		}

		return slots;
	}

}
