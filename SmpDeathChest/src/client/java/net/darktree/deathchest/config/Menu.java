package net.darktree.deathchest.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class Menu implements ModMenuApi {

	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return DeathChestOptionsScreen::new;
	}

}
