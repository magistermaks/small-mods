package net.darktree.deathchest.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class PlayerMixin {

	@WrapOperation(
			method = "dropEquipment",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/player/Inventory;dropAll()V"
			)
	)
	void wrapDropAll(Inventory inventory, Operation<Void> original) {

		InventoryAccessor accessor = (InventoryAccessor) inventory;
		Inventory copy = new Inventory((Player) (Object) this, new EntityEquipment());

		// copy inventory
		for (int i = 0; i < accessor.getItems().size(); ++i) {
			copy.setItem(i, inventory.getItem(i));
			inventory.setItem(i, ItemStack.EMPTY);
		}

		// skips equipment while preserving most of the original code path
		original.call(copy);


	}

}
