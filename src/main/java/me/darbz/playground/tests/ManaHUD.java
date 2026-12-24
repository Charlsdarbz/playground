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
        if (!Playground.DISPLAY_ANY_HUD_THAT_ARENT_MM_HUD) return;
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;

        int mana = player.getData(ModAttachments.PLAYER_MANA);

        int barWidth = 120;
        int barHeight = 10;

        int clampedMana = Math.max(0, Math.min(mana, PlayerData.MAX_MANA));

        int filledWidth = (int) ((float) clampedMana / PlayerData.MAX_MANA * barWidth);

        graphics.fill(
                120, 150,
                120 + filledWidth, 150 + barHeight,
                0xFFFF0016
        );

        graphics.renderOutline(
                120, 150,
                barWidth, barHeight,
                0xFFFFFFFF
        );
        graphics.drawCenteredString(Minecraft.getInstance().font,
                Component.literal( player.getData(ModAttachments.PLAYER_MANA) + "/400")
                        .withStyle(Style.EMPTY.withBold(true)),
                174, 135, 0xFFFFFFFF);

    }
}
