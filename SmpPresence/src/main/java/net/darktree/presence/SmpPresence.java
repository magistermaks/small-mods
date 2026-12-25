package net.darktree.presence;

import net.darktree.presence.config.Config;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.attachment.v1.GlobalAttachments;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Consumer;

public final class SmpPresence implements ModInitializer {

	public static final String ID = "smp_presence";
	public static final String NAME = "SmpPresence";
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
	public static final Config CONFIG = Config.readConfigFile("smp-presence.json");

	public static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(ID, name);
	}

	private static void buildAttachment(AttachmentRegistry.Builder<SmpPlayers> builder) {
		builder.initializer(SmpPlayers::empty);

		if (CONFIG.persistent) {
			builder.persistent(SmpPlayers.CODEC);
		}
	}

	public static final AttachmentType<SmpPlayers> PLAYERS = AttachmentRegistry.create(id("players"), SmpPresence::buildAttachment);

	private static void withAttachment(ServerPlayer player, Consumer<SmpPlayers> consumer) {
		final GlobalAttachments attachments = player.level().globalAttachments();
		final SmpPlayers players = attachments.getAttachedOrCreate(SmpPresence.PLAYERS);

		consumer.accept(players);
		attachments.setAttached(SmpPresence.PLAYERS, players);
	}

	private static void onPlayerJoin(ServerPlayer player) {
		withAttachment(player, attachment -> attachment.onJoin(player));
	}

	private static void onPlayerLeave(ServerPlayer player) {
		withAttachment(player, attachment -> attachment.onLeave(player));
	}

	@Override
	public void onInitialize() {
		ServerPlayerEvents.JOIN.register(SmpPresence::onPlayerJoin);
		ServerPlayerEvents.LEAVE.register(SmpPresence::onPlayerLeave);

		CONFIG.save();
		LOGGER.info("{} loaded!", NAME);
	}

}
