package com.arthou.nationalityflags;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

final class FlagSelectorScreen extends Screen {
    private static final ResourceLocation PAGE_1_TEXTURE = NationalityFlags.id("textures/screens/selector.png");
    private static final ResourceLocation PAGE_2_TEXTURE = NationalityFlags.id("textures/screens/selector2.png");
    private static final ResourceLocation NEXT_TEXTURE = NationalityFlags.id("textures/screens/image-removebg-preview.png");
    private static final ResourceLocation PREVIOUS_TEXTURE = NationalityFlags.id("textures/screens/seta2.png");

    private static final int GUI_WIDTH = 279;
    private static final int GUI_HEIGHT = 306;
    private static final int TEX_WIDTH = 1199;
    private static final int TEX_HEIGHT = 1312;
    private static final int ARROW_SIZE = 25;
    private static final int ARROW_OFFSET = ARROW_SIZE + 5;
    private static final int ARROW_Y = (GUI_HEIGHT - ARROW_SIZE) / 2;
    private static final int[] BUTTON_X = {9, 53, 98, 143, 187, 232, 9, 54, 98, 143, 187, 232, 9, 53, 98, 143, 187, 232, 9, 53, 98, 142, 187, 232, 9, 53, 98, 142, 187, 232};
    private static final int[] BUTTON_Y = {68, 68, 68, 68, 68, 68, 111, 111, 111, 111, 111, 111, 154, 154, 154, 154, 154, 154, 197, 197, 196, 196, 196, 196, 240, 240, 240, 240, 240, 240};

    private final int page;
    private float scale;
    private float left;
    private float top;

    FlagSelectorScreen(int page) {
        super(Component.literal("Flags"));
        this.page = page;
    }

    @Override
    protected void init() {
        float availableWidth = Math.max(1, width - 12);
        float availableHeight = Math.max(1, height - 12);
        scale = Math.min(1, Math.min(availableWidth / (GUI_WIDTH + 2 * ARROW_OFFSET), availableHeight / GUI_HEIGHT));
        left = (width - GUI_WIDTH * scale) / 2;
        top = (height - GUI_HEIGHT * scale) / 2;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.pose().pushPose();
        graphics.pose().translate(left, top, 0);
        graphics.pose().scale(scale, scale, 1);
        graphics.blit(page == 0 ? PAGE_1_TEXTURE : PAGE_2_TEXTURE, 0, 0, GUI_WIDTH, GUI_HEIGHT, 0, 0, TEX_WIDTH, TEX_HEIGHT, TEX_WIDTH, TEX_HEIGHT);
        graphics.blit(page == 0 ? NEXT_TEXTURE : PREVIOUS_TEXTURE, arrowX(), ARROW_Y, 0, 0, ARROW_SIZE, ARROW_SIZE, ARROW_SIZE, ARROW_SIZE);
        if (minecraft.player != null) {
            Component name = FlagClientState.decorate(minecraft.player.getUUID(), minecraft.player.getName());
            graphics.drawString(font, name, (GUI_WIDTH - font.width(name)) / 2, 42, 0xFFFFFFFF, false);
        }
        graphics.pose().popPose();

        FlagCountry hovered = countryAt((mouseX - left) / scale, (mouseY - top) / scale);
        if (hovered != null && minecraft.player != null) {
            Component preview = FlagData.decorate(FlagData.prefixFor(hovered), minecraft.player.getName());
            graphics.renderTooltip(font, preview, mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return super.mouseClicked(mouseX, mouseY, button);
        }

        double x = (mouseX - left) / scale;
        double y = (mouseY - top) / scale;
        FlagCountry country = countryAt(x, y);
        if (country != null) {
            FlagClientBootstrap.selectFlag(country);
            return true;
        }

        int arrowX = arrowX();
        if (x >= arrowX && x < arrowX + ARROW_SIZE && y >= ARROW_Y && y < ARROW_Y + ARROW_SIZE) {
            minecraft.setScreen(new FlagSelectorScreen(1 - page));
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private int arrowX() {
        return page == 0 ? GUI_WIDTH + 5 : -ARROW_OFFSET;
    }

    private FlagCountry countryAt(double x, double y) {
        FlagCountry[] countries = page == 0 ? FlagCountry.PAGE_1 : FlagCountry.PAGE_2;
        for (int i = 0; i < countries.length; i++) {
            if (x >= BUTTON_X[i] && x < BUTTON_X[i] + 38 && y >= BUTTON_Y[i] && y < BUTTON_Y[i] + 36) {
                return countries[i];
            }
        }
        return null;
    }
}
