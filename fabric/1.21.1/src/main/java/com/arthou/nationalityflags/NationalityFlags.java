package com.arthou.nationalityflags;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;

public final class NationalityFlags implements ModInitializer {
    public static final String MOD_ID = "nationalityflags";

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playS2C().register(FlagStatePayload.TYPE, FlagStatePayload.CODEC);
        PayloadTypeRegistry.playC2S().register(SelectFlagPayload.TYPE, SelectFlagPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(SelectFlagPayload.TYPE, (payload, context) -> {
            FlagCountry country = FlagCountry.byId(payload.countryId());
            if (country == null) {
                return;
            }
            ServerPlayer player = context.player();
            FlagData.toggleCountry(player, country);
            FlagNetwork.broadcast(player);
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("flhelp").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal("Press M to choose your flags. Click a flag to add it, click it again to remove it, or use /flclear to remove all of them."), false);
                return 1;
            }));
            dispatcher.register(Commands.literal("flclear").executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                FlagData.clear(player);
                FlagNetwork.broadcast(player);
                context.getSource().sendSuccess(() -> Component.literal("Your flags were removed."), false);
                return 1;
            }));
        });

        ServerPlayerEvents.COPY_FROM.register((original, replacement, alive) -> FlagData.copySelection(original, replacement));
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> FlagNetwork.broadcast(newPlayer));

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer joining = handler.player;
            FlagData.migrateLegacyFlags(joining);

            List<String> selection = FlagData.selectedCountries(joining);
            FlagNetwork.syncToPlayer(joining, joining.getUUID(), selection);
            for (ServerPlayer online : server.getPlayerList().getPlayers()) {
                if (online != joining) {
                    FlagNetwork.syncToPlayer(joining, online.getUUID(), FlagData.selectedCountries(online));
                    FlagNetwork.syncToPlayer(online, joining.getUUID(), selection);
                }
            }
        });
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            ServerPlayer leaving = handler.player;
            for (ServerPlayer online : server.getPlayerList().getPlayers()) {
                if (online != leaving) {
                    FlagNetwork.syncToPlayer(online, leaving.getUUID(), List.of());
                }
            }
        });
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
