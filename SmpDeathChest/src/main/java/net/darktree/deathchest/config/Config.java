package net.darktree.deathchest.config;

public final class Config {

	private transient Storage storage;

	// Extends the despawn timer of items dropped on death from 5 to 10 minutes
	public boolean extendPlayerLootLifetime = true;

	// Gives extra health points to items dropped on death (they have 5hp on vanilla)
	public int extraPlayerLootHealth = 5;

	// Send a message to the player, upon their death, with their exact death coordinates
	public boolean sendExactDeathPosition = true;

	// If a player has a death chest in their inventory place it and put the would-be-dropped items into it.
	public boolean enableDeathChests = true;

	// Drop (store in death chest) player's equipment on death (armor, offhand)
	public boolean dropEquipment = false;

	// Drop (store in death chest) player's inventory on death (27 slots)
	public boolean dropInventory = true;

	// Drop (store in death chest) player's hotbar on death (9 slots)
	public boolean dropHotbar = false;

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
