package net.darktree.tbplugin;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import java.util.*;

public class VisitRegistry implements ServerPlayerEvents.Join, ServerPlayerEvents.Leave {

	private final Map<UUID, PlayerVisit> visits = new HashMap<>();

	private PlayerVisit getVisit(ServerPlayer player) {
		return visits.computeIfAbsent(player.getUUID(), uuid -> new PlayerVisit(player.getScoreboardName()));
	}

	@Override
	public void onJoin(ServerPlayer player) {
		UUID self = player.getUUID();
		MinecraftServer server = player.level().getServer();

		// if we are not on the server for the first time
		if (visits.containsKey(self) && server != null) {
			final long lastVisitTime = visits.get(self).end;
			final PlayerList manager = server.getPlayerList();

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
				MutableComponent enumeration = Component.literal("Since your last visit ");
				int lastPlayerIndex = players.size() - 1;

				// we need indexes to NOT append the ',' after the last entry
				for (int i = 0; i <= lastPlayerIndex; i ++) {
					enumeration.append(Component.literal(players.get(i)).withStyle(ChatFormatting.GOLD));

					if (i != lastPlayerIndex) {
						enumeration.append(", ");
					}
				}

				enumeration.append(" have been seen online.");
				player.sendSystemMessage(enumeration);
			}
		}

		getVisit(player).join();
	}

	@Override
	public void onLeave(ServerPlayer player) {
		getVisit(player).leave();
	}

}
