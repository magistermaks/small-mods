package net.darktree.mono.client;

import net.fabricmc.api.ClientModInitializer;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MonoAudioClient implements ClientModInitializer {

	public static Logger LOGGER = LoggerFactory.getLogger("Mono Audio");
	public static Vector3f LISTENER = new Vector3f();
	public static boolean useMonoAudio = false;

	@Override
	public void onInitializeClient() {
		LOGGER.info("Mono Audio loaded.");
	}

}
