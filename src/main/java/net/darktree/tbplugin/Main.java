package net.darktree.tbplugin;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.packet.s2c.play.PlayerListHeaderS2CPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main implements ModInitializer {

	public static final String ID = "tbplugin";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);
	private static final MotdProvider MOTD = new MotdProvider();
	private static final VisitRegistry VISITS = new VisitRegistry();
	private static final DeathHandler DEATHS = new DeathHandler();

	private static long startupTimeStamp = System.currentTimeMillis();
	private static long lastTabListUpdate = 0;

	public static Text getDescription() {
		return MOTD.pick();
	}

	private String durationToString(long seconds) {
		long minutes = seconds / 60;
		long hours = minutes / 60;
		long days = hours / 24;

		if (seconds < 60) return String.format(seconds == 1 ? "%s second" : "%s seconds", seconds);
		if (minutes < 60) return String.format(minutes == 1 ? "%s minute" : "%s minutes", minutes);
		if (hours < 24) return String.format(hours == 1 ? "%s hour" : "%s hours", hours);
		return String.format(days == 1 ? "%s day" : "%s days", days);
	}

	private Text getTickTime(MinecraftServer server) {
		int ms = (int) (server.getAverageNanosPerTick() / 1000 / 1000);
		String text = ms + "/50";

		if (ms >= 50) return Text.literal(text).formatted(Formatting.RED);
		if (ms >= 40) return Text.literal(text).formatted(Formatting.GOLD);
		if (ms >= 30) return Text.literal(text).formatted(Formatting.YELLOW);

		return Text.literal(text).formatted(Formatting.GREEN);
	}

	private String getUptimeString(long now) {
		return durationToString((now - startupTimeStamp) / 1000L);
	}

	@Override
	public void onInitialize() {
		LOGGER.info("TBPlugin loaded!");

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			long now = System.currentTimeMillis();
			long seconds = (now - lastTabListUpdate) / 1000L;

			if (seconds >= 1) {
				lastTabListUpdate = now;

				Text header = Text.literal("")
						.append(MotdProvider.NAME).append("\n")
						.append(Text.literal("Uptime: ").formatted(Formatting.GRAY)).append(getUptimeString(now)).append(Text.literal(" | ").formatted(Formatting.GRAY))
						.append(Text.literal("Mspt: ").formatted(Formatting.GRAY)).append(getTickTime(server)).append("\n");

				server.getPlayerManager().sendToAll(new PlayerListHeaderS2CPacket(header, Text.empty()));
			}
		});

		ServerPlayerEvents.JOIN.register(VISITS);
		ServerPlayerEvents.LEAVE.register(VISITS);
		ServerLivingEntityEvents.AFTER_DEATH.register(DEATHS);
	}

}
