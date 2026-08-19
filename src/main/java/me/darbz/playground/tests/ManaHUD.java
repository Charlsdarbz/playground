package me.darbz.playground.tests;

import me.darbz.playground.Playground;
import me.darbz.playground.attachment.ModAttachments;
import me.darbz.playground.attachment.PlayerData;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;

public class ManaHUD {
    public static void render(GuiGraphics graphics) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;

        int mana = player.getData(ModAttachments.PLAYER_MANA);

        int barWidth = 230;
        int filledWidth = (int)((float) barWidth
                * Math.min(mana, PlayerData.MAX_MANA)
                / PlayerData.MAX_MANA);

        graphics.fill(120, 150, 120 + filledWidth, 160, 0xFFFF0016);
        graphics.renderOutline(120, 150, 110, 10, 0xFFFFFFFF);
        graphics.drawCenteredString(Minecraft.getInstance().font,
                Component.literal( player.getData(ModAttachments.PLAYER_MANA) + "/400")
                        .withStyle(Style.EMPTY.withBold(true)),
                174, 135, 0xFFFFFFFF);

    }
}
