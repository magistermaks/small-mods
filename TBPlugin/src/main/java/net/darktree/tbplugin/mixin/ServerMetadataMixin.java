package net.darktree.tbplugin.mixin;

import net.darktree.tbplugin.Main;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.status.ServerStatus;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@NullMarked
@Mixin(ServerStatus.class)
public class ServerMetadataMixin {

	/**
	 * @author magistermaks
	 * @reason return different value
	 */
	@Overwrite
	public Component description() {
		return Main.getDescription();
	}

}
