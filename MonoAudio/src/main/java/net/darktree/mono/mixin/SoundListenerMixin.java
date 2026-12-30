package net.darktree.mono.mixin;

import com.mojang.blaze3d.audio.Listener;
import com.mojang.blaze3d.audio.ListenerTransform;
import net.darktree.mono.client.MonoAudioClient;
import org.lwjgl.openal.AL10;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Listener.class)
public class SoundListenerMixin {

	@Shadow
	private ListenerTransform transform;

	@Inject(method = "update", at = @At("HEAD"), cancellable = true)
	public void setTransform(CallbackInfo ci) {
		if (MonoAudioClient.useMonoAudio) {
			MonoAudioClient.LISTENER = transform.position().toVector3f();
			AL10.alListener3f(AL10.AL_POSITION, 0, 0, 0);

			ci.cancel();
		}
	}

}
