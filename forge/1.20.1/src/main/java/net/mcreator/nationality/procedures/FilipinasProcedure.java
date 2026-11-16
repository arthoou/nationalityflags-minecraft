package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;

public class FilipinasProcedure {
	public static void execute(Entity entity) {
		FlagTeamHelper.joinCountry(entity, "Filipinas");
	}
}
