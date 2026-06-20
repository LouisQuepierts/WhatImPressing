package net.quepierts.urbaneui.inspector;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class InspectorKeyBox extends InspectorModifyWidget<InputConstants.Key> {
    private boolean active = false;
    private InputConstants.Key key;

    public InspectorKeyBox(Component message, Supplier<InputConstants.Key> getter, Consumer<InputConstants.Key> setter) {
        super(22, message, getter, setter);
        this.key = getter.get();
    }

    @Override
    public void render(@NonNull GuiGraphicsExtractor graphics, int width, int mouseX, int mouseY, float partialTick, boolean hovered) {
        int buttonWidth = Math.min(width / 2, 100);
        int left = width - buttonWidth;

        graphics.textWithWordWrap(Minecraft.getInstance().font, this.message, 0, 8, left, 0xffffffff);


        int hover = hovered ? mouseY / 20 : -1;
        graphics.fill(left, 2, width, 22, 0xbb000000);
        if (this.active && this.isFocused()) {
            graphics.outline(left, 2, buttonWidth, 20, 0xffbbbbff);
        } else if (hover == 0) {
            graphics.outline(left, 2, buttonWidth, 20, 0xffffffff);
        }

        int half = buttonWidth / 2;
        graphics.centeredText(
                Minecraft.getInstance().font,
                this.key.getDisplayName(),
                left + half, 8,
                0xffffffff
        );
    }

    @Override
    public void onMousePressed(final MouseButtonEvent event, final boolean doubleClick, int width) {
        if (event.button() != 0) {
            return;
        }

        this.active = !this.active;
    }

    @Override
    public boolean onKeyPressed(final KeyEvent event) {
        if (!this.active) {
            return false;
        }

        this.key = InputConstants.getKey(event);
        this.setter.accept(this.key);
        this.active = false;
        return true;
    }

    @Override
    public void setFocused(boolean focused) {
        super.setFocused(focused);
        if (!focused) {
            this.active = false;
        }
    }

    @Override
    public boolean paste(InspectorWidget copy) {
        if (copy instanceof InspectorKeyBox box) {
            this.key = box.key;
            this.setter.accept(this.key);
            return true;
        }
        return false;
    }
}
