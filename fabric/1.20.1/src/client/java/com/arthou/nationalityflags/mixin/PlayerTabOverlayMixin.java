package com.arthou.nationalityflags.mixin;

import com.arthou.nationalityflags.FlagClientState;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerTabOverlay.class)
abstract class PlayerTabOverlayMixin {
    @Inject(method = "getNameForDisplay", at = @At("RETURN"), cancellable = true)
    private void nationalityflags$decorateTabName(PlayerInfo player, CallbackInfoReturnable<Component> callback) {
        Component name = callback.getReturnValue();
        Component decorated = FlagClientState.decorate(player.getProfile().getId(), name);
        if (decorated != name) {
            callback.setReturnValue(decorated);
        }
    }
}
