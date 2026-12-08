package com.arthou.nationalityflags;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class FlagClientBootstrap implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMapping openSelector = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.nationalityflags.open_flags",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_M,
            "key.categories.nationalityflags"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            FlagHiddenNamesBridge.sync();
            while (openSelector.consumeClick()) {
                if (client.player != null && client.screen == null && ClientPlayNetworking.canSend(SelectFlagPayload.TYPE)) {
                    client.setScreen(new FlagSelectorScreen(0));
                }
            }
        });

        ClientPlayNetworking.registerGlobalReceiver(FlagStatePayload.TYPE, (payload, context) ->
            FlagClientState.setPlayerFlags(payload.playerId(), payload.countries()));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> client.execute(() -> {
            FlagClientState.clear();
            FlagHiddenNamesBridge.clear();
        }));
    }

    static void selectFlag(FlagCountry country) {
        if (ClientPlayNetworking.canSend(SelectFlagPayload.TYPE)) {
            ClientPlayNetworking.send(new SelectFlagPayload(country.id));
        }
    }
}
