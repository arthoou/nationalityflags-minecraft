package net.mcreator.nationality.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderNameTagEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import net.minecraft.world.entity.player.Player;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class ClientNameTagEvents {
	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void onRenderNameTag(RenderNameTagEvent event) {
		if (event.getEntity() instanceof Player player)
			event.setContent(ClientFlagPrefixFormatter.addPrefixFromPlayer(player, event.getContent()));
	}
}