package net.darktree.tbplugin.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.projectile.FishingHook;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@NullMarked
@Mixin(FishingHook.class)
public class FishingBobberEntityMixin  {

	@Shadow private boolean openWater;

	@Inject(method = "catchingFish", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I", ordinal = 5))
	void spawnHelpParticle(BlockPos pos, CallbackInfo ci) {
		FishingHook bobber = (FishingHook) (Object) this;

		if (bobber.level() instanceof ServerLevel serverWorld) {
			if (!this.openWater) {
				return;
			}

			float x = (float) bobber.getX();
			float y = Mth.floor(bobber.getY()) + 1.4F;
			float z = (float) bobber.getZ();

			if (bobber.getRandom().nextInt(4) == 0) {
				serverWorld.sendParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 1, 0.05, 0.17, 0.05, 0.5);
			}
		}
	}

}
