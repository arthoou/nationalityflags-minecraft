package com.arthou.nationalityflags;

import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

public final class FlagClientBootstrap {
    private static boolean initialized;

    private FlagClientBootstrap() {
    }

    public static void init(IEventBus eventBus) {
        if (initialized) {
            return;
        }
        initialized = true;
        eventBus.addListener(FlagClientBootstrap::onRegisterClientCommands);
        eventBus.addListener(FlagClientBootstrap::onClientTick);
        eventBus.addListener(FlagClientBootstrap::onClientLogout);
        eventBus.addListener(FlagClientEvents::onRenderNameTag);
    }

    private static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("flagmenu").executes(context -> {
            Minecraft minecraft = Minecraft.getInstance();
            minecraft.execute(() -> minecraft.setScreen(new FlagSelectorScreen(0)));
            return 1;
        }));
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        FlagHiddenNamesBridge.sync();
    }

    private static void onClientLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        FlagClientState.clear();
        FlagHiddenNamesBridge.clear();
    }
}
