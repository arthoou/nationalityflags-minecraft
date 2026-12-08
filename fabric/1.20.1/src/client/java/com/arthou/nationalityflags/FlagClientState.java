package com.arthou.nationalityflags;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class FlagClientState {
    private static final Map<UUID, List<String>> FLAGS_BY_PLAYER = new HashMap<>();

    private FlagClientState() {
    }

    static void setPlayerFlags(UUID playerId, List<String> countries) {
        if (countries.isEmpty()) {
            FLAGS_BY_PLAYER.remove(playerId);
        } else {
            FLAGS_BY_PLAYER.put(playerId, List.copyOf(countries));
        }
    }

    public static Component decorate(UUID playerId, Component name) {
        List<String> countries = FLAGS_BY_PLAYER.get(playerId);
        if (countries == null) {
            return name;
        }

        Minecraft client = Minecraft.getInstance();
        long gameTime = client.level == null ? 0L : client.level.getGameTime();
        return FlagData.decorate(FlagData.prefixFor(FlagData.activeCountry(countries, gameTime)), name);
    }

    static Component decorate(FlagCountry country, Component name) {
        return FlagData.decorate(FlagData.prefixFor(country), name);
    }

    static void clear() {
        FLAGS_BY_PLAYER.clear();
    }
}
