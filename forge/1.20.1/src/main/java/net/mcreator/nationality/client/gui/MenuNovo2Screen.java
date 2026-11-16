package net.mcreator.nationality.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.nationality.world.inventory.MenuNovo2Menu;
import net.mcreator.nationality.procedures.FlagPrefixData;
import net.mcreator.nationality.network.MenuNovo2ButtonMessage;
import net.mcreator.nationality.init.NationalityflagsModScreens;
import net.mcreator.nationality.NationalityflagsMod;

import com.mojang.blaze3d.systems.RenderSystem;

public class MenuNovo2Screen extends AbstractContainerScreen<MenuNovo2Menu> implements NationalityflagsModScreens.ScreenAccessor {
	private static final String[] TEAM_NAMES = {"Letonia", "Tchequia", "Indonesia", "Austria", "Guatemala", "Romenia", "Croacia", "Belgica", "AfricaSul", "Ucrania", "Russia", "Polonia", "Grecia", "China", "Turquia", "Paraguai", "Uruguai", "Tailandia", "Dinamarca", "Suecia", "Irlanda", "Bangladesh", "Vietna", "Egito", "Singapura", "Malasia", "Filipinas", "ArabiaSaudita", "Nigeria", "Gana"};
	private static final String[] ENGLISH_NAMES = {"Latvia", "Czechia", "Indonesia", "Austria", "Guatemala", "Romania", "Croatia", "Belgium", "South Africa", "Ukraine", "Russia", "Poland", "Greece", "China", "Turkey", "Paraguay", "Uruguay", "Thailand", "Denmark", "Sweden", "Ireland", "Bangladesh", "Vietnam", "Egypt", "Singapore", "Malaysia", "Philippines", "Saudi Arabia", "Nigeria", "Ghana"};
	private static final String[] FLAG_CHARS = {"\ue940", "\ue941", "\ue942", "\ue943", "\ue944", "\ue945", "\ue946", "\ue947", "\ue948", "\ue933", "\ue931", "\ue934", "\ue932", "\ue935", "\ue936", "\ue937", "\ue938", "\ue949", "\ue94a", "\ue94b", "\ue94c", "\ue94d", "\ue94e", "\ue94f", "\ue950", "\ue951", "\ue939", "\ue952", "\ue953", "\ue954"};
	private static final int[] BUTTON_X = {-119, -75, -30, 15, 59, 104, -119, -74, -30, 15, 59, 104, -119, -75, -30, 15, 59, 104, -119, -75, -30, 14, 59, 104, -119, -75, -30, 14, 59, 104};
	private static final int[] BUTTON_Y = {-86, -86, -86, -86, -86, -86, -43, -43, -43, -43, -43, -43, 0, 0, 0, 0, 0, 0, 43, 43, 42, 42, 42, 42, 86, 86, 86, 86, 86, 86};
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private final ImageButton[] flagButtons = new ImageButton[TEAM_NAMES.length];
	ImageButton imagebutton_seta2;

	public MenuNovo2Screen(MenuNovo2Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 10;
		this.imageHeight = 10;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		renderFlagPreview(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(ResourceLocation.parse("nationalityflags:textures/screens/selector2.png"), this.leftPos + -128, this.topPos + -154, 0, 0, 279, 306, 279, 306);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		String playerName = entity == null ? "" : entity.getDisplayName().getString();
		guiGraphics.drawString(this.font, playerName, 12 - this.font.width(playerName) / 2, -112, -1, false);
	}

	@Override
	public void init() {
		super.init();
		for (int i = 0; i < TEAM_NAMES.length; i++) {
			final int buttonId = i;
			String atlas = buttonId == 0 ? "imagebutton_tekete.png" : "imagebutton_tekete" + buttonId + ".png";
			flagButtons[i] = new ImageButton(this.leftPos + BUTTON_X[i], this.topPos + BUTTON_Y[i], 38, 36, 0, 0, 36, ResourceLocation.parse("nationalityflags:textures/screens/atlas/" + atlas), 38, 72, e -> {
				playSelectSound();
				int x = MenuNovo2Screen.this.x;
				int y = MenuNovo2Screen.this.y;
				NationalityflagsMod.PACKET_HANDLER.sendToServer(new MenuNovo2ButtonMessage(buttonId, x, y, z));
				MenuNovo2ButtonMessage.handleButtonAction(entity, buttonId, x, y, z);
			}) {
				@Override
				public void playDownSound(SoundManager soundManager) {
				}
			};
			this.addRenderableWidget(flagButtons[i]);
		}
		imagebutton_seta2 = new ImageButton(this.leftPos + -156, this.topPos + -12, 25, 25, 0, 0, 25, ResourceLocation.parse("nationalityflags:textures/screens/atlas/imagebutton_seta2.png"), 25, 50, e -> {
			int x = MenuNovo2Screen.this.x;
			int y = MenuNovo2Screen.this.y;
			NationalityflagsMod.PACKET_HANDLER.sendToServer(new MenuNovo2ButtonMessage(30, x, y, z));
		});
		this.addRenderableWidget(imagebutton_seta2);
	}

	private void playSelectSound() {
		if (this.minecraft != null)
			this.minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_HAT, 1.25F));
	}

	private void renderFlagPreview(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		for (int i = 0; i < TEAM_NAMES.length; i++) {
			int x = this.leftPos + BUTTON_X[i];
			int y = this.topPos + BUTTON_Y[i];
			if (mouseX >= x && mouseX < x + 38 && mouseY >= y && mouseY < y + 36) {
				String playerName = entity == null ? "" : entity.getName().getString();
				guiGraphics.renderTooltip(this.font, Component.literal(FLAG_CHARS[i] + " \ue999 " + playerName), mouseX, mouseY);
				return;
			}
		}
	}


	private String selectedTeamName() {
		if (entity == null)
			return null;
		return FlagPrefixData.selectedCountry(entity);
	}
}
