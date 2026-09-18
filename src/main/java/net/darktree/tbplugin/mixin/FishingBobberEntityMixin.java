package net.darktree.tbplugin.mixin;

import net.minecraft.block.Blocks;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FishingBobberEntity.class)
public class FishingBobberEntityMixin  {


	@Shadow private boolean inOpenWater;

	@Inject(method = "tickFishingLogic", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/world/ServerWorld;spawnParticles(Lnet/minecraft/particle/ParticleEffect;DDDIDDDD)I", ordinal = 5))
	void spawnHelpParticle(BlockPos pos, CallbackInfo ci) {
		FishingBobberEntity bobber = (FishingBobberEntity) (Object) this;

		if (bobber.getEntityWorld() instanceof ServerWorld serverWorld) {
			if (!this.inOpenWater) {
				return;
			}

			float x = (float) bobber.getX();
			float y = MathHelper.floor(bobber.getY()) + 1.4F;
			float z = (float) bobber.getZ();

			if (bobber.getRandom().nextInt(4) == 0) {
				serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 1, 0.05, 0.17, 0.05, 0.5);
			}
		}
	}

}
