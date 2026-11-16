package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;

public class HondurasProcedure {
	public static void execute(Entity entity) {
		FlagTeamHelper.joinCountry(entity, "Honduras");
	}
}
