package net.darktree.presence;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public final class SmpPlayers {

	private final Map<UUID, SmpVisit> players;
	private final AtomicInteger sequence;

	public static final Codec<SmpPlayers> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.unboundedMap(UUIDUtil.STRING_CODEC, SmpVisit.CODEC).fieldOf("players").forGetter(object -> object.players),
			Codec.INT.xmap(AtomicInteger::new, AtomicInteger::get).fieldOf("sequence").forGetter(object -> object.sequence)
	).apply(instance, SmpPlayers::new));

	public SmpPlayers(Map<UUID, SmpVisit> players, AtomicInteger sequence) {
		this.players = new HashMap<>(players);
		this.sequence = sequence;
	}

	public static SmpPlayers empty() {
		return new SmpPlayers(Collections.emptyMap(), new AtomicInteger(0));
	}

	private SmpVisit getRecord(ServerPlayer player) {
		return players.computeIfAbsent(player.getUUID(), uuid -> new SmpVisit(player.getPlainTextName()));
	}

	private void sendPresenceMessage(ServerPlayer player, List<String> names) {
		if (names.isEmpty()) {
			return;
		}

		MutableComponent enumeration = Component.literal(SmpPresence.CONFIG.prefix);
		int last = names.size() - 1;

		// we need indexes to NOT append the ',' after the last entry
		for (int i = 0; i <= last; i ++) {
			enumeration.append(Component.literal(names.get(i)).withStyle(ChatFormatting.GOLD));

			if (i != last) {
				enumeration.append(", ");
			}
		}

		enumeration.append(SmpPresence.CONFIG.suffix);
		player.sendSystemMessage(enumeration);
	}

	void onJoin(ServerPlayer player) {
		int now = sequence.incrementAndGet();
		SmpVisit self = getRecord(player);

		if (!self.isFirstJoin()) {
			List<String> names = new ArrayList<>();

			for (SmpVisit record : players.values()) {
				if (record.isInRange(self.lastLeave, now)) {
					names.add(record.name);
				}
			}

			sendPresenceMessage(player, names);
		}

		self.lastJoin = now;
		self.lastLeave = now;
		self.sessionCount ++;
	}

	void onLeave(ServerPlayer player) {
		int now = sequence.incrementAndGet();
		SmpVisit self = getRecord(player);
		self.lastLeave = now;
	}

}
