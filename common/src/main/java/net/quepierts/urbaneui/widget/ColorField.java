package net.quepierts.urbaneui.widget;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.quepierts.urbaneui.ColorHelper;
import net.quepierts.urbaneui.UuiRenderPipelines;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

@Setter
@Getter
public class ColorField extends AbstractWidget {

    private static final Identifier DUMMY = Identifier.fromNamespaceAndPath("e", "e");

    private int color = 0xffff0000;
    private int hueColor = 0xffff0000;

    private float hue = 0.0f;
    private float saturation = 0.0f;
    private float brightness = 1.0f;

    private Consumer<Integer> callback;

    public ColorField(int x, int y, int scale) {
        super(x, y, scale, scale, Component.literal("Color Field"));
    }

    public void setColor(int color) {
        if (color != this.color) {
            this.color = color;
            ColorHelper.HSVColor hsv = ColorHelper.toHSV(color);
            this.setHSV(hsv);
        }
    }

    public void setHue(float hue) {
        if (hue != this.hue) {
            this.hue = hue;
            this.hueColor = ColorHelper.getHueColor(this.hue);
            this.updateColor();
        }
    }

    public void setSaturation(float saturation) {
        if (saturation != this.saturation) {
            this.saturation = saturation;
            this.updateColor();
        }
    }

    public void setBrightness(float brightness) {
        if (brightness != this.brightness) {
            this.brightness = brightness;
            this.updateColor();
        }
    }

    public void setHSV(ColorHelper.HSVColor hsv) {
        this.hue = hsv.hue();
        this.saturation = hsv.saturation();
        this.brightness  = hsv.brightness();

        this.hueColor = ColorHelper.getHueColor(this.hue);
        this.updateColor();
    }

    @Override
    protected void extractWidgetRenderState(
            final GuiGraphicsExtractor  graphics,
            int                         mouseX,
            int                         mouseY,
            float                       partialTick
    ) {

        int scale = this.getWidth() - 4;

        int iLeft = this.getX() + 2;
        int iTop = this.getY() + 2;

        this.drawColorField(graphics, iLeft, iTop, scale);
        graphics.outline(this.getX(), this.getY(), this.getWidth(), this.getHeight(), 0xffffffff);

        int sx = (int) (iLeft + this.saturation * scale);
        int sy = (int) (iTop + (1 - this.brightness) * scale);

        graphics.fill(sx - 3, sy - 3, sx + 3, sy + 3, 0xffffffff);
        graphics.fill(sx - 2, sy - 2, sx + 2, sy + 2, this.color);

    }

    @Override
    public void onClick(final MouseButtonEvent event, final boolean doubleClick) {

        var mouseX  = event.x();
        var mouseY  = event.y();

        float rx = ((float) mouseX - (this.getX() + 2)) / (this.getWidth() - 4);
        float ry = 1.0f - ((float) mouseY - (this.getY() + 2)) / (this.getHeight() - 4);

        this.saturation = Math.clamp(rx, 0.0f, 1.0f);
        this.brightness = Math.clamp(ry, 0.0f, 1.0f);
        this.updateColor();

    }

    @Override
    protected void onDrag(final @NonNull MouseButtonEvent event, final double dx, final double dy) {
        this.onClick(event, false);
    }

    @Override
    protected void updateWidgetNarration(@NotNull NarrationElementOutput output) {

    }

    private void updateColor() {
        this.color = ColorHelper.toRGB(this.hue, this.saturation, this.brightness);
        if (this.callback != null) {
            this.callback.accept(this.color);
        }
    }

    private void drawColorField(
            final GuiGraphicsExtractor  graphics,
            int                         left,
            int                         top,
            int                         scale
    ) {

        graphics.blit(
                UuiRenderPipelines.COLOR_FIELD,
                DUMMY,
                left, top, 0, 0,
                scale, scale, scale, scale,
                this.hueColor
        );
    }
}
