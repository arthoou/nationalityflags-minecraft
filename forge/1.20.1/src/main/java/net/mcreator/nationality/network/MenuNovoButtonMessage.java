package net.mcreator.nationality.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;

import net.mcreator.nationality.procedures.VenezuelaProcedure;
import net.mcreator.nationality.procedures.SuicaProcedure;
import net.mcreator.nationality.procedures.ReinoProcedure;
import net.mcreator.nationality.procedures.PortugalProcedure;
import net.mcreator.nationality.procedures.PortoProcedure;
import net.mcreator.nationality.procedures.PeruProcedure;
import net.mcreator.nationality.procedures.PaisesProcedure;
import net.mcreator.nationality.procedures.Page2Procedure;
import net.mcreator.nationality.procedures.NoruegaProcedure;
import net.mcreator.nationality.procedures.MexicoProcedure;
import net.mcreator.nationality.procedures.JapaoProcedure;
import net.mcreator.nationality.procedures.ItaliaProcedure;
import net.mcreator.nationality.procedures.InglaterraProcedure;
import net.mcreator.nationality.procedures.IndiaProcedure;
import net.mcreator.nationality.procedures.HondurasProcedure;
import net.mcreator.nationality.procedures.FrancaProcedure;
import net.mcreator.nationality.procedures.FinlandiaProcedure;
import net.mcreator.nationality.procedures.EuaProcedure;
import net.mcreator.nationality.procedures.EspanhaProcedure;
import net.mcreator.nationality.procedures.DrcProcedure;
import net.mcreator.nationality.procedures.CoreiaProcedure;
import net.mcreator.nationality.procedures.ColombiaProcedure;
import net.mcreator.nationality.procedures.ChileProcedure;
import net.mcreator.nationality.procedures.CanadaProcedure;
import net.mcreator.nationality.procedures.BrasilProcedure;
import net.mcreator.nationality.procedures.BoliviaProcedure;
import net.mcreator.nationality.procedures.AustraliaProcedure;
import net.mcreator.nationality.procedures.ArgentinaProcedure;
import net.mcreator.nationality.procedures.AndorraProcedure;
import net.mcreator.nationality.procedures.AlgeriaProcedure;
import net.mcreator.nationality.procedures.AlemanhaProcedure;
import net.mcreator.nationality.NationalityflagsMod;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class MenuNovoButtonMessage {
	private final int buttonID, x, y, z;

	public MenuNovoButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public MenuNovoButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(MenuNovoButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(MenuNovoButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
		NetworkEvent.Context context = contextSupplier.get();
		context.enqueueWork(() -> handleButtonAction(context.getSender(), message.buttonID, message.x, message.y, message.z));
		context.setPacketHandled(true);
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		if (entity == null)
			return;
		Level world = entity.level();
		if (!world.hasChunkAt(entity.blockPosition()))
			return;
		if (buttonID == 0) {

			AlgeriaProcedure.execute(entity);
		}
		if (buttonID == 1) {

			AndorraProcedure.execute(entity);
		}
		if (buttonID == 2) {

			ArgentinaProcedure.execute(entity);
		}
		if (buttonID == 3) {

			AustraliaProcedure.execute(entity);
		}
		if (buttonID == 4) {

			BoliviaProcedure.execute(entity);
		}
		if (buttonID == 5) {

			BrasilProcedure.execute(entity);
		}
		if (buttonID == 6) {

			CanadaProcedure.execute(entity);
		}
		if (buttonID == 7) {

			ChileProcedure.execute(entity);
		}
		if (buttonID == 8) {

			ColombiaProcedure.execute(entity);
		}
		if (buttonID == 9) {

			DrcProcedure.execute(entity);
		}
		if (buttonID == 10) {

			InglaterraProcedure.execute(entity);
		}
		if (buttonID == 11) {

			FinlandiaProcedure.execute(entity);
		}
		if (buttonID == 12) {

			FrancaProcedure.execute(entity);
		}
		if (buttonID == 13) {

			AlemanhaProcedure.execute(entity);
		}
		if (buttonID == 14) {

			HondurasProcedure.execute(entity);
		}
		if (buttonID == 15) {

			IndiaProcedure.execute(entity);
		}
		if (buttonID == 16) {

			ItaliaProcedure.execute(entity);
		}
		if (buttonID == 17) {

			JapaoProcedure.execute(entity);
		}
		if (buttonID == 18) {

			MexicoProcedure.execute(entity);
		}
		if (buttonID == 19) {

			PaisesProcedure.execute(entity);
		}
		if (buttonID == 20) {

			NoruegaProcedure.execute(entity);
		}
		if (buttonID == 21) {

			PeruProcedure.execute(entity);
		}
		if (buttonID == 22) {

			PortugalProcedure.execute(entity);
		}
		if (buttonID == 23) {

			PortoProcedure.execute(entity);
		}
		if (buttonID == 24) {

			CoreiaProcedure.execute(entity);
		}
		if (buttonID == 25) {

			EspanhaProcedure.execute(entity);
		}
		if (buttonID == 26) {

			SuicaProcedure.execute(entity);
		}
		if (buttonID == 27) {

			ReinoProcedure.execute(entity);
		}
		if (buttonID == 28) {

			EuaProcedure.execute(entity);
		}
		if (buttonID == 29) {

			VenezuelaProcedure.execute(entity);
		}
		if (buttonID == 30) {

			Page2Procedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		NationalityflagsMod.addNetworkMessage(MenuNovoButtonMessage.class, MenuNovoButtonMessage::buffer, MenuNovoButtonMessage::new, MenuNovoButtonMessage::handler);
	}
}