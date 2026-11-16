package net.mcreator.nationality.client;

import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

import net.mcreator.nationality.procedures.FlagPrefixData;

public class ClientFlagSyncHandler {
	public static void apply(List<String> countries) {
		Player player = Minecraft.getInstance().player;
		if (player != null)
			FlagPrefixData.applySyncedSelection(player, countries);
	}
}