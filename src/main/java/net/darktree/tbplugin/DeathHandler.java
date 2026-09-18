package net.darktree.tbplugin;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class DeathHandler extends TextProvider implements ServerLivingEntityEvents.AfterDeath {

	@Override
	public Style getDefaultStyle() {
		return Style.EMPTY.withFormatting(Formatting.GRAY);
	}

	public DeathHandler() {
		registerLiteral("You died at");
		registerLiteral("You perished at");
	}

	@Override
	public void afterDeath(LivingEntity entity, DamageSource damageSource) {
		if (entity instanceof ServerPlayerEntity player) {
			onPlayerDeath(player);
		}
	}

	private void onPlayerDeath(ServerPlayerEntity player) {
		Text pos = Text.literal(player.getBlockPos().toShortString()).formatted(Formatting.GOLD);

		player.sendMessage(get().copy().append(" ").append(pos).append("."));
	}


}
