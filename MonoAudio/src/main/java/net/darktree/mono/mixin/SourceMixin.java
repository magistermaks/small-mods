package net.darktree.mono.mixin;

import com.mojang.blaze3d.audio.Channel;
import net.darktree.mono.client.MonoAudioClient;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.lwjgl.openal.AL10;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Channel.class)
public abstract class SourceMixin {

	@Shadow
	@Final
	private int source;

	@Inject(method = "setSelfPosition", at = @At("HEAD"), cancellable = true)
	public void setPosition(Vec3 pos, CallbackInfo ci) {
		if (MonoAudioClient.useMonoAudio) {
			Vector3f vec = MonoAudioClient.LISTENER;
			float distance = (float) pos.distanceTo(new Vec3(vec.x, vec.y, vec.z));

			AL10.alSourcefv(this.source, AL10.AL_POSITION, new float[]{0, 0, distance});
			ci.cancel();
		}
	}

}
