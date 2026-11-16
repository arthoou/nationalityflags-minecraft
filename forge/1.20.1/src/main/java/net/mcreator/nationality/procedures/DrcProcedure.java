package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;

public class DrcProcedure {
	public static void execute(Entity entity) {
		FlagTeamHelper.joinCountry(entity, "Drc");
	}
}
