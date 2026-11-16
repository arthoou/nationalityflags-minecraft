package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;

public class EuaProcedure {
	public static void execute(Entity entity) {
		FlagTeamHelper.joinCountry(entity, "Eua");
	}
}
