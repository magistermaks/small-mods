package net.darktree.presence;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public final class SmpVisit {

	public long lastJoin;
	public long lastLeave;
	public int sessionCount;
	public final String name;

	public final static Codec<SmpVisit> CODEC = RecordCodecBuilder.create(instance ->
			instance.group(
					Codec.LONG.fieldOf("join").forGetter(record -> record.lastJoin),
					Codec.LONG.fieldOf("leave").forGetter(record -> record.lastLeave),
					Codec.INT.fieldOf("count").forGetter(record -> record.sessionCount),
					Codec.STRING.fieldOf("name").forGetter(record -> record.name)
			).apply(instance, SmpVisit::new)
	);

	private SmpVisit(long lastJoin, long lastLeave, int sessionCount, String name) {
		this.lastJoin = lastJoin;
		this.lastLeave = lastLeave;
		this.sessionCount = sessionCount;
		this.name = name;
	}

	SmpVisit(String name) {
		this(0, 0, 0, name);
	}

	private boolean isOffline() {
		return lastJoin != lastLeave;
	}

	boolean isFirstJoin() {
		return sessionCount == 0;
	}

	boolean isInRange(long start, long end) {
		return isOffline() && (lastJoin > start && lastLeave < end);
	}

}
