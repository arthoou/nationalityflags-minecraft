package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;

public class ChinaProcedure {
	public static void execute(Entity entity) {
		FlagTeamHelper.joinCountry(entity, "China");
	}
}
