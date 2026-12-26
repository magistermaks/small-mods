package net.darktree.deathchest.config;

import net.darktree.deathchest.SmpDeathChest;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import org.jspecify.annotations.NullMarked;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

@NullMarked
@Environment(EnvType.CLIENT)
public class DeathChestOptionsScreen extends OptionsSubScreen {

	private static final Component TEXT_YES = Component.translatable("gui.yes").setStyle( Style.EMPTY.applyFormat(ChatFormatting.GREEN));
	private static final Component TEXT_NO = Component.translatable("gui.no").setStyle(Style.EMPTY.applyFormat(ChatFormatting.RED));

	private static OptionInstance<Boolean> create(String name, Supplier<Boolean> getter, Consumer<Boolean> setter) {
		final MutableComponent description = Component.translatable("config.deathchest.option." + name + ".tooltip");

		return new OptionInstance<>(
				"config.deathchest.option." + name,
				OptionInstance.cachedConstantTooltip(description),
				(caption, value) -> value ? TEXT_YES : TEXT_NO,
				OptionInstance.BOOLEAN_VALUES,
				getter.get(),
				value -> {
					setter.accept(value);
					SmpDeathChest.CONFIG.save(); // write back to file
				}
		);
	}

	public static final OptionInstance<Boolean> EXTEND_PLAYER_LOOT_LIFETIME = create(
			"extendPlayerLootLifetime",
			() -> SmpDeathChest.CONFIG.extendPlayerLootLifetime,
			value -> SmpDeathChest.CONFIG.extendPlayerLootLifetime = value
	);

	public static final OptionInstance<Boolean> SEND_PLAYER_DEATH_POSITION = create(
			"sendExactDeathPosition",
			() -> SmpDeathChest.CONFIG.sendExactDeathPosition,
			value -> SmpDeathChest.CONFIG.sendExactDeathPosition = value
	);

	public static final OptionInstance<Boolean> ENABLE_DEATH_CHEST = create(
			"enableDeathChests",
			() -> SmpDeathChest.CONFIG.enableDeathChests,
			value -> SmpDeathChest.CONFIG.enableDeathChests = value
	);

	public static final OptionInstance<Boolean> DROP_EQUIPMENT = create(
			"dropEquipment",
			() -> SmpDeathChest.CONFIG.dropEquipment,
			value -> SmpDeathChest.CONFIG.dropEquipment = value
	);

	public static final OptionInstance<Boolean> DROP_INVENTORY = create(
			"dropInventory",
			() -> SmpDeathChest.CONFIG.dropInventory,
			value -> SmpDeathChest.CONFIG.dropInventory = value
	);

	public static final OptionInstance<Boolean> DROP_HOTBAR = create(
			"dropHotbar",
			() -> SmpDeathChest.CONFIG.dropHotbar,
			value -> SmpDeathChest.CONFIG.dropHotbar = value
	);

	public static List<OptionInstance<?>> getOptions() {
		return List.of(
				EXTEND_PLAYER_LOOT_LIFETIME,
				SEND_PLAYER_DEATH_POSITION,
				ENABLE_DEATH_CHEST,
				DROP_EQUIPMENT,
				DROP_INVENTORY,
				DROP_HOTBAR
		);
	}

	public DeathChestOptionsScreen(Screen previous) {
		super(previous, Minecraft.getInstance().options, Component.translatable("config.deathchest.title"));
	}

	@Override
	protected void addOptions() {
		if (list != null) {
			getOptions().forEach(list::addBig);
		}
	}

}
