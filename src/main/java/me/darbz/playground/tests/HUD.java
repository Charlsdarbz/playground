package me.darbz.playground.tests;

import me.darbz.playground.Config;
import me.darbz.playground.Playground;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class HUD extends Screen {

    private int width = Config.WIDTH.get();
    private int height = Config.HEIGHT.get();

    private boolean isDragging = false;
    private double x = Config.X.get();
    private double y = Config.Y.get();

    public HUD(Component title) {
        super(title);
    }

    @Override
    public void init() {
        //this.addRenderableWidget(new TestWidget(0, 0, 40, 20, Component.literal("Hiiiii")));
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);

        if (isDragging) {
            x = mouseX - (double) width / 2;
            y = mouseY - (double) height / 2;
        }
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                Identifier.withDefaultNamespace("textures/block/diamond_block.png"),
                (int) x, (int) y,
                0, 0,
                width, height,
                width, height
        );



        graphics.drawCenteredString(
                this.font,
                Component.literal(/*"X:" + x + ", Y:" + y + */ "Size: " + width + "x" + height),
                40, 320,
                0xFFFFFFFF
        );


        graphics.drawCenteredString(this.font, Component.literal("| Click and Hold to Drag : Scroll wheel to resize |"), 320, 5, 0xFFFFFFFF);


    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.buttonInfo().input() != 0) return false;
        if (Playground.hudUtils.isHoveringAboveUIElement(event.x(), event.y(), x, y, width, height)) {
            isDragging = !isDragging;
            Playground.LOGGER.info("isDragging: " + isDragging);
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {

        isDragging = false;


        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {

        if (!Playground.hudUtils.isHoveringAboveUIElement(mouseX, mouseY, x, y, width, height)) {return false;}

        double scaleFactor = 1.0 + (scrollY * 0.1);

        this.width = Math.clamp((int) (this.width * scaleFactor), 20, 60);
        this.height = Math.clamp((int) (this.height * scaleFactor), 20, 60);

        return true;
    }


    @Override
    public void onClose() {
        Config.WIDTH.set(this.width);
        Config.HEIGHT.set(this.height);
        Config.X.set((int) x);
        Config.Y.set((int) y);
        isDragging = false;

        Config.WIDTH.save();
        super.onClose();
    }


    public class TestWidget extends AbstractWidget {

        public TestWidget(int x, int y, int width, int height, Component message) {
            super(x, y, width, height, message);
        }



        private int tick = 0;
        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            Minecraft client = Minecraft.getInstance();
            if (this.isHovered) {
                tick = (tick + 1) % 400;
            } else {
                tick = 0;
            }

            guiGraphics.fill(this.getX(), this.getY(), this.getX() + this.getWidth() + (this.isHovered ? tick : 0), this.getY() + this.getHeight() + (this.isHovered ? tick : 0), this.isHovered ? 0xFFFFFFFF : 0xFF000000);
            guiGraphics.renderOutline(this.getX(), this.getY(), this.getWidth(), this.getHeight(), this.isHovered ? 0xFF40F313 : 0xFFFF0A0A);
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            narrationElementOutput.add(NarratedElementType.TITLE, Component.literal("Something"));
        }


    }
}
