package net.darktree.tbplugin.mixin;

import net.darktree.tbplugin.Main;
import net.minecraft.server.ServerMetadata;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(ServerMetadata.class)
public class ServerMetadataMixin {

	/**
	 * @author magistermaks
	 * @reason return different value
	 */
	@Overwrite
	public Text description() {
		return Main.getDescription();
	}

}
