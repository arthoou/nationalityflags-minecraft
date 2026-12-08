package com.arthou.nationalityflags;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.FriendlyByteBuf;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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
            while (openSelector.consumeClick()) {
                if (client.player != null && client.screen == null && ClientPlayNetworking.canSend(FlagNetwork.TOGGLE_FLAG)) {
                    client.setScreen(new FlagSelectorScreen(0));
                }
            }
        });

        ClientPlayNetworking.registerGlobalReceiver(FlagNetwork.FLAG_STATE, (client, handler, buffer, sender) -> {
            UUID playerId = buffer.readUUID();
            List<String> countries = buffer.readCollection(
                FriendlyByteBuf.limitValue(ArrayList::new, FlagNetwork.MAX_FLAGS),
                input -> input.readUtf(FlagNetwork.MAX_COUNTRY_ID_LENGTH)
            );
            client.execute(() -> {
                if (client.getConnection() == handler) {
                    FlagClientState.setPlayerFlags(playerId, countries);
                }
            });
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> client.execute(FlagClientState::clear));
    }

    static void toggleFlag(FlagCountry country) {
        if (ClientPlayNetworking.canSend(FlagNetwork.TOGGLE_FLAG)) {
            FriendlyByteBuf buffer = PacketByteBufs.create().writeUtf(country.id, FlagNetwork.MAX_COUNTRY_ID_LENGTH);
            ClientPlayNetworking.send(FlagNetwork.TOGGLE_FLAG, buffer);
        }
    }
}
