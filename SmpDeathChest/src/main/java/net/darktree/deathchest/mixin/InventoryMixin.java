package net.darktree.deathchest.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.darktree.deathchest.SmpDeathChest;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@NullMarked
@Mixin(Inventory.class)
public class InventoryMixin {

	@WrapOperation(
			method = "dropAll",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/player/Player;createItemStackToDrop(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;"
			)
	)
	@Nullable
	ItemEntity createDropStack(Player instance, ItemStack stack, final boolean randomly, final boolean thrown, Operation<@Nullable ItemEntity> original) {
		ItemEntity drop = original.call(instance, stack, randomly, thrown);
		final boolean apply = (drop != null) && !thrown;

		if (apply && SmpDeathChest.CONFIG.extendPlayerLootLifetime) {
			drop.setExtendedLifetime();
		}

		if (apply && SmpDeathChest.CONFIG.extraPlayerLootHealth >= 0) {
			ItemEntityAccessor accessor = (ItemEntityAccessor) drop;
			accessor.setHealth(accessor.getHealth() + SmpDeathChest.CONFIG.extraPlayerLootHealth);
		}

		return drop;
	}

}
