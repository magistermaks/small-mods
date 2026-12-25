package net.darktree.mono.client;



import net.minecraft.client.OptionInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;

import java.util.function.IntFunction;

public enum SoundMode implements StringRepresentable {
	MONO(0, "options.directionalAudio.mono", BooleanAdapter.OFF),
	STEREO(1, "options.directionalAudio.off", BooleanAdapter.OFF),
	HRTF(2, "options.directionalAudio.on", BooleanAdapter.ON);

	private static final IntFunction<SoundMode> BY_ID = ByIdMap.continuous(SoundMode::getId, values(), ByIdMap.OutOfBoundsStrategy.WRAP);
	private final int id;
	private final String translationKey;
	private final OptionInstance<Boolean> fallback;

	SoundMode(int id, String translationKey, OptionInstance<Boolean> fallback) {
		this.id = id;
		this.translationKey = translationKey;
		this.fallback = fallback;
	}

	@Override
	public String getSerializedName() {
		return this.translationKey;
	}

	public Component getName() {
		return Component.translatable(translationKey);
	}

	public Component getTooltip() {
		return Component.translatable(translationKey + ".tooltip");
	}

	public OptionInstance<Boolean> toBoolean() {
		return fallback;
	}

	public int getId() {
		return this.id;
	}

	public static SoundMode byId(int id) {
		return BY_ID.apply(id);
	}


}
