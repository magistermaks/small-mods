package net.darktree.deathchest;

import net.darktree.deathchest.config.Config;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@NullMarked
public final class SmpDeathChest implements ModInitializer {

	public static final String ID = "smp_death_chest";
	public static final String NAME = "SmpDeathChest";
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
	public static final Config CONFIG = Config.readConfigFile("smp-death-chest.json");

	public static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(ID, name);
	}

	@Override
	public void onInitialize() {
		CONFIG.save();
		LOGGER.info("{} loaded!", NAME);
	}

}
