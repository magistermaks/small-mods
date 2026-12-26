package net.darktree.deathchest.mixin;

import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@NullMarked
@Mixin(Inventory.class)
public interface InventoryAccessor {

	@Accessor("items")
	NonNullList<ItemStack> getItems();

}
