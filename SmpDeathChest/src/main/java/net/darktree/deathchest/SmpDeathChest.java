package net.darktree.deathchest;

import net.darktree.deathchest.config.Config;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@NullMarked
public final class SmpDeathChest implements ModInitializer {

	public static final String ID = "deathchest";
	public static final String NAME = "SmpDeathChest";
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
	public static final Config CONFIG = Config.readConfigFile("deathchest.json");

	public static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(ID, name);
	}

	public static final TagKey<Item> CHESTS = TagKey.create(Registries.ITEM, id("chests"));
	public static final TagKey<Item> KEEP = TagKey.create(Registries.ITEM, id("keep"));
	public static final TagKey<Item> DROP = TagKey.create(Registries.ITEM, id("drop"));

	@Override
	public void onInitialize() {
		CONFIG.save();
		LOGGER.info("{} loaded!", NAME);
	}

}
