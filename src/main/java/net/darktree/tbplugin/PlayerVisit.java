package net.darktree.tbplugin;

public class PlayerVisit {

	String name;
	long start;
	long end;

	public PlayerVisit(String name) {
		this.name = name;
	}

	public static long getCurrentTime() {
		return System.currentTimeMillis();
	}

	void join() {
		this.start = getCurrentTime();
		this.end = start + 1;
	}

	void leave() {
		this.end = getCurrentTime();
	}

}
