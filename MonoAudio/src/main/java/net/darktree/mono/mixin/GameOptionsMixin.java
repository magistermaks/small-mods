package net.darktree.mono.mixin;

import com.mojang.serialization.Codec;
import net.darktree.mono.client.MonoAudioClient;
import net.darktree.mono.client.SoundMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.util.Arrays;

@Mixin(Options.class)
public class GameOptionsMixin {

	@Mutable
	@Final
	@Shadow
	private OptionInstance<SoundMode> directionalAudio;

	@Unique
	private static Tooltip getTooltip(SoundMode mode) {
		return Tooltip.create(mode.getTooltip());
	}

	@Unique
	private static Component getComponent(final Component caption, final SoundMode value) {
		return value.getName();
	}

	@Unique
	private final static OptionInstance.Enum MODES = new OptionInstance.Enum<>(Arrays.asList(SoundMode.values()), Codec.INT.xmap(SoundMode::byId, SoundMode::getId));

	@Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;load()V"))
	public void replaceSoundOption(Minecraft minecraft, File optionsFile, CallbackInfo ci) {
		this.directionalAudio = new OptionInstance<SoundMode>("options.directionalAudio", GameOptionsMixin::getTooltip, GameOptionsMixin::getComponent, MODES, SoundMode.STEREO, value -> {
			SoundManager soundManager = minecraft.getSoundManager();
			soundManager.reload();
			soundManager.play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));

			// this then enables or disables our hooks
			MonoAudioClient.useMonoAudio = (value == SoundMode.MONO);
		});
	}

	@Inject(method = "load", at = @At("TAIL"))
	void onLoad(CallbackInfo ci) {

		// load initial value after the game starts
		MonoAudioClient.useMonoAudio = (directionalAudio.get() == SoundMode.MONO);
	}

	/**
	 * @author magistermaks
	 * @reason this allows the sound system to work and gives other mods a chance
	 */
	@Overwrite
	public OptionInstance<Boolean> directionalAudio() {
		return this.directionalAudio.get().toBoolean();
	}

}
