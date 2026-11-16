package net.mcreator.nationality.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import net.mcreator.nationality.procedures.FlagPrefixData;

public class ClientFlagPrefixFormatter {
	public static Component addPrefixFromPlayerInfo(PlayerInfo playerInfo, Component displayName) {
		return addPrefixFromPlayerInfo(playerInfo, displayName, false);
	}

	public static Component addPrefixFromPlayerInfo(PlayerInfo playerInfo, Component displayName, boolean tabListSpacing) {
		Component prefix = extractPrefix(playerInfo == null ? null : playerInfo.getTabListDisplayName());
		return addPrefix(prefix, displayName, tabListSpacing);
	}

	public static Component addPrefixFromPlayer(Player player, Component displayName) {
		Component prefix = null;
		Minecraft minecraft = Minecraft.getInstance();
		ClientPacketListener connection = minecraft.getConnection();
		if (connection != null && player != null)
			prefix = extractPrefix(connection.getPlayerInfo(player.getUUID()) == null ? null : connection.getPlayerInfo(player.getUUID()).getTabListDisplayName());
		if (prefix == null && player != null)
			prefix = FlagPrefixData.prefixFor(player);
		return addPrefix(prefix, displayName, false);
	}

	private static Component addPrefix(Component prefix, Component displayName, boolean tabListSpacing) {
		if (prefix == null || displayName == null)
			return displayName;
		String prefixText = prefix.getString();
		String displayText = displayName.getString();
		if (prefixText.isEmpty() || displayText.startsWith(prefixText) || displayText.contains(FlagPrefixData.SEPARATOR))
			return displayName;
		return Component.empty().append(tabListSpacing ? Component.literal(" ") : Component.empty()).append(prefix).append(displayName.copy());
	}

	private static Component extractPrefix(Component decoratedName) {
		if (decoratedName == null)
			return null;
		String text = decoratedName.getString();
		int separator = text.indexOf(FlagPrefixData.SEPARATOR);
		if (separator < 0)
			return null;
		int end = separator + FlagPrefixData.SEPARATOR.length();
		while (end < text.length() && text.charAt(end) == ' ')
			end++;
		return Component.literal(text.substring(0, end));
	}
}