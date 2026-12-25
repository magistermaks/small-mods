package net.darktree.presence.config;

public final class Config {

	private transient Storage storage;

	public boolean persistent = true;
	public String prefix = "Since your last visit ";
	public String suffix = " have been seen online.";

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
