package net.mcreator.nationality.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import net.mcreator.nationality.client.ClientFlagPrefixFormatter;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererNameTagMixin<T extends Entity> {
	@ModifyVariable(method = "renderNameTag", at = @At("HEAD"), argsOnly = true, ordinal = 0)
	private Component nationalityflags$restorePrefixOnNameTag(Component displayName, T entity) {
		if (entity instanceof Player player)
			return ClientFlagPrefixFormatter.addPrefixFromPlayer(player, displayName);
		return displayName;
	}
}