package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;

public class VenezuelaProcedure {
	public static void execute(Entity entity) {
		FlagTeamHelper.joinCountry(entity, "Venezuela");
	}
}
