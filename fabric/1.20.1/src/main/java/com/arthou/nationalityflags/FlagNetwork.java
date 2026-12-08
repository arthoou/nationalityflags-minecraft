package com.arthou.nationalityflags;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;
import java.util.UUID;

final class FlagNetwork {
    static final ResourceLocation FLAG_STATE = NationalityFlags.id("flag_state");
    static final ResourceLocation TOGGLE_FLAG = NationalityFlags.id("toggle_flag");
    static final int MAX_COUNTRY_ID_LENGTH = 16;
    static final int MAX_FLAGS = FlagCountry.values().length;

    private FlagNetwork() {
    }

    static void registerServerReceiver() {
        ServerPlayNetworking.registerGlobalReceiver(TOGGLE_FLAG, (server, player, handler, buffer, sender) -> {
            FlagCountry country = FlagCountry.byId(buffer.readUtf(MAX_COUNTRY_ID_LENGTH));
            if (country == null) {
                return;
            }

            server.execute(() -> {
                ServerPlayer current = handler.player;
                if (current.isRemoved() || current.connection != handler) {
                    return;
                }

                FlagData.toggleCountry(current, country);
                broadcast(current);
            });
        });
    }

    static void broadcast(ServerPlayer player) {
        List<String> selection = FlagData.selectedCountries(player);
        for (ServerPlayer recipient : player.server.getPlayerList().getPlayers()) {
            syncToPlayer(recipient, player.getUUID(), selection);
        }
    }

    static void syncToPlayer(ServerPlayer recipient, UUID playerId, List<String> countries) {
        if (!ServerPlayNetworking.canSend(recipient, FLAG_STATE)) {
            return;
        }

        FriendlyByteBuf buffer = PacketByteBufs.create();
        buffer.writeUUID(playerId);
        buffer.writeCollection(countries, (out, country) -> out.writeUtf(country, MAX_COUNTRY_ID_LENGTH));
        ServerPlayNetworking.send(recipient, FLAG_STATE, buffer);
    }
}
