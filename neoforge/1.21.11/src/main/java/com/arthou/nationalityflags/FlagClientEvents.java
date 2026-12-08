package com.arthou.nationalityflags;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.event.RenderNameTagEvent;

public final class FlagClientEvents {
    private FlagClientEvents() {
    }

    public static void onRenderNameTag(RenderNameTagEvent.CanRender event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        Component content = event.getContent();
        if (content == null || FlagData.hasPrefix(content)) {
            return;
        }

        event.setContent(FlagClientState.decorate(player, content));
    }
}
