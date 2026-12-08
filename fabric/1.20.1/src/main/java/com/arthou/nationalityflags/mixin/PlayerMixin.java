package com.arthou.nationalityflags.mixin;

import com.arthou.nationalityflags.FlagData;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Server-side display name carries the flag, so vanilla chat, chat formatting mods
// (QSMP Chat Format uses getDisplayName()) and singleplayer all show it.
@Mixin(Player.class)
abstract class PlayerMixin {
    @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
    private void nationalityflags$decorateDisplayName(CallbackInfoReturnable<Component> callback) {
        if ((Object) this instanceof ServerPlayer player) {
            callback.setReturnValue(FlagData.decorate(player, callback.getReturnValue()));
        }
    }
}
