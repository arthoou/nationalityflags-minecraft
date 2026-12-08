package com.arthou.nationalityflags;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;
import java.util.UUID;

final class FlagNetwork {
    static final int MAX_COUNTRY_ID_LENGTH = 32;

    private FlagNetwork() {
    }

    static void broadcast(ServerPlayer player) {
        List<String> selection = FlagData.selectedCountries(player);
        for (ServerPlayer recipient : player.server.getPlayerList().getPlayers()) {
            syncToPlayer(recipient, player.getUUID(), selection);
        }
    }

    static void syncToPlayer(ServerPlayer recipient, UUID playerId, List<String> countries) {
        if (ServerPlayNetworking.canSend(recipient, FlagStatePayload.TYPE)) {
            ServerPlayNetworking.send(recipient, new FlagStatePayload(playerId, countries));
        }
    }
}
