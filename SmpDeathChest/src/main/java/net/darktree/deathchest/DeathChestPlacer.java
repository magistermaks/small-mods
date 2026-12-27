package net.darktree.deathchest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.List;

@NullMarked
public class DeathChestPlacer {

	public static Component getTranslated(String key, Object... args) {
		return Component.translatableWithFallback(key, Language.getInstance().getOrDefault(key), args);
	}

	private static final Component PLACED = getTranslated("message.deathchest.placed");
	private static final Component PARTIAL = getTranslated("message.deathchest.partial");
	private static final Component DISABLED = getTranslated("message.deathchest.disabled");
	private static final Component FAILED_ITEM = getTranslated("message.deathchest.failed.item");
	private static final Component FAILED_UNNECESSARY = getTranslated("message.deathchest.failed.unnecessary");
	private static final Component FAILED_PLACEMENT = getTranslated("message.deathchest.failed.placement");
	private static final Component FAILED_GENERIC = getTranslated("message.deathchest.failed.generic");

	private static final Vec3i[] OFFSETS = {
			new Vec3i(0, 0, 0),

			// cardinals
			new Vec3i( 1,  0,  0),
			new Vec3i(-1,  0,  0),
			new Vec3i( 0,  0,  1),
			new Vec3i( 0,  0, -1),

			// corners
			new Vec3i( 1,  0,  1),
			new Vec3i( 1,  0, -1),
			new Vec3i(-1,  0,  1),
			new Vec3i(-1,  0, -1),
	};

	private static final int VERTICAL_SCAN = 6;

	private static <T> T pickRandom(List<T> values) {
		int index = RandomSource.create().nextInt(values.size());
		return values.get(index);
	}

	static private class ScanResult {
		private @Nullable BlockPos pos = null;
		private int score = 0;

		@Nullable
		public BlockPos getPos() {
			return pos;
		}

		public void submit(BlockPos pos, int score) {
			if (score > this.score) {
				this.pos = pos;
				this.score = score;
			}
		}
	}

	@Nullable
	private static ItemStack findChestStack(Inventory inventory) {
		for (ItemStack stack : inventory) {
			if (stack.isEmpty()) {
				continue;
			}

			if (stack.is(SmpDeathChest.CHESTS) && stack.getItem() instanceof BlockItem item) {
				return stack;
			}
		}

		return null;
	}

	private static void scanLayer(ServerLevel level, BlockPos origin, ScanResult result) {

		if (origin.getY() < level.getMinY()) {
			origin = origin.atY(level.getMinY());
		}

		if (origin.getY() > level.getMaxY()) {
			origin = origin.atY(level.getMaxY());
		}

		for (Vec3i offset : OFFSETS) {
			BlockPos target = origin.offset(offset);

			if (!level.getWorldBorder().isWithinBounds(target) || !level.isInWorldBounds(target)) {
				continue;
			}

			BlockState state = level.getBlockState(target);
			int score = 0;

			boolean isFlowing = !state.getFluidState().isEmpty() && !state.getFluidState().isFull();

			if (state.isAir() || isFlowing) {
				score += 100;
			} else {
				if (state.is(BlockTags.REPLACEABLE)) {
					score += 50;

					if (state.getFluidState().isEmpty()) {
						score += 10;
					}
				}
			}

			result.submit(target, score);
		}
	}

	@Nullable
	private static BlockPos findChestPlacement(ServerLevel level, BlockPos origin) {
		ScanResult result = new ScanResult();

		for (int i = 0; i <= VERTICAL_SCAN; i ++) {
			scanLayer(level, origin.offset(0, +i, 0), result);
			scanLayer(level, origin.offset(0, -i, 0), result);
		}

		return result.getPos();
	}

	private static <T extends Comparable<T>> BlockState randomizeBlockProperty(BlockState state, Property<T> property) {
		if (state.hasProperty(property)) {
			return state.setValue(property, pickRandom(property.getPossibleValues()));
		}

		return state;
	}

	private static BlockState getChestPlacementState(ItemStack stack, BlockState old) {
		BlockState state = Blocks.AIR.defaultBlockState();

		if (stack.getItem() instanceof BlockItem bi) {
			state = bi.getBlock().defaultBlockState();
		}

		if (state.hasProperty(BlockStateProperties.WATERLOGGED) && old.getFluidState().is(Fluids.WATER) && old.getFluidState().isFull()) {
			state = state.setValue(BlockStateProperties.WATERLOGGED, true);
		}

		state = randomizeBlockProperty(state, BlockStateProperties.FACING);
		return state;
	}

	private static void moveItemsInto(Inventory inventory, Container container) {

		var slots = InventoryHelper.extractDroppedSlots(inventory);
		int target = 0;

		for (var slot : slots) {
			ItemStack taken = slot.stack();

			if (!taken.isEmpty()) {
				container.setItem(target, taken);
				inventory.setItem(slot.index(), ItemStack.EMPTY);

				target ++;
			}

			if (target >= container.getContainerSize()) {
				return;
			}
		}
	}

	private static Component tryPlaceDeathChest(ServerPlayer player) {
		ServerLevel level = player.level();

		if (InventoryHelper.extractDroppedSlots(player.getInventory()).isEmpty()) {
			return FAILED_UNNECESSARY;
		}

		final ItemStack stack = findChestStack(player.getInventory());
		if (stack == null) {
			return FAILED_ITEM;
		}

		final BlockPos target = findChestPlacement(level, player.getBlockPosBelowThatAffectsMyMovement());
		if (target == null) {
			return FAILED_PLACEMENT;
		}

		final BlockState old = level.getBlockState(target);
		final BlockState state = getChestPlacementState(stack, old);

		if (state.isAir()) {
			SmpDeathChest.LOGGER.error("Failed to get death chest placement state!");
			return FAILED_GENERIC;
		}

		level.setBlock(target, state, Block.UPDATE_ALL);
		stack.shrink(1);

		// move items
		if (level.getBlockEntity(target) instanceof Container container) {
			moveItemsInto(player.getInventory(), container);
		} else {
			SmpDeathChest.LOGGER.error("The BlockEntity of placed chest is not a container!");
			return FAILED_GENERIC;
		}

		// in the default configuration, on vanilla, this will not happen
		if (!InventoryHelper.extractDroppedSlots(player.getInventory()).isEmpty()) {
			return PARTIAL;
		}

		return PLACED;
	}

	public static Component tryGenerate(ServerPlayer player) {
		if (!SmpDeathChest.CONFIG.enableDeathChests) {
			return DISABLED;
		}

		try {
			return tryPlaceDeathChest(player);
		} catch (Exception e) {
			SmpDeathChest.LOGGER.error("Failed to place death chest", e);
			return FAILED_GENERIC;
		}
	}

}
