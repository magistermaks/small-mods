package net.darktree.deathchest.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.darktree.deathchest.SmpDeathChest;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public final class Storage {

	private final static Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private final Path path;

	public Storage(String name) {
		this.path = FabricLoader.getInstance().getConfigDir().resolve(name);
	}

	public <T> Optional<T> read(Class<T> clazz) {
		try {
			return Optional.ofNullable(GSON.fromJson(Files.readString(path), clazz));
		} catch (Exception exception) {
			return Optional.empty();
		}
	}

	public <T> void write(T config) {
		try {
			Files.writeString(path, GSON.toJson(config));
		} catch (Exception exception) {
			SmpDeathChest.LOGGER.error("Unable to save config '{}'!", path);
		}
	}

}
