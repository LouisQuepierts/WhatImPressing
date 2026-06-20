package net.quepierts.urbaneui.widget;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.quepierts.urbaneui.ColorHelper;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

@Setter
@Getter
public class ColorSpectrum extends AbstractWidget {
    private static final int[] SPECTRUM = {
            0xffff0000,
            0xffffff00,
            0xff00ff00,
            0xff00ffff,
            0xff0000ff,
            0xffff00ff,
            0xffff0000
    };

    private float hue = 0.0f;
    private Consumer<Float> callback;

    public ColorSpectrum(int pX, int pY, int pWidth, int pHeight) {
        super(pX, pY, pWidth, pHeight, Component.literal("Color Spectrum"));
    }

    public int getColor() {
        return ColorHelper.getHueColor(this.hue);
    }

    @Override
    protected void extractWidgetRenderState(
            final @NonNull GuiGraphicsExtractor graphics,
            int                                 mouseX,
            int                                 mouseY,
            float                               partialTick
    ) {

        int innerWidth = this.getWidth() - 4;
        var fragHeight = ((this.getHeight() - 4) / 6f);

        int iTop = this.getY() + 2;
        int iLeft = this.getX() + 2;

        final var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(iLeft, iTop);
        pose.scale(innerWidth, fragHeight);

        for (int i = 0; i < 6; i++) {
            graphics.fillGradient(
                   0, i, 1, i + 1,
                    SPECTRUM[i],
                    SPECTRUM[i + 1]
            );
        }

        pose.popMatrix();

        graphics.outline(this.getX(), this.getY(), this.getWidth(), this.getHeight(), 0xffffffff);

        int selectionY = this.getY() + (int) (this.hue / 360f * this.getHeight()) - 2;
        int interpolation = this.getColor();

        graphics.fill(this.getX() - 1, selectionY, this.getX() + this.getWidth() + 1, selectionY + 4, 0xffffffff);
        graphics.fill(this.getX(), selectionY + 1, this.getX() + this.getWidth(), selectionY + 3, interpolation);
    }

    @Override
    public void onClick(final MouseButtonEvent event, final boolean doubleClick) {

        double ratio = Math.clamp((event.y() - this.getY()) / this.getHeight(), 0.0, 1.0);
        this.hue = (float) (ratio * 360.0f);

        if (this.callback != null) {
            this.callback.accept(this.hue);
        }

    }

    @Override
    protected void onDrag(final @NonNull MouseButtonEvent event, final double dx, final double dy) {
        this.onClick(event, false);
    }

    @Override
    protected void updateWidgetNarration(@NotNull NarrationElementOutput output) {

    }
}
