package net.mcreator.nationality.procedures;

import net.minecraft.world.entity.Entity;

public class VietnaProcedure {
	public static void execute(Entity entity) {
		FlagTeamHelper.joinCountry(entity, "Vietna");
	}
}
