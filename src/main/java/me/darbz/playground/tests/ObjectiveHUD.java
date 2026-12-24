package me.darbz.playground.tests;

import me.darbz.playground.Config;
import me.darbz.playground.Playground;
import me.darbz.playground.util.TextUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.apache.commons.lang3.RandomUtils;

import java.util.List;



public class ObjectiveHUD {
    private static List<? extends String> objectives = Config.OBJECTIVES.get();
    private static int randomNum = RandomUtils.nextInt(0, objectives.size());

    private static final int COMPLETE_COLOR = 0xFF66FF66;
    private static final int NOT_COMPLETE_COLOR = 0xFFF05D5D;
    private static final int INFO_COLOR = 0xFF7270FF;

    public static boolean objectiveComplete = false;
    public static String objective;

    public static void render(GuiGraphics graphics, int mouseX, int mouseY) {
        if (!Playground.DISPLAY_OBJECTIVE_HUD || !Playground.DISPLAY_ANY_HUD_THAT_ARENT_MM_HUD) return;
        Minecraft mc = Minecraft.getInstance();
        objective = objectives.get(randomNum);
        int remaining = objective.equals("kill_10_zombies") ? 10 - Playground.zombieKills : 64 - Playground.stoneMined;

        if (objective != null)
            graphics.drawCenteredString(mc.font, Component.literal(TextUtils.format(TextUtils.toSmallCaps(objective))), 322, 180, objectiveComplete ? COMPLETE_COLOR : NOT_COMPLETE_COLOR);
            graphics.drawCenteredString(mc.font, Component.literal(TextUtils.toSmallCaps("Remaining ") + remaining).withStyle(Style.EMPTY.withBold(true)), 322, 180 + 14, INFO_COLOR);
    }
}
