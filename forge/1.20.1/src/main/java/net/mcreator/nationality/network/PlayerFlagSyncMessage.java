package net.mcreator.nationality.network;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.network.NetworkEvent;

import net.minecraft.network.FriendlyByteBuf;

import net.mcreator.nationality.NationalityflagsMod;
import net.mcreator.nationality.client.ClientFlagSyncHandler;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class PlayerFlagSyncMessage {
	private final List<String> countries;

	public PlayerFlagSyncMessage(List<String> countries) {
		this.countries = countries;
	}

	public PlayerFlagSyncMessage(FriendlyByteBuf buffer) {
		int size = buffer.readVarInt();
		this.countries = new ArrayList<>();
		for (int i = 0; i < size; i++)
			this.countries.add(buffer.readUtf());
	}

	public static void buffer(PlayerFlagSyncMessage message, FriendlyByteBuf buffer) {
		buffer.writeVarInt(message.countries.size());
		for (String country : message.countries)
			buffer.writeUtf(country);
	}

	public static void handler(PlayerFlagSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
		NetworkEvent.Context context = contextSupplier.get();
		context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientFlagSyncHandler.apply(message.countries)));
		context.setPacketHandled(true);
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		NationalityflagsMod.addNetworkMessage(PlayerFlagSyncMessage.class, PlayerFlagSyncMessage::buffer, PlayerFlagSyncMessage::new, PlayerFlagSyncMessage::handler);
	}
}