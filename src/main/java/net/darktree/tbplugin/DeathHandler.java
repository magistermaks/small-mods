package net.darktree.tbplugin;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

public class DeathHandler extends TextProvider implements ServerLivingEntityEvents.AfterDeath {

	@Override
	public Style getDefaultStyle() {
		return Style.EMPTY.applyFormat(ChatFormatting.GRAY);
	}

	public DeathHandler() {
		registerLiteral("You died at");
		registerLiteral("You perished at");
	}

	@Override
	public void afterDeath(LivingEntity entity, DamageSource damageSource) {
		if (entity instanceof ServerPlayer player) {
			onPlayerDeath(player);
		}
	}

	private void onPlayerDeath(ServerPlayer player) {
		Component pos = Component.literal(player.blockPosition().toShortString()).withStyle(ChatFormatting.GOLD);

		player.sendSystemMessage(get().copy().append(" ").append(pos).append("."));
	}


}
