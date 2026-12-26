package net.darktree.deathchest.config;

public final class Config {

	private transient Storage storage;

	public static Config readConfigFile(String name) {
		final Storage storage = new Storage(name);
		return storage.read(Config.class).orElseGet(Config::new).setStorage(storage);
	}

	public void save() {
		storage.write(this);
	}

	private Config setStorage(Storage storage) {
		this.storage = storage;
		return this;
	}

}
