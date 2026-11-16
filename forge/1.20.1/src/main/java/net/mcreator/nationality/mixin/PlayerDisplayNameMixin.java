package net.mcreator.nationality.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import net.mcreator.nationality.procedures.FlagPrefixData;

@Mixin(Player.class)
public abstract class PlayerDisplayNameMixin {
	@Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
	private void nationalityflags$addPlayerFlagPrefix(CallbackInfoReturnable<Component> cir) {
		Player player = (Player) (Object) this;
		Component prefix = FlagPrefixData.prefixFor(player);
		if (prefix == null)
			return;
		cir.setReturnValue(Component.empty().append(prefix).append(cir.getReturnValue().copy()));
	}
}
