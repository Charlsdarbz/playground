package me.darbz.playground.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class HUDUtils {
    public boolean isHoveringAboveUIElement(double mouseX, double mouseY, double x, double y, double width, double height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
    public void drawCenteredText(GuiGraphics graphics, String text, int offsetX, int offsetY, int color) {
        graphics.drawCenteredString(Minecraft.getInstance().font, Component.literal(text), 322 + offsetX, 180 + offsetY, color);
    }
}
