package com.arthou.nationalityflags.mixin;

import com.arthou.nationalityflags.FlagClientState;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(EntityRenderer.class)
abstract class EntityRendererMixin {
    @ModifyVariable(method = "renderNameTag", at = @At("HEAD"), argsOnly = true)
    private Component nationalityflags$decorateNameTag(Component name, Entity entity) {
        return entity instanceof Player player ? FlagClientState.decorate(player.getUUID(), name) : name;
    }
}
