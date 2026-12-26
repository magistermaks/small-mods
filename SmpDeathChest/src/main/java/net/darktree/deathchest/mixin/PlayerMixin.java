package net.darktree.deathchest.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.darktree.deathchest.DeathChestPlacer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.OutgoingChatMessage;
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
	private static final Component DIED = Component.translatable("message.deathchest.died");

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
			Component where = Component.translatable("message.deathchest.died", pos, chest).withColor(TextColor.GRAY);

			player.sendSystemMessage(where);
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

		InventoryAccessor accessor = (InventoryAccessor) inventory;
		Inventory copy = new Inventory((Player) (Object) this, new EntityEquipment());

		// copy inventory
		for (int i = Inventory.getSelectionSize(); i < accessor.getItems().size(); i ++) {
			copy.setItem(i, inventory.getItem(i));
			inventory.setItem(i, ItemStack.EMPTY);
		}

		// skips equipment while preserving most of the original code path
		original.call(copy);

	}

}
