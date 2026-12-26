package net.darktree.deathchest.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.darktree.deathchest.DeathChestPlacer;
import net.darktree.deathchest.InventoryHelper;
import net.darktree.deathchest.SmpDeathChest;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

@Debug(export = true)
@NullMarked
@Mixin(Player.class)
public abstract class PlayerMixin {

	@Unique
	private Component getDeathMessage(Component pos) {
		if (SmpDeathChest.CONFIG.sendExactDeathPosition) {
			return Component.translatable("message.deathchest.died", pos);
		}

		return Component.empty();
	}

	@Inject(
			method = "dropEquipment",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/player/Inventory;dropAll()V"
			)
	)
	void beforeDropFinalLoot(ServerLevel level, CallbackInfo ci) {
		Player self = (Player) (Object) this;

		if (self instanceof ServerPlayer player) {
			String xyz = player.getBlockPosBelowThatAffectsMyMovement().above().toShortString();
			Component pos = Component.literal(xyz).withColor(TextColor.GOLD);

			Component chest = DeathChestPlacer.tryGenerate(player);
			Component where = getDeathMessage(pos);
			Component merged = Component.empty().append(where).append(chest).withColor(TextColor.GRAY);

			if (!merged.getString().isEmpty()) {
				player.sendSystemMessage(merged);
			}
		}
	}

	@WrapOperation(
			method = "dropEquipment",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/player/Inventory;dropAll()V"
			)
	)
	void wrapDropAll(Inventory inventory, Operation<Void> original) {

		final var slots = InventoryHelper.extractDroppedSlots(inventory);
		final Inventory copy = new Inventory((Player) (Object) this, new EntityEquipment());

		// move dropped stacks
		for (var slot : slots) {
			copy.setItem(slot.index(), slot.stack());
			inventory.setItem(slot.index(), ItemStack.EMPTY);
		}

		// skips equipment while preserving most of the original code path
		original.call(copy);

	}

}
