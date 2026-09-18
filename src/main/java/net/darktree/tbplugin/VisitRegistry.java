package net.darktree.tbplugin;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.*;

public class VisitRegistry implements ServerPlayerEvents.Join, ServerPlayerEvents.Leave {

	private final Map<UUID, PlayerVisit> visits = new HashMap<>();

	private PlayerVisit getVisit(ServerPlayerEntity player) {
		return visits.computeIfAbsent(player.getUuid(), uuid -> new PlayerVisit(player.getNameForScoreboard()));
	}

	@Override
	public void onJoin(ServerPlayerEntity player) {
		UUID self = player.getUuid();
		MinecraftServer server = player.getEntityWorld().getServer();

		// if we are not on the server for the first time
		if (visits.containsKey(self) && server != null) {
			final long lastVisitTime = visits.get(self).end;
			final PlayerManager manager = server.getPlayerManager();

			// get list of players that logged after we left
			List<String> players = visits.entrySet().stream()
					.filter(entry -> !entry.getKey().equals(self))
					.filter(entry -> entry.getValue().start > lastVisitTime)
					.filter(entry -> manager.getPlayer(entry.getKey()) == null)
					.map(Map.Entry::getKey)
					.map(uuid -> visits.get(uuid).name)
					.toList();

			// only send the message if there is something to tell
			if (!players.isEmpty()) {
				MutableText enumeration = Text.literal("Since your last visit ");
				int lastPlayerIndex = players.size() - 1;

				// we need indexes to NOT append the ',' after the last entry
				for (int i = 0; i <= lastPlayerIndex; i ++) {
					enumeration.append(Text.literal(players.get(i)).formatted(Formatting.GOLD));

					if (i != lastPlayerIndex) {
						enumeration.append(", ");
					}
				}

				enumeration.append(" have been seen online.");
				player.sendMessage(enumeration);
			}
		}

		getVisit(player).join();
	}

	@Override
	public void onLeave(ServerPlayerEntity player) {
		getVisit(player).leave();
	}

}
