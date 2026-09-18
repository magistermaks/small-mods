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
		registerLiteral("Your bones got scattered at");
		registerLiteral("You died at");
		registerLiteral("You got taken from this world at");
		registerLiteral("You got entombed by your sins at");
		registerLiteral("Death caught up to you at");
		registerLiteral("You rest in peace at");
		registerLiteral("Your incompetence materialized at");
		registerLiteral("You abstracted at");
		registerLiteral("You dissolved into The Void at");
		registerLiteral("You finally reached peace at");
		registerLiteral("You bathe in The Void at");
		registerLiteral("Wake up, you died at");
		registerLiteral("Go desecrate yourself at");
		registerLiteral("You failed to break the cycle at");
		registerLiteral("Pathetic... Now go! Try again at");
		registerLiteral("Don't you sometimes just wonder..? Now wander to");
		registerLiteral("Your are but a bug in maze, squashed at");
		registerLiteral("Do you even listen to me? I said avoid ");
		registerLiteral("Oh now! Don't you rage quit over this! Now go to ");
		registerLiteral("So unbecoming of a pro! Go my minion! Collect you stuff at ");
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
