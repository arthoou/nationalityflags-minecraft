package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;

public class LetoniaProcedure {
	public static void execute(Entity entity) {
		FlagTeamHelper.joinCountry(entity, "Letonia");
	}
}
