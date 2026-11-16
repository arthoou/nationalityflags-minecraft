/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.nationality.init;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.gui.screens.MenuScreens;

import net.mcreator.nationality.client.gui.MenuNovoScreen;
import net.mcreator.nationality.client.gui.MenuNovo2Screen;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NationalityflagsModScreens {
	@SubscribeEvent
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			MenuScreens.register(NationalityflagsModMenus.MENU_NOVO.get(), MenuNovoScreen::new);
			MenuScreens.register(NationalityflagsModMenus.MENU_NOVO_2.get(), MenuNovo2Screen::new);
		});
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}