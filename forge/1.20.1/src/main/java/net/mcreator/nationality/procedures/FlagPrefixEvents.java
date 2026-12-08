package net.mcreator.nationality.procedures;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

@Mod.EventBusSubscriber
public class FlagPrefixEvents {
	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onTabListName(PlayerEvent.TabListNameFormat event) {
		if (FlagPrefixData.hasPrefix(event.getEntity())) {
			Component baseName = event.getDisplayName() == null ? event.getEntity().getName() : event.getDisplayName();
			event.setDisplayName(FlagPrefixData.decorate(event.getEntity(), baseName));
		}
	}

	// Server-side display name gets the flag, so vanilla chat, chat formatting mods
	// (QSMP Chat Format uses getDisplayName()) and singleplayer all show it.
	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onNameFormat(PlayerEvent.NameFormat event) {
		if (event.getEntity() instanceof ServerPlayer)
			event.setDisplayname(FlagPrefixData.decorate(event.getEntity(), event.getDisplayname()));
	}

	@SubscribeEvent
	public static void onServerTick(TickEvent.ServerTickEvent event) {
		if (event.phase != TickEvent.Phase.END || event.getServer().getTickCount() % 40 != 0)
			return;
		for (ServerPlayer player : event.getServer().getPlayerList().getPlayers()) {
			if (FlagPrefixData.selectedCount(player) > 1) {
				player.refreshDisplayName();
				player.refreshTabListName();
			}
		}
	}

	@SubscribeEvent
	public static void onPlayerClone(PlayerEvent.Clone event) {
		copyFlagTags(event.getOriginal(), event.getEntity());
		if (event.getEntity() instanceof ServerPlayer serverPlayer) {
			serverPlayer.refreshDisplayName();
			serverPlayer.refreshTabListName();
			FlagTeamHelper.syncToClient(serverPlayer);
		}
	}

	@SubscribeEvent
	public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
		if (event.getEntity() instanceof ServerPlayer serverPlayer) {
			serverPlayer.refreshDisplayName();
			serverPlayer.refreshTabListName();
			FlagTeamHelper.syncToClient(serverPlayer);
		}
	}

	private static void copyFlagTags(Entity original, Entity target) {
		for (String tag : original.getTags()) {
			if (tag.startsWith(FlagPrefixData.FLAG_TAG_PREFIX))
				target.addTag(tag);
		}
	}
}
