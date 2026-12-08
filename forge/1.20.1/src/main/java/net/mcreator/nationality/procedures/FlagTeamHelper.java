package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.scores.Team;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.PacketDistributor;
import net.mcreator.nationality.NationalityflagsMod;
import net.mcreator.nationality.network.PlayerFlagSyncMessage;

public class FlagTeamHelper {
	public static void joinCountry(Entity entity, String teamName) {
		if (entity == null)
			return;
		FlagPrefixData.setCountry(entity, teamName);
		leaveLegacyNationalityTeam(entity);
		refreshTabName(entity);
		syncToClient(entity);
	}


	public static void clearFlag(Entity entity) {
		if (entity == null)
			return;
		FlagPrefixData.clearAll(entity);
		leaveLegacyNationalityTeam(entity);
		refreshTabName(entity);
		syncToClient(entity);
		sendMessage(entity, "Flag cleared.");
	}

	public static void syncToClient(Entity entity) {
		if (entity instanceof ServerPlayer serverPlayer)
			NationalityflagsMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new PlayerFlagSyncMessage(java.util.Arrays.asList(FlagPrefixData.selectedCountries(entity))));
	}

	private static void leaveLegacyNationalityTeam(Entity entity) {
		Team team = entity.getTeam();
		if (team == null)
			return;
		if (FlagPrefixData.legacyCountryFromTeamName(team.getName()) != null)
			command(entity, "team leave @s");
	}

	private static void sendMessage(Entity entity, String text) {
		command(entity, "tellraw @s {\"text\":\"" + text + "\",\"color\":\"green\"}");
	}

	private static void refreshTabName(Entity entity) {
		if (entity instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
			serverPlayer.refreshDisplayName();
			serverPlayer.refreshTabListName();
		}
	}

	private static void command(Entity entity, String command) {
		if (!entity.level().isClientSide() && entity.getServer() != null)
			entity.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, entity.position(), entity.getRotationVector(), entity.level() instanceof ServerLevel ? (ServerLevel) entity.level() : null, 4,
					entity.getName().getString(), Component.literal(entity.getName().getString()), entity.level().getServer(), entity), command);
	}
}
