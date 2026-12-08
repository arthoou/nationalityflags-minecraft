package com.arthou.nationalityflags;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class FlagClientState {
    private static final Map<UUID, List<String>> FLAGS_BY_PLAYER = new ConcurrentHashMap<>();

    private FlagClientState() {
    }

    public static void setPlayerFlags(UUID playerId, List<String> countries) {
        if (countries == null || countries.isEmpty()) {
            FLAGS_BY_PLAYER.remove(playerId);
        } else {
            FLAGS_BY_PLAYER.put(playerId, List.copyOf(countries));
        }
        FlagHiddenNamesBridge.sync();
    }

    public static Component prefixFor(UUID playerId) {
        List<String> countries = FLAGS_BY_PLAYER.get(playerId);
        if (countries == null || countries.isEmpty()) {
            return null;
        }
        Minecraft client = Minecraft.getInstance();
        long gameTime = client.level == null ? 0L : client.level.getGameTime();
        return FlagData.prefixFor(FlagData.activeCountry(countries, gameTime));
    }

    public static Component decorate(UUID playerId, Component name) {
        return FlagData.decorate(prefixFor(playerId), name);
    }

    public static void clear() {
        FLAGS_BY_PLAYER.clear();
    }

    static Map<UUID, List<String>> snapshot() {
        return Map.copyOf(FLAGS_BY_PLAYER);
    }
}
