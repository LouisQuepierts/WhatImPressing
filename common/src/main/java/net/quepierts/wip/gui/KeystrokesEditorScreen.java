package net.quepierts.wip.gui;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.quepierts.urbaneui.widget.Inspector;
import net.quepierts.wip.gui.widget.EditorWindow;

import java.util.Iterator;

public class KeystrokesEditorScreen extends Screen {
    private static final Component HINT_ADD = Component.translatable("hint.wip.add");
    private static final Component HINT_DEL = Component.translatable("hint.wip.del");

    private final EditorWindow window;
    private final Inspector inspector;

    public KeystrokesEditorScreen() {
        super(Component.translatable("menu.wip.editor"));
        KeystrokesDisplayLayer.INSTANCE.setHide(true);

        this.window = EditorWindow.getInstance();

        int left = this.window.getWidth() + this.window.getX() + 8;
        int width = Minecraft.getInstance().getWindow().getGuiScaledWidth() - left;
        this.inspector = new Inspector(left, 0, width, Minecraft.getInstance().getWindow().getGuiScaledHeight());

        this.addRenderableWidget(this.window);
        this.addRenderableWidget(this.inspector);

        this.inspector.setInspectObject(this.window);
    }

    @Override
    public void extractRenderState(
            final GuiGraphicsExtractor  graphics,
            final int                   mouseX,
            final int                   mouseY,
            final float                 partialTick
    ) {
        Window window = this.minecraft.getWindow();
        int screenWidth = window.getGuiScaledWidth();
        int screenHeight = window.getGuiScaledHeight();

        this.extractBlurredBackground(graphics);
        graphics.fill(0, 0, screenWidth, screenHeight, 0x80000000);

        drawHint(graphics, 2, screenHeight, "A", HINT_ADD);
        drawHint(graphics, 14, screenHeight, "X", HINT_DEL);
        this.window.extractRenderState(graphics, mouseX, mouseY, partialTick);
        this.inspector.extractRenderState(graphics, mouseX, mouseY, partialTick);
    }


    private void drawHint(GuiGraphicsExtractor graphics, int y, int bottom, String key, Component hint) {
        int srcY = bottom - y;
        graphics.fill(2, srcY - 10, 23, srcY, 0xff000000);
        graphics.fill(3, srcY - 9, 22, srcY - 1, 0xff606060);
        graphics.centeredText(this.font, key, 13, srcY - 9, 0xffffffff);
        graphics.text(this.font, hint, 26, srcY - 9, 0xffffffff);
    }

    @Override
    public void resize(final int width, final int height) {
        this.window.resize();

        int left = this.window.getWidth() + this.window.getX() + 8;
        int inspectorWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth() - left;

        this.inspector.setRectangle(inspectorWidth, Minecraft.getInstance().getWindow().getGuiScaledHeight(), left, 0);
    }

    @Override
    public boolean mouseClicked(final MouseButtonEvent event, final boolean doubleClick) {
        final var button = event.button();
        if (this.getFocused() != null && this.getFocused().mouseClicked(event, doubleClick)) {
            if (button == 0) {
                this.setDragging(true);
            }
            return true;
        }

        Iterator<? extends GuiEventListener> iterator = this.children().iterator();

        GuiEventListener guieventlistener;
        do {
            if (!iterator.hasNext()) {
                return false;
            }

            guieventlistener = iterator.next();
        } while(!guieventlistener.mouseClicked(event, doubleClick));

        this.setFocused(guieventlistener);
        if (button == 0) {
            this.setDragging(true);
        }

        return true;
    }

    @Override
    public void onClose() {
        super.onClose();
        KeystrokesDisplayLayer.INSTANCE.setHide(false);

        this.window.save();
    }
}
