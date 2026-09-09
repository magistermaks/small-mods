package net.darktree.mono.client;

import net.minecraft.client.OptionInstance;

public class BooleanAdapter {
	public static final OptionInstance<Boolean> ON = OptionInstance.createBoolean("options.adapter.true", true);
	public static final OptionInstance<Boolean> OFF = OptionInstance.createBoolean("options.adapter.false", false);
}
