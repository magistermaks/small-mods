package net.darktree.mono.mixin;

import net.darktree.mono.client.SoundMode;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.options.SoundOptionsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SoundOptionsScreen.class)
public class SoundOptionsScreenMixin {

	@Redirect(method = "addOptions", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;directionalAudio()Lnet/minecraft/client/OptionInstance;"))
	protected OptionInstance<SoundMode> redirectDirectionSoundOption(Options instance) {
		return ((GameOptionsAccessor) instance).getRealDirectionalAudio();
	}

}
