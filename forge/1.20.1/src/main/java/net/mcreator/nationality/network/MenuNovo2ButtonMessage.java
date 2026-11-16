package net.mcreator.nationality.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;

import net.mcreator.nationality.procedures.Page1Procedure;
import net.mcreator.nationality.procedures.AfricaSulProcedure;
import net.mcreator.nationality.procedures.ArabiaSauditaProcedure;
import net.mcreator.nationality.procedures.AustriaProcedure;
import net.mcreator.nationality.procedures.BangladeshProcedure;
import net.mcreator.nationality.procedures.BelgicaProcedure;
import net.mcreator.nationality.procedures.ChinaProcedure;
import net.mcreator.nationality.procedures.CroaciaProcedure;
import net.mcreator.nationality.procedures.DinamarcaProcedure;
import net.mcreator.nationality.procedures.EgitoProcedure;
import net.mcreator.nationality.procedures.EquadorProcedure;
import net.mcreator.nationality.procedures.FilipinasProcedure;
import net.mcreator.nationality.procedures.GanaProcedure;
import net.mcreator.nationality.procedures.GreciaProcedure;
import net.mcreator.nationality.procedures.GuatemalaProcedure;
import net.mcreator.nationality.procedures.IndonesiaProcedure;
import net.mcreator.nationality.procedures.IrlandaProcedure;
import net.mcreator.nationality.procedures.LetoniaProcedure;
import net.mcreator.nationality.procedures.MalasiaProcedure;
import net.mcreator.nationality.procedures.NigeriaProcedure;
import net.mcreator.nationality.procedures.ParaguaiProcedure;
import net.mcreator.nationality.procedures.PoloniaProcedure;
import net.mcreator.nationality.procedures.RomeniaProcedure;
import net.mcreator.nationality.procedures.RussiaProcedure;
import net.mcreator.nationality.procedures.SingapuraProcedure;
import net.mcreator.nationality.procedures.SueciaProcedure;
import net.mcreator.nationality.procedures.TailandiaProcedure;
import net.mcreator.nationality.procedures.TchequiaProcedure;
import net.mcreator.nationality.procedures.TurquiaProcedure;
import net.mcreator.nationality.procedures.UcraniaProcedure;
import net.mcreator.nationality.procedures.UruguaiProcedure;
import net.mcreator.nationality.procedures.VietnaProcedure;
import net.mcreator.nationality.NationalityflagsMod;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class MenuNovo2ButtonMessage {
	private final int buttonID, x, y, z;

	public MenuNovo2ButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public MenuNovo2ButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(MenuNovo2ButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(MenuNovo2ButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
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

			LetoniaProcedure.execute(entity);
		}
		if (buttonID == 1) {

			TchequiaProcedure.execute(entity);
		}
		if (buttonID == 2) {

			IndonesiaProcedure.execute(entity);
		}
		if (buttonID == 3) {

			AustriaProcedure.execute(entity);
		}
		if (buttonID == 4) {

			GuatemalaProcedure.execute(entity);
		}
		if (buttonID == 5) {

			RomeniaProcedure.execute(entity);
		}
		if (buttonID == 6) {

			CroaciaProcedure.execute(entity);
		}
		if (buttonID == 7) {

			BelgicaProcedure.execute(entity);
		}
		if (buttonID == 8) {

			AfricaSulProcedure.execute(entity);
		}
		if (buttonID == 9) {

			UcraniaProcedure.execute(entity);
		}
		if (buttonID == 10) {

			RussiaProcedure.execute(entity);
		}
		if (buttonID == 11) {

			PoloniaProcedure.execute(entity);
		}
		if (buttonID == 12) {

			GreciaProcedure.execute(entity);
		}
		if (buttonID == 13) {

			ChinaProcedure.execute(entity);
		}
		if (buttonID == 14) {

			TurquiaProcedure.execute(entity);
		}
		if (buttonID == 15) {

			ParaguaiProcedure.execute(entity);
		}
		if (buttonID == 16) {

			UruguaiProcedure.execute(entity);
		}
		if (buttonID == 17) {

			TailandiaProcedure.execute(entity);
		}
		if (buttonID == 18) {

			DinamarcaProcedure.execute(entity);
		}
		if (buttonID == 19) {

			SueciaProcedure.execute(entity);
		}
		if (buttonID == 20) {

			IrlandaProcedure.execute(entity);
		}
		if (buttonID == 21) {

			BangladeshProcedure.execute(entity);
		}
		if (buttonID == 22) {

			VietnaProcedure.execute(entity);
		}
		if (buttonID == 23) {

			EgitoProcedure.execute(entity);
		}
		if (buttonID == 24) {

			SingapuraProcedure.execute(entity);
		}
		if (buttonID == 25) {

			MalasiaProcedure.execute(entity);
		}
		if (buttonID == 26) {

			FilipinasProcedure.execute(entity);
		}
		if (buttonID == 27) {

			ArabiaSauditaProcedure.execute(entity);
		}
		if (buttonID == 28) {

			NigeriaProcedure.execute(entity);
		}
		if (buttonID == 29) {

			GanaProcedure.execute(entity);
		}
		if (buttonID == 30) {

			Page1Procedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		NationalityflagsMod.addNetworkMessage(MenuNovo2ButtonMessage.class, MenuNovo2ButtonMessage::buffer, MenuNovo2ButtonMessage::new, MenuNovo2ButtonMessage::handler);
	}
}
