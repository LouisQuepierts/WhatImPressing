package net.quepierts.wip.extension;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.jspecify.annotations.Nullable;

public interface GuiGraphicsExtractorExtension {
    @Nullable ScreenRectangle wip$peekScissor();
}
